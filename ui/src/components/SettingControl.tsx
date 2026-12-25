import { useCallback, useEffect, useRef, useState } from 'react'
import { Icon } from '../data/icons'
import { Menu } from './Menu'
import { clampStep, fmt, keyName } from '../lib/format'
import { blip } from '../lib/audio'
import { useApp } from '../lib/store'
import type { Module, Setting } from '../lib/types'

export function SettingControl({ module, setting }: { module: Module; setting: Setting }) {
  const { valueOf, setValue, setTheme, state, toast } = useApp()
  const value = valueOf(module, setting)
  const theme = state.theme
  const commit = useCallback((v: unknown) => setValue(module, setting, v), [module, setting, setValue])

  const wrap = useRef<HTMLDivElement>(null)
  const dots = useRef<HTMLButtonElement>(null)
  const [menu, setMenu] = useState<'options' | 'row' | null>(null)

  const common = { module, setting, value, commit, theme, dots, menu, setMenu, setTheme, toast }
  /* the reference prints the ⋯ only on rows whose value differs from default
     (Range at its default has none; tweaked rows carry the marker) */
  const modified = JSON.stringify(value ?? setting.default) !== JSON.stringify(setting.default)
  return (
    <div className={`row${modified ? ' modified' : ''}`} ref={wrap}>
      <span className="row-label" title={setting.help}>
        {setting.label}
      </span>
      <div className="row-body">
        <button
          ref={dots}
          className="dots"
          title="Setting actions"
          onClick={() => setMenu(menu === 'row' ? null : 'row')}
        >
          <Icon name="dots" />
        </button>
        {renderControl(common)}
      </div>
      {menu === 'options' && (
        <Menu
          anchor={{ current: wrap.current }}
          title={setting.label}
          entries={(setting.options ?? []).map((o) => ({
            id: o,
            label: o,
            selected: value === o,
            onSelect: () => {
              commit(o)
              blip('tick', theme)
            },
          }))}
          onClose={() => setMenu(null)}
        />
      )}
      {menu === 'row' && (
        <Menu
          anchor={dots}
          entries={[
            {
              id: 'reset',
              label: `Reset to ${fmt(setting.default, setting) || 'default'}`,
              icon: 'refresh',
              onSelect: () => {
                commit(setting.default)
                toast(`${setting.label} reset`, 'refresh')
              },
            },
            {
              id: 'help',
              label: setting.help ? trunc(setting.help, 44) : 'No description',
              icon: 'book',
              onSelect: () => toast(setting.help ?? setting.label, 'book'),
            },
            {
              id: 'copy',
              label: `Copy value (${fmt(value, setting)})`,
              icon: 'copy',
              onSelect: () => {
                void navigator.clipboard?.writeText(String(value))
                toast('Copied', 'copy')
              },
            },
          ]}
          onClose={() => setMenu(null)}
        />
      )}
    </div>
  )
}

const trunc = (s: string, n: number) => (s.length > n ? `${s.slice(0, n - 1)}…` : s)

interface CtlProps {
  module: Module
  setting: Setting
  value: unknown
  commit: (v: unknown) => void
  theme: ReturnType<typeof useApp>['state']['theme']
  dots: React.RefObject<HTMLButtonElement | null>
  menu: string | null
  setMenu: (m: 'options' | 'row' | null) => void
  setTheme: ReturnType<typeof useApp>['setTheme']
  toast: ReturnType<typeof useApp>['toast']
}

function renderControl(p: CtlProps) {
  switch (p.setting.kind) {
    case 'toggle': return <Toggle {...p} />
    case 'slider': return <Slider {...p} />
    case 'range': return <RangeSlider {...p} />
    case 'select': return <Select {...p} />
    case 'color': return <Color {...p} />
    case 'text': case 'item': return <TextField {...p} />
    case 'key': return <KeyCap {...p} />
    default: return null
  }
}

function Toggle({ setting, value, commit, theme }: CtlProps) {
  const on = Boolean(value ?? setting.default)
  return (
    <button
      className="check"
      role="checkbox"
      aria-checked={on}
      aria-label={setting.label}
      title={on ? 'On' : 'Off'}
      onClick={() => {
        commit(!on)
        blip(on ? 'off' : 'on', theme)
      }}
    >
      <Icon name="check" strokeWidth={2.6} />
    </button>
  )
}

