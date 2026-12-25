import { useEffect, useRef, useState, type ReactNode } from 'react'
import { Icon } from '../data/icons'
import { CLIENT, MODULES } from '../lib/data'
import { useApp } from '../lib/store'
import { blip } from '../lib/audio'
import { ACCENTS, ACCENT_MODES, SOUND_PACKS, THEMES, type Theme } from '../lib/theme'
import { COMMAND_MODULES, download, isShielded, loadJSON, mergeImport, readSaved, saveJSON, savedChanged, serialize, KEY_CONFIGS, type SavedConfig } from '../lib/config'
import { keyName } from '../lib/format'


type Saved = SavedConfig

const PRESETS: { name: string; icon: string; ids: string[] }[] = [
  {
    name: 'Crystal',
    icon: 'gem',
    ids: ['auto-crystal', 'auto-totem', 'anchor-macro', 'trigger-bot', 'aim-assist', 'velocity', 'static-hit-boxes', 'no-hit-delay', 'watermark', 'module-list'],
  },
  {
    name: 'Base hunt',
    icon: 'radar',
    ids: ['sus-chunks', 'light-finder', 'netherite-finder', 'player-esp', 'spawner-beam', 'freecam', 'freelook', 'cord-finder', 'fullbright', 'clear-view'],
  },
  {
    name: 'Donut',
    icon: 'gift',
    ids: ['auction-sniper', 'auto-sell', 'panic-pay', 'staff-live', 'fake-stats', 'auto-log', 'auto-tool', 'speed-mine', 'auto-mine'],
  },
  { name: 'Clean HUD', icon: 'layers', ids: ['watermark', 'module-list', 'fps', 'ping', 'tps', 'coordinates', 'clock', 'cps'] },
]

export function Panels() {
  const { state } = useApp()
  if (state.panel === 'none') return null
  return (
    <aside className="panel" role="dialog" aria-label={state.panel}>
      {state.panel === 'config' && <ConfigPanel />}
      {state.panel === 'theme' && <ThemePanel />}
      {state.panel === 'binds' && <BindPanel />}
      {state.panel === 'account' && <AccountPanel />}
    </aside>
  )
}

