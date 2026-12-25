import { Icon } from '../data/icons'
import { TABS } from '../data/categories'
import { MODULES } from '../lib/data'
import { useApp } from '../lib/store'
import { blip } from '../lib/audio'

export function Rail() {
  const { state, setTab } = useApp()
  const core = TABS.filter((t) => t.group === 'core')
  const system = TABS.filter((t) => t.group === 'system')
  const groups: [string, typeof TABS][] = [['Core', core], ['System', system]]
  return (
    <nav className="rail" role="tablist" aria-label="Module categories">
      {groups.map(([label, tabs]) => (
        <div key={label} style={{ display: 'contents' }}>
          <span className="rail-label">{label}</span>
          {tabs.map((t) => {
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
        </div>
      ))}
    </nav>
  )
}