function Slider({ setting, value, commit, theme }: CtlProps) {
  const min = setting.min ?? 0
  const max = setting.max ?? 100
  const raw = typeof value === 'number' && Number.isFinite(value) ? value : min
  const v = Math.min(max, Math.max(min, raw))
  const ref = useRef<HTMLDivElement>(null)
  const [drag, setDrag] = useState(false)
  const [text, setText] = useState<string | null>(null)

  const pick = useCallback((clientX: number) => {
    const el = ref.current
    if (!el) return
    const r = el.getBoundingClientRect()
    const t = Math.min(1, Math.max(0, (clientX - r.left) / r.width))
    commit(clampStep(min + t * (max - min), setting))
  }, [commit, max, min, setting])

  useEffect(() => {
    if (!drag) return
    const move = (e: PointerEvent) => pick(e.clientX)
    const up = () => setDrag(false)
    window.addEventListener('pointermove', move)
    window.addEventListener('pointerup', up)
    return () => {
      window.removeEventListener('pointermove', move)
      window.removeEventListener('pointerup', up)
    }
  }, [drag, pick])

  const pct = Math.min(100, Math.max(0, ((v - min) / (max - min || 1)) * 100))
  const display = text ?? fmt(v, setting)
  return (
    <>
      <div
        className={`slider${drag ? ' active' : ''}`}
        ref={ref}
        role="slider"
        tabIndex={0}
        aria-label={setting.label}
        aria-valuemin={min}
        aria-valuemax={max}
        aria-valuenow={v}
        onPointerDown={(e) => {
          e.preventDefault()
          setDrag(true)
          pick(e.clientX)
          blip('slide', theme)
        }}
        onKeyDown={(e) => {
          const step = setting.step ?? 1
          if (e.key === 'ArrowLeft' || e.key === 'ArrowDown') commit(clampStep(v - step, setting))
          if (e.key === 'ArrowRight' || e.key === 'ArrowUp') commit(clampStep(v + step, setting))
        }}
      >
        <div className="slider-track"><div className="slider-fill" style={{ width: `${pct}%` }} /></div>
        <div className="slider-knob" style={{ left: `${pct}%` }} />
      </div>
      <input
        className="value"
        value={display}
        size={Math.max(4, display.length)}
        onChange={(e) => setText(e.target.value)}
        onFocus={() => setText('')}
        onBlur={() => {
          if (text !== null && text !== '') {
            const n = parseFloat(text)
            if (!Number.isNaN(n)) commit(clampStep(n, setting))
          }
          setText(null)
        }}
        onKeyDown={(e) => e.key === 'Enter' && (e.target as HTMLInputElement).blur()}
        aria-label={`${setting.label} value`}
      />
    </>
  )
}

function RangeSlider({ setting, value, commit, theme }: CtlProps) {
  const min = setting.min ?? 0
  const max = setting.max ?? 100
  const num = (x: unknown, fb: number) => (typeof x === 'number' && Number.isFinite(x) ? x : fb)
  const pair = Array.isArray(value) ? (value as unknown[]) : [min, max]
  const a = num(pair[0], min)
  const b = num(pair[1], max)
  const [lo, hi] = [Math.min(a, b), Math.max(a, b)]
  const ref = useRef<HTMLDivElement>(null)
  const active = useRef<'lo' | 'hi' | null>(null)

  const pick = useCallback((clientX: number) => {
    const el = ref.current
    if (!el || !active.current) return
    const r = el.getBoundingClientRect()
    const n = clampStep(min + ((clientX - r.left) / r.width) * (max - min), setting)
    if (active.current === 'lo') commit([Math.min(n, hi), hi])
    else commit([lo, Math.max(n, lo)])
  }, [commit, hi, lo, max, min, setting])

  useEffect(() => {
    const up = () => (active.current = null)
    const move = (e: PointerEvent) => active.current && pick(e.clientX)
    window.addEventListener('pointerup', up)
    window.addEventListener('pointermove', move)
    return () => {
      window.removeEventListener('pointerup', up)
      window.removeEventListener('pointermove', move)
    }
  }, [pick])

  const p = (v: number) => Math.min(100, Math.max(0, ((v - min) / (max - min || 1)) * 100))
  return (
    <>
      <div
        className="slider slider-range"
        ref={ref}
        title={`${lo} – ${hi}`}
        onPointerDown={(e) => {
          const r = e.currentTarget.getBoundingClientRect()
          const x = ((e.clientX - r.left) / r.width) * (max - min) + min
          active.current = Math.abs(x - lo) <= Math.abs(x - hi) ? 'lo' : 'hi'
          blip('slide', theme)
          pick(e.clientX)
        }}
      >
        <div className="slider-track" />
        <div className="slider-seg" style={{ left: `${p(lo)}%`, width: `${Math.max(0, p(hi) - p(lo))}%` }} />
        <div className="slider-knob" style={{ left: `${p(lo)}%` }} />
        <div className="slider-knob" style={{ left: `${p(hi)}%` }} />
      </div>
      <span className="value range-badge" title={`${lo} – ${hi}`}>
        {fmt([lo, hi], setting)}
      </span>
    </>
  )
}