/* ------------------------------------------------------------------ configs */
function ConfigPanel() {
  const { state, applyImport, resetAll, toast, setPanel, setActiveConfig } = useApp()
  const [configs, setConfigs] = useState<Saved[]>(() => loadJSON<Saved[]>(KEY_CONFIGS, []))
  const [name, setName] = useState('')
  const file = useRef<HTMLInputElement>(null)

  useEffect(() => saveJSON(KEY_CONFIGS, configs), [configs])

  // a save from the top-bar tile has to show up here without reopening the panel
  useEffect(() => {
    const on = () => setConfigs(readSaved())
    savedChanged.addEventListener('change', on)
    return () => savedChanged.removeEventListener('change', on)
  }, [])

  const snapshot = (): Saved => {
    const s = serialize({
      name: name.trim() || 'session',
      from: state.theme.username,
      enabled: state.enabled,
      values: state.values,
      binds: state.binds,
    })
    return { name: s.name, savedAt: new Date().toISOString().slice(0, 16).replace('T', ' '), enabled: s.enabled, values: s.values, binds: s.binds }
  }

  const apply = (c: { enabled: string[]; values: Record<string, unknown>; binds: Record<string, string> }, label: string) => {
    applyImport(c.values, c.enabled, c.binds)
    setActiveConfig(label)
    toast(`Loaded ${label}`, 'folder')
    blip('open', state.theme)
  }

  return (
    <>
      <h3><Icon name="folder" /> Configurations</h3>
      <div className="list">
        {PRESETS.map((p) => (
          <button key={p.name} className="list-row" onClick={() => apply({ enabled: p.ids, values: {}, binds: {} }, `${p.name} preset`)}>
            <Icon name={p.icon} />
            <span className="grow">
              <b>{p.name}</b>
              <small>{p.ids.length} modules · built in</small>
            </span>
            <Icon name="play" />
          </button>
        ))}
        {configs.map((c) => (
          <div key={c.name} className="list-row" onClick={() => apply(c, c.name)}>
            <Icon name="save" />
            <span className="grow">
              <b>{c.name}</b>
              <small>{c.enabled.length} on · {Object.keys(c.values).length} values · {c.savedAt}</small>
            </span>
            <button
              className="btn ghost"
              style={{ height: 26, padding: '0 6px' }}
              onClick={(e) => {
                e.stopPropagation()
                setConfigs((cs) => cs.filter((x) => x.name !== c.name))
                toast(`Deleted ${c.name}`, 'trash')
              }}
            >
              <Icon name="trash" />
            </button>
          </div>
        ))}
        {!configs.length && <p className="note">Nothing saved on this machine yet. Save the current session or drop a preset.</p>}
      </div>

      <div style={{ display: 'flex', gap: 8, marginTop: 12 }}>
        <input className="txt" style={{ maxWidth: 'none', flex: 1 }} placeholder="config name" value={name} onChange={(e) => setName(e.target.value)} />
        <button
          className="btn primary"
          onClick={() => {
            const snap = snapshot()
            setConfigs((cs) => [...cs.filter((c) => c.name !== snap.name), snap])
            setActiveConfig(snap.name)
            setName('')
            toast('Saved locally', 'save')
          }}
        >
          <Icon name="save" /> save
        </button>
      </div>

      <div className="btn-row">
        <button
          className="btn"
          onClick={() => {
            const snap = snapshot()
            download(snap.name, JSON.stringify({ ...snap, client: CLIENT.client, version: CLIENT.version, from: state.theme.username }, null, 1))
            toast('Exported share file', 'download')
          }}
        >
          <Icon name="download" /> export
        </button>
        <button className="btn" onClick={() => file.current?.click()}>
          <Icon name="upload" /> import
        </button>
      </div>
      <input
        ref={file}
        type="file"
        accept="application/json,.json"
        style={{ display: 'none' }}
        onChange={async (e) => {
          const f = e.target.files?.[0]
          if (!f) return
          try {
            const parsed = mergeImport(JSON.parse(await f.text()))
            applyImport(parsed.values, parsed.enabled, parsed.binds)
            toast(
              parsed.kept.length ? `Imported · ${parsed.kept.length} shielded kept` : 'Imported',
              'upload',
            )
          } catch (err) {
            toast(`Bad file: ${(err as Error).message}`, 'alert')
          }
          e.target.value = ''
        }}
      />
      <div className="btn-row">
        <button
          className="btn ghost"
          onClick={() => {
            const s = serialize({ name: 'share', from: state.theme.username, enabled: state.enabled, values: state.values, binds: state.binds })
            void navigator.clipboard?.writeText(JSON.stringify(s))
            toast('Share copy on clipboard', 'copy')
          }}
        >
          <Icon name="copy" /> copy share
        </button>
        <button
          className="btn ghost"
          onClick={() => {
            resetAll()
            toast('Everything reset to defaults', 'refresh')
            setPanel('none')
          }}
        >
          <Icon name="alert" /> reset
        </button>
      </div>

      <p className="note">
        Imported configs never change {COMMAND_MODULES.slice(0, 3).join(', ')} or anything else in the command set —{' '}
        {COMMAND_MODULES.length} modules that type for you. Labels containing “api key” are stripped from every export,
        and never read back from one.
      </p>
      <p className="note" style={{ color: 'var(--ink-3)' }}>
        Shielded on import: {MODULES.filter(isShielded).map((m) => m.name).join(', ')}
      </p>
    </>
  )
}

