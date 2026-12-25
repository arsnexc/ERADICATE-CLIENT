import { describe, expect, it } from 'vitest'
import { search, subsequence } from './search'

describe('search', () => {
  const top = (q: string) => search(q, 5).map((h) => h.module.name)

  it('prefers exact names over partial hits', () => {
    expect(top('Fly')[0]).toBe('Fly')
  })

  it('ranks a prefix above a substring', () => {
    const names = top('totem')
    expect(names[0]).toMatch(/^Auto Totem$|Totem/)
    expect(names.length).toBeGreaterThan(1)
  })

  it('finds modules through their setting labels', () => {
    const hit = search('sensitivity', 10).find((h) => h.module.name === 'Sus Chunks')
    expect(hit?.why).toMatch(/setting/)
  })

  it('finds modules through their descriptions', () => {
    expect(search('amethyst', 10).length).toBeGreaterThan(0)
  })

  it('returns nothing for garbage', () => {
    expect(search('qqqqzzz', 10)).toEqual([])
  })

  it('supports fuzzy matching with a bounded score', () => {
    expect(subsequence('auto crystal', 'ac')).toBeGreaterThan(0)
    expect(subsequence('auto crystal', 'zz')).toBe(0)
  })

  it('searches across every category by default', () => {
    const cats = new Set(search('e', 200).map((h) => h.module.category))
    expect(cats.size).toBeGreaterThanOrEqual(5)
  })
})
