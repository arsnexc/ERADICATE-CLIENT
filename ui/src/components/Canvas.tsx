import { useMemo } from 'react'
import { MODULES } from '../lib/data'
import { TABS, tabOf } from '../data/categories'
import { search } from '../lib/search'
import { useApp } from '../lib/store'
import { ModuleCard } from './ModuleCard'
import { Scripts } from './Scripts'
import { Icon } from '../data/icons'
import type { Module } from '../lib/types'

/**
 * The reference does not align cards into rows: each column packs downward on its
 * own, so a short card in one column never leaves a hole under its neighbour.
 * Heights are estimated from the same numbers the CSS uses (18px top padding, 34px
 * header + divider zone, 52px row, section labels) and cards are handed to the shorter column.
 */
const PREVIEW = 4
function estimate(m: Module, enabled: boolean) {
  const shown = enabled || m.settings.length < PREVIEW ? m.settings.length : PREVIEW
  const groups = new Set(m.settings.slice(0, shown).map((st) => st.section ?? '')).size
  return 84 + shown * 52 + groups * 30
}
function pack(mods: Module[], cols: number, isEnabled: (id: string) => boolean) {
  const out: Module[][] = Array.from({ length: cols }, () => [])
  const h = new Array(cols).fill(0)
  for (const m of mods) {
    let best = 0
    for (let i = 1; i < cols; i++) if (h[i] < h[best]) best = i
    out[best].push(m)
    h[best] += estimate(m, isEnabled(m.id))
  }
  return out
}

export function Canvas() {
  const { state, setTab } = useApp()
  const tab = tabOf(state.tab)
  const q = state.query.trim()

  const list: Module[] = useMemo(() => {
    if (!q) return MODULES.filter((m) => m.category === state.tab)
    return search(q, 60).map((h) => h.module)
  }, [q, state.tab])

  const grouped = useMemo(() => {
    const map = new Map<string, Module[]>()
    for (const m of list) {
      const arr = map.get(m.category) ?? []
      arr.push(m)
      map.set(m.category, arr)
    }
    return [...map.entries()].sort((a, b) => TABS.findIndex((t) => t.id === a[0]) - TABS.findIndex((t) => t.id === b[0]))
  }, [list])

  if (state.tab === 'scripts' && !q) {
    return (
      <main className="canvas">
        <Head title="Scripts" sub={tab.blurb} count={0} />
        <Scripts />
      </main>
    )
  }

  return (
    <main className="canvas">
      <Head title={q ? `Results for “${q}”` : tab.label} sub={q ? 'Searching every category, not just this one.' : tab.blurb} count={list.length} />
      {!list.length ? (
        <div className="empty">
          <Icon name="search" size={34} />
          <b>Nothing matches “{q}”</b>
          <p style={{ margin: 0 }}>
            Try a category word — <em>crystal</em>, <em>elytra</em>, <em>totem</em>, <em>auction</em>, <em>seed</em>.
          </p>
          <div style={{ display: 'flex', gap: 8, justifyContent: 'center', marginTop: 18 }}>
            {TABS.slice(0, 4).map((t) => (
              <button key={t.id} className="btn ghost" onClick={() => setTab(t.id)}>
                <Icon name={t.icon} /> {t.label}
              </button>
            ))}
          </div>
        </div>
      ) : (
        grouped.map(([cat, mods]) => {
          const cols = state.layout === 'list' ? 1 : 2
          const isOn = (id: string) => !!state.enabled[id]
          return (
            <section key={cat}>
              {q.length > 0 && <div className="group-label">{cat}</div>}
              <div className="grid" data-layout={state.layout} data-cols={cols}>
                {pack(mods, cols, isOn).map((col, i) => (
                  <div className="col" key={i}>
                    {col.map((m) => (
                      <ModuleCard key={m.id} module={m} />
                    ))}
                  </div>
                ))}
              </div>
            </section>
          )
        })
      )}
    </main>
  )
}

function Head({ title, sub, count }: { title: string; sub: string; count: number }) {
  return (
    <div className="canvas-head">
      <div>
        <h1>{title}</h1>
        <p>{sub}</p>
      </div>
      {!!count && <span className="chip">{count} modules</span>}
    </div>
  )
}
