import { MODULES } from './data'
import type { Category, Module } from './types'

export interface Hit { module: Module; score: number; why: string }

/**
 * Ranked search across the whole catalogue. Mirrors how the new top bar works:
 * one field, every category, with the reason a module matched shown under the name.
 */
export function search(query: string, limit = 40, scope?: Category): Hit[] {
  const q = query.trim().toLowerCase()
  if (!q) return []
  const pool = scope ? MODULES.filter((m) => m.category === scope) : MODULES
  const hits: Hit[] = []
  for (const m of pool) {
    const name = m.name.toLowerCase()
    const id = m.id.toLowerCase()
    let best = 0
    let why = ''
    if (name === q) (best = 1000), (why = 'exact name')
    else if (name.startsWith(q)) (best = 800), (why = 'starts with')
    else if (name.split(/\s+/).some((w) => w.startsWith(q))) (best = 700), (why = 'word start')
    else if (name.includes(q)) (best = 520), (why = 'name')
    else if (id.includes(q.replace(/\s+/g, '-'))) (best = 420), (why = 'module id')
    else {
      const sub = subsequence(name, q)
      if (sub) (best = 220 + sub), (why = 'fuzzy')
    }
    if (!best) {
      if (m.description.toLowerCase().includes(q)) (best = 180), (why = 'description')
      else {
        const s = m.settings.find((x) => x.label.toLowerCase().includes(q))
        if (s) (best = 140), (why = `setting: ${s.label}`)
      }
    }
    if (!best) continue
    if (m.category === scope) best += 30
    hits.push({ module: m, score: best, why })
  }
  return hits.sort((a, b) => b.score - a.score || a.module.name.localeCompare(b.module.name)).slice(0, limit)
}

/** loose subsequence bonus, capped so fuzzy never outranks a real substring */
export function subsequence(hay: string, needle: string): number {
  let i = 0
  let gaps = 0
  for (const ch of hay) {
    if (ch === needle[i]) {
      i++
      gaps = 0
    } else if (i > 0) gaps++
    if (i === needle.length) break
  }
  return i === needle.length ? Math.max(0, 60 - gaps) : 0
}

export function groupByCategory(hits: Hit[]): Map<Category, Hit[]> {
  const map = new Map<Category, Hit[]>()
  for (const h of hits) {
    const arr = map.get(h.module.category) ?? []
    arr.push(h)
    map.set(h.module.category, arr)
  }
  return map
}