/* -------------------------------------------------------------------- theme */
function ThemePanel() {
  const { state, setTheme, setLayout, setHud, toast } = useApp()
  const t = state.theme
  const row = (label: string, node: ReactNode) => (
    <div className="row" key={label}>
      <span className="row-label">{label}</span>
      <span className="row-body">{node}</span>
    </div>
  )
  return (
    <>
      <h3><Icon name="palette" /> Interface</h3>
      <div className="rows">
        {row(
          'Canvas',
          <div className="seg">
            {THEMES.map((x) => (
              <button key={x.id} aria-pressed={t.name === x.id} title={x.note} onClick={() => setTheme({ name: x.id as Theme['name'] })}>
                {x.label}
              </button>
            ))}
          </div>,
        )}
        {row(
          'Accent',
          <div className="swatches">
            {ACCENTS.map((a) => (
              <button
                key={a.hex}
                className={`swatch-btn${a.hex === t.accent ? ' sel' : ''}`}
                style={{ background: a.hex }}
                title={a.label}
                onClick={() => {
                  setTheme({ accent: a.hex })
                  blip('tick', t)
                }}
              />
            ))}
            <input
              className="swatch-btn"
              type="color"
              value={t.accent}
              title="Custom"
              style={{ background: 'none' }}
              onChange={(e) => setTheme({ accent: e.target.value })}
            />
          </div>,
        )}
        {row(
          'Accent mode',
          <div className="seg">
            {ACCENT_MODES.map((m) => (
              <button key={m.id} aria-pressed={t.accentMode === m.id} onClick={() => setTheme({ accentMode: m.id })}>
                {m.label}
              </button>
            ))}
          </div>,
        )}
        {row(
          'Menu style',
          <div className="seg">
            <button aria-pressed={state.layout === 'grid'} onClick={() => setLayout('grid')}>
              Panel
            </button>
            <button aria-pressed={state.layout === 'list'} onClick={() => setLayout('list')}>
              Dropdown
            </button>
          </div>,
        )}
        {row(
          'Liquid glass',
          <button className="check" role="checkbox" aria-checked={t.blur} onClick={() => setTheme({ blur: !t.blur })}>
            <Icon name="check" strokeWidth={2.6} />
          </button>,
        )}
        {row(
          'Density',
          <div className="seg">
            {(['compact', 'normal', 'roomy'] as const).map((d) => (
              <button key={d} aria-pressed={t.density === d} onClick={() => setTheme({ density: d })}>
                {d}
              </button>
            ))}
          </div>,
        )}
        {row(
          'Sounds',
          <div className="seg">
            {SOUND_PACKS.map((s) => (
              <button
                key={s}
                aria-pressed={t.sounds === s}
                onClick={() => {
                  setTheme({ sounds: s })
                  blip('open', { ...t, sounds: s })
                }}
              >
                {s.slice(0, 3).toUpperCase()}
              </button>
            ))}
          </div>,
        )}
        {row('Volume', <MiniSlider value={t.volume} onChange={(volume) => setTheme({ volume })} />)}
        {row('GUI scale', <MiniSlider value={t.scale} min={0.85} max={1.25} step={0.05} suffix="x" onChange={(scale) => setTheme({ scale })} />)}
        {row('Corner radius', <MiniSlider value={t.radius} min={0} max={26} step={1} suffix="px" onChange={(radius) => setTheme({ radius })} />)}
        {row('HUD opacity', <MiniSlider value={t.hudOpacity} min={0.2} max={1} step={0.04} onChange={(hudOpacity) => setTheme({ hudOpacity })} />)}
        {row(
          'HUD layer',
          <button className="check" role="checkbox" aria-checked={state.hud} onClick={() => setHud(!state.hud)}>
            <Icon name="eye" />
          </button>,
        )}
        {row(
          'Motion',
          <button className="check" role="checkbox" aria-checked={t.motion} onClick={() => setTheme({ motion: !t.motion })}>
            <Icon name="check" strokeWidth={2.6} />
          </button>,
        )}
        {row('IGN', <input className="txt" value={t.username} onChange={(e) => setTheme({ username: e.target.value })} />)}
      </div>
      <p className="note">
        Theme, layout, sound pack and accent come straight from the settings the old client kept
        (<code>MenuOptions</code>), rebuilt here as live tokens.
      </p>
      <button className="btn wide ghost" style={{ marginTop: 8 }} onClick={() => { setTheme({ name: 'noir', accent: '#f5f5f5', accentMode: 'static', blur: true, density: 'normal', motion: true, sounds: 'glass', volume: 0.35, scale: 1, hudOpacity: 0.94, radius: 16 }); toast('Interface reset', 'refresh') }}>
        <Icon name="refresh" /> reset interface
      </button>
    </>
  )
}

