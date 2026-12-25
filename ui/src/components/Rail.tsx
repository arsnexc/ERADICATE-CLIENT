import { Icon } from '../data/icons'
import { TABS } from '../data/categories'
import { MODULES } from '../lib/data'
import { useApp } from '../lib/store'
import { blip } from '../lib/audio'

export function Rail() {
  const { state, setTab } = useApp()
  /* the reference rail carries one label only — CORE, centred over the tile
     column — and every tab hangs in a single evenly pitched column below it */
  return (
    <nav className="rail" role="tablist" aria-label="Module categories">
      <span className="rail-label">Core</span>
      {TABS.map((t) => {
        const total = MODULES.filter((m) => m.category === t.id).length
        const on = MODULES.filter((m) => m.category === t.id && state.enabled[m.id]).length
        return (
          <button
            key={t.id}
            className="tab"
            role="tab"
            aria-selected={state.tab === t.id}
            title={`${t.label}${total ? ` — ${on}/${total} on` : ''}`}
            onClick={() => {
              setTab(t.id)
              blip('open', state.theme)
            }}
          >
            <Icon name={t.icon} />
            {on > 0 && <span className="badge">{on}</span>}
          </button>
        )
      })}
    </nav>
  )
}
