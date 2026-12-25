import { useRef, useState } from 'react'
import { Icon, iconFor } from '../data/icons'
import { SettingControl } from './SettingControl'
import { Menu } from './Menu'
import { useApp } from '../lib/store'
import { isShielded } from '../lib/config'
import { blip } from '../lib/audio'
import type { Module } from '../lib/types'

const PREVIEW = 4

export function ModuleCard({ module }: { module: Module }) {
  const { state, toggle, setOpen, resetModule, bind, toast, setPanel } = useApp()
  const on = !!state.enabled[module.id]
  const open = state.open === module.id
  const [all, setAll] = useState(false)
  const [menu, setMenu] = useState(false)
  const dots = useRef<HTMLButtonElement>(null)
  const shown = all || on || open ? module.settings : module.settings.slice(0, PREVIEW)
  const hidden = module.settings.length - shown.length

  return (
    <article className={`mod${on ? ' on' : ' dim'}${open ? ' open' : ''}`} data-id={module.id}>
      <header
        className="mod-head"
        onClick={() => setOpen(module.id)}
        onDoubleClick={() => {
          toggle(module.id)
          blip(on ? 'off' : 'on', state.theme)
        }}
        title="Click to expand · double-click to toggle"
      >
        <span className="mod-ico">
          <Icon name={iconFor(module.name, module.category)} />
        </span>
        <span className="mod-titles">
          <h3 className="mod-title">{module.name}</h3>
          {open && (
            <p className="mod-sub">
              {module.id} · {module.settings.length || 'no'} {module.settings.length === 1 ? 'setting' : 'settings'}
              {module.sections.length ? ` · ${module.sections.length} groups` : ''} · {module.klass.replace(/\//g, '.')}
            </p>
          )}
        </span>
        <button
          ref={dots}
          className="dots"
          style={{ opacity: 1 }}
          aria-label={`${module.name} actions`}
          onClick={(e) => {
            e.stopPropagation()
            setMenu((m) => !m)
          }}
        >
          <Icon name="dots" />
        </button>
        <span
          role="switch"
          aria-checked={on}
          aria-label={`${module.name} enabled`}
          className={`sw${menu ? '' : ''}`}
          onClick={(e) => {
            e.stopPropagation()
            toggle(module.id)
            blip(on ? 'off' : 'on', state.theme)
          }}
        />
      </header>

      {module.description && <p className="mod-desc">{module.description}</p>}

      {isShielded(module) && on && (
        <p className="mod-desc" style={{ color: 'var(--warn)' }}>
          Sends commands. Shared configs never overwrite this module.
        </p>
      )}

      {shown.length > 0 && (
        <div className="rows">
          {renderRows(module, shown)}
          {hidden > 0 && (
            <button className="btn ghost wide" onClick={() => setOpen(module.id)} style={{ marginTop: 6 }}>
              {hidden} more setting{hidden === 1 ? '' : 's'} · open
            </button>
          )}
        </div>
      )}

      {open && module.settings.length > PREVIEW && (
        <div style={{ display: 'flex', gap: 8, marginTop: 10 }}>
          <button className="btn ghost" onClick={() => setAll((a) => !a)}>
            <Icon name={all ? 'minus' : 'plus'} /> {all ? 'collapse' : 'expand all'}
          </button>
          <button
            className="btn ghost"
            onClick={() => {
              resetModule(module.id)
              toast(`${module.name} reset to defaults`, 'refresh')
            }}
          >
            <Icon name="refresh" /> reset
          </button>
          <button className="btn ghost" onClick={() => setPanel('binds')}>
            <Icon name="keyboard" /> bind
          </button>
        </div>
      )}

      {menu && (
        <Menu
          anchor={dots}
          title={module.name}
          entries={[
            {
              id: 'toggle',
              label: on ? 'Disable module' : 'Enable module',
              icon: on ? 'stop' : 'play',
              onSelect: () => {
                toggle(module.id)
                blip(on ? 'off' : 'on', state.theme)
              },
            },
            {
              id: 'reset',
              label: 'Reset settings',
              icon: 'refresh',
              onSelect: () => {
                resetModule(module.id)
                toast(`${module.name} reset`, 'refresh')
              },
            },
            {
              id: 'bind',
              label: state.binds[module.id] ? `Keybind: ${state.binds[module.id]}` : 'Assign keybind',
              icon: 'keyboard',
              onSelect: () => setPanel('binds'),
            },
            {
              id: 'unbind',
              label: 'Clear keybind',
              icon: 'close',
              danger: true,
              onSelect: () => bind(module.id, null),
            },
            {
              id: 'source',
              label: `Source: ${module.klass}`,
              icon: 'code',
              onSelect: () => toast(module.klass.replace(/\//g, '.'), 'code'),
            },
          ]}
          onClose={() => setMenu(false)}
        />
      )}
    </article>
  )
}

/** group rows under the module's own `this.group(...)` labels */
function renderRows(module: Module, rows: Module['settings']) {
  const known = new Set(module.sections.map((x) => x.title))
  const out: React.ReactNode[] = []
  let last: string | undefined
  rows.forEach((s, i) => {
    const sec = s.section && known.has(s.section) ? s.section : undefined
    if (sec && sec !== last) {
      out.push(<div className="sec" key={`sec-${sec}-${i}`}>{sec}</div>)
      last = sec
    }
    out.push(<SettingControl key={`${s.kind}-${s.label}`} module={module} setting={s} />)
  })
  return out
}

