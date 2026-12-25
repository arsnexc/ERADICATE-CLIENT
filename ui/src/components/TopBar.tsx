import { useEffect, useRef } from 'react'
import { Icon } from '../data/icons'
import { MODULES, byId } from '../lib/data'
import { useApp } from '../lib/store'
import { humanDate } from '../lib/format'
import { blip } from '../lib/audio'
import { saveSessionConfig } from '../lib/config'

export function TopBar() {
  const { state, setQuery, setPanel, toast } = useApp()
  const input = useRef<HTMLInputElement>(null)

  useEffect(() => {
    const onKey = (e: KeyboardEvent) => {
      const typing = /input|textarea/i.test((e.target as HTMLElement)?.tagName ?? '')
      if ((e.ctrlKey || e.metaKey) && e.key.toLowerCase() === 'f') {
        e.preventDefault()
        input.current?.focus()
        input.current?.select()
      }
      if (e.key === 'Escape' && !typing) {
        setQuery('')
        if (state.panel !== 'none') setPanel('none')
      }
    }
    window.addEventListener('keydown', onKey)
    return () => window.removeEventListener('keydown', onKey)
  }, [setQuery, setPanel, state.panel])

  const hits = state.query ? MODULES.filter((m) => fuzzy(m, state.query)).length : 0

  const save = () => {
    const entry = saveSessionConfig({
      name: state.activeConfig,
      from: state.theme.username,
      enabled: state.enabled,
      values: state.values,
      binds: state.binds,
    })
    toast(`Saved “${entry.name}” · ${entry.enabled.length} on`, 'save')
    blip('tick', state.theme)
  }

  return (
    <header className="top">
      <label className="search">
        <Icon name="search" />
        <input
          ref={input}
          value={state.query}
          placeholder="Search for module..."
          aria-label="Search modules"
          onChange={(e) => setQuery(e.target.value)}
        />
        <span className="ctrl-pill" aria-hidden>
          {state.query ? `${hits} hits` : 'CTRL + F'}
        </span>
      </label>

      {/* one tile: folder + config name, hairline divider, save glyph */}
      <div className={`folder-chip${state.panel === 'config' ? ' on' : ''}`}>
        <button
          className="folder-main"
          title="Configurations"
          onClick={() => {
            setPanel('config')
            blip('open', state.theme)
          }}
        >
          <Icon name="folder" />
          <span>{state.activeConfig}</span>
        </button>
        <span className="folder-div" aria-hidden />
        <button className="folder-save" title="Save the session into the configurations list" onClick={save}>
          <Icon name="save" />
        </button>
      </div>

      <button
        className="icon-btn"
        title="Keybinds"
        aria-pressed={state.panel === 'binds'}
        onClick={() => {
          setPanel('binds')
          blip('open', state.theme)
        }}
      >
        <Icon name="keyboard" />
      </button>
      <button
        className="icon-btn"
        title="Theme"
        aria-pressed={state.panel === 'theme'}
        onClick={() => {
          setPanel('theme')
          blip('open', state.theme)
        }}
      >
        <Icon name="palette" />
      </button>
      <span className="top-spacer" />

      {/* the reference puts the handle above the date, then the avatar last */}
      <button className="profile" onClick={() => setPanel('account')} title="Account">
        <span className="who top-meta">
          <b>
            {state.theme.username} <Icon name="sparkles" className="spark" />
          </b>
          <span>{humanDate()}</span>
        </span>
        <span className="avatar">{initials(state.theme.username)}</span>
      </button>
    </header>
  )
}

const initials = (name: string) =>
  name
    .split(/[^A-Za-z0-9]+/)
    .filter(Boolean)
    .slice(0, 2)
    .map((p) => p[0]!.toUpperCase())
    .join('') || '??'

function fuzzy(m: (typeof MODULES)[number], q: string) {
  const needle = q.toLowerCase().trim()
  if (!needle) return false
  const cands = [m.name, m.id, m.description, ...m.settings.map((s) => s.label)]
  return cands.some((c) => c?.toLowerCase().includes(needle))
}

export { byId }
