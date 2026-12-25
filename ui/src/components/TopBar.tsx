import { useEffect, useRef } from 'react'
import { Icon } from '../data/icons'
import { MODULES, byId } from '../lib/data'
import { useApp } from '../lib/store'
import { humanDate } from '../lib/format'
import { blip } from '../lib/audio'

export function TopBar() {
  const { state, setQuery, setLayout, setPanel, setHud } = useApp()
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

  const enabledCount = MODULES.filter((m) => state.enabled[m.id]).length

  return (
    <header className="top">
      <label className="search">
        <Icon name="search" />
        <input
          ref={input}
          value={state.query}
          placeholder="Search for module…"
          aria-label="Search modules"
          onChange={(e) => setQuery(e.target.value)}
        />
        {state.query ? (
          <span className="chip">
            {MODULES.filter((m) => fuzzy(m, state.query)).length} hits
          </span>
        ) : (
          <span className="chip top-meta">
            <kbd>CTRL</kbd>+<kbd>F</kbd>
          </span>
        )}
      </label>

      <span className="chip top-meta" title="Enabled modules">
        {enabledCount}/{MODULES.length} on
      </span>
      <span className="top-spacer" />

      <button
        className="icon-btn"
        title="Configurations"
        aria-pressed={state.panel === 'config'}
        onClick={() => {
          setPanel('config')
          blip('open', state.theme)
        }}
      >
        <Icon name="folder" />
      </button>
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
      <button
        className={`icon-btn${state.hud ? ' on' : ''}`}
        title="Toggle the in-game HUD preview"
        onClick={() => {
          setHud(!state.hud)
          blip('tick', state.theme)
        }}
      >
        <Icon name="eye" />
      </button>

      <div className="seg" role="group" aria-label="Layout">
        <button aria-pressed={state.layout === 'grid'} onClick={() => setLayout('grid')} title="Panel layout">
          <Icon name="grid" />
        </button>
        <button aria-pressed={state.layout === 'list'} onClick={() => setLayout('list')} title="List layout">
          <Icon name="list" />
        </button>
      </div>

      <button className="profile" onClick={() => setPanel('account')} title="Account">
        <span className="avatar">{initials(state.theme.username)}</span>
        <span className="who top-meta">
          <b>
            {state.theme.username} <span className="spark">✦</span>
          </b>
          <span>{humanDate()}</span>
        </span>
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