function Select({ setting, value, menu, setMenu }: CtlProps) {
  const opts = setting.options ?? []
  if (!opts.length) return <span className="pill"><span>{String(value)}</span></span>
  return (
    <>
      <button className="pill" onClick={() => setMenu(menu === 'options' ? null : 'options')} aria-haspopup="listbox">
        <span>{String(value ?? opts[0])}</span>
        <Icon name="chevron" />
      </button>
    </>
  )
}

function Color({ setting, value, commit }: CtlProps) {
  const hex = String(value ?? '#f5f5f5')
  const [open, setOpen] = useState(false)
  const ref = useRef<HTMLButtonElement>(null)
  // grey ramp first, then the saturated module colours the client itself ships
  // as defaults — no purple anywhere in the interface chrome
  const presets = ['#f5f5f5', '#d4d4d4', '#8a8a8a', '#4a4a4a', '#0a0a0a', '#ffba48', '#48dbfb', '#4ade80', '#ff5f6d']
  return (
    <>
      <button
        ref={ref}
        className="swatch"
        style={{ background: hex }}
        title={hex}
        aria-label={`${setting.label} colour`}
        onClick={() => setOpen((o) => !o)}
      />
      {open && (
        <Menu
          anchor={ref}
          title={hex.toUpperCase()}
          entries={presets.map((p) => ({
            id: p,
            label: <span style={{ display: 'flex', alignItems: 'center', gap: 8 }}>
              <i style={{ width: 12, height: 12, borderRadius: 4, background: p, display: 'inline-block' }} />{p}
            </span>,
            selected: p === hex,
            onSelect: () => commit(p),
          }))}
          onClose={() => setOpen(false)}
        />
      )}
    </>
  )
}

function TextField({ setting, value, commit }: CtlProps) {
  return (
    <input
      className="txt"
      value={String(value ?? '')}
      placeholder={setting.placeholder ?? (setting.kind === 'item' ? 'minecraft:item' : 'value')}
      aria-label={setting.label}
      onChange={(e) => commit(e.target.value)}
    />
  )
}

function KeyCap({ setting, value, commit, toast }: CtlProps) {
  const [listen, setListen] = useState(false)
  useEffect(() => {
    if (!listen) return
    const down = (e: KeyboardEvent) => {
      e.preventDefault()
      e.stopPropagation()
      if (e.key !== 'Escape') {
        commit(keyName(e))
        toast(`${setting.label} → ${keyName(e)}`, 'keyboard')
      }
      setListen(false)
    }
    window.addEventListener('keydown', down, true)
    return () => window.removeEventListener('keydown', down, true)
  }, [listen, commit, setting.label, toast])
  return (
    <button
      className={`keycap${listen ? ' listen' : ''}`}
      onClick={() => setListen((l) => !l)}
      onContextMenu={(e) => {
        e.preventDefault()
        commit('')
      }}
      title="Click to bind · right-click to clear"
    >
      {listen ? '…' : String(value || 'none')}
    </button>
  )
}