/* ------------------------------------------------------------------ keybinds */
function BindPanel() {
  const { state, bind, toast } = useApp()
  const [listen, setListen] = useState<string | null>(null)
  const bound = MODULES.filter((m) => state.binds[m.id])
  const rest = MODULES.filter((m) => !state.binds[m.id] && state.enabled[m.id])

  useEffect(() => {
    if (!listen) return
    const down = (e: KeyboardEvent) => {
      e.preventDefault()
      if (e.key === 'Escape') return setListen(null)
      bind(listen, keyName(e))
      toast(`${MODULES.find((m) => m.id === listen)?.name} → ${keyName(e)}`, 'keyboard')
      setListen(null)
    }
    window.addEventListener('keydown', down, true)
    return () => window.removeEventListener('keydown', down, true)
  }, [listen, bind, toast])

  return (
    <>
      <h3><Icon name="keyboard" /> Keybinds</h3>
      <div className="list">
        {bound.map((m) => (
          <div key={m.id} className="list-row">
            <b className="grow">{m.name}</b>
            <button className="keycap listen" onClick={() => setListen(m.id)} onContextMenu={(e) => { e.preventDefault(); bind(m.id, null) }}>
              {state.binds[m.id]}
            </button>
          </div>
        ))}
        {!bound.length && <p className="note">Nothing bound. Pick any enabled module below.</p>}
        {rest.slice(0, 12).map((m) => (
          <div key={m.id} className="list-row" onClick={() => setListen(m.id)}>
            <b className="grow">{m.name}</b>
            <small>press to bind</small>
          </div>
        ))}
      </div>
      <p className="note">Esc cancels. Right-click a keycap clears it. Binds travel with configs, except the shielded command modules.</p>
    </>
  )
}

/* ------------------------------------------------------------------ account */
function AccountPanel() {
  const { state, setPanel } = useApp()
  const t = state.theme
  return (
    <>
      <h3><Icon name="user" /> Account</h3>
      <div className="list">
        <div className="list-row"><Icon name="sparkles" /><span className="grow"><b>{t.username}</b><small>signed in · seat 1/1</small></span></div>
        <div className="list-row"><Icon name="lock" /><span className="grow"><b>{CLIENT.version}</b><small>revamp · {MODULES.length} modules · {MODULES.reduce((n, m) => n + m.settings.length, 0)} settings</small></span></div>
        <div className="list-row"><Icon name="shield" /><span className="grow"><b>Minecraft 1.21.11</b><small>fabric · client side</small></span></div>
      </div>
      <div className="btn-row">
        <a className="btn" href="https://github.com/arsnexc/ERADICATE-CLIENT" target="_blank" rel="noreferrer">
          <Icon name="book" /> docs
        </a>
        <button className="btn ghost" onClick={() => setPanel('none')}>
          <Icon name="close" /> close
        </button>
      </div>
      <p className="note">This build ships no telemetry: the interface layer never opens a socket, and every preference stays in local storage.</p>
    </>
  )
}

/* ---------------------------------------------------------------- micro ui */
function MiniSlider({
  value,
  onChange,
  min = 0,
  max = 1,
  step = 0.05,
  suffix = '',
}: {
  value: number
  onChange: (v: number) => void
  min?: number
  max?: number
  step?: number
  suffix?: string
}) {
  const ref = useRef<HTMLDivElement>(null)
  const drag = (clientX: number) => {
    const r = ref.current?.getBoundingClientRect()
    if (!r) return
    const t = Math.min(1, Math.max(0, (clientX - r.left) / r.width))
    const snapped = Math.round((min + t * (max - min)) / step) * step
    onChange(Math.min(max, Math.max(min, Math.round(snapped * 1e4) / 1e4)))
  }
  const pct = Math.min(100, Math.max(0, ((value - min) / (max - min || 1)) * 100))
  return (
    <div
      className="slider"
      ref={ref}
      onPointerDown={(e) => {
        drag(e.clientX)
        const move = (ev: PointerEvent) => drag(ev.clientX)
        const up = () => {
          window.removeEventListener('pointermove', move)
          window.removeEventListener('pointerup', up)
        }
        window.addEventListener('pointermove', move)
        window.addEventListener('pointerup', up)
      }}
    >
      <div className="slider-track">
        <div className="slider-fill" style={{ width: `${pct}%` }} />
      </div>
      <div className="slider-knob" style={{ left: `${pct}%` }} />
      <span style={{ position: 'absolute', right: 0, top: -14, fontSize: 10, color: 'var(--ink-4)', fontFamily: 'var(--mono)' }}>
        {Math.round(value * 100) / 100}
        {suffix}
      </span>
    </div>
  )
}
