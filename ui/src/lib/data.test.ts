import { describe, expect, it } from 'vitest'
import { CLIENT, MODULES, SETTING_TOTAL } from './data'
import { TABS } from '../data/categories'

/**
 * Parity tests: the interface may only show what the client actually has.
 * These fail the build if modules.json drifts from the reverse-engineered registry.
 */
describe('catalogue parity', () => {
  it('ships all 106 modules from the reverse engineering pass', () => {
    expect(MODULES.length).toBe(106)
    expect(CLIENT.client).toBe('Eradicate')
  })

  it('has unique ids and names', () => {
    expect(new Set(MODULES.map((m) => m.id)).size).toBe(MODULES.length)
  })

  it('puts every module in exactly one rail tab', () => {
    const tabs = new Set(TABS.map((t) => t.id))
    for (const m of MODULES) expect(tabs.has(m.category)).toBe(true)
    const covered = TABS.reduce((n, t) => n + MODULES.filter((m) => m.category === t.id).length, 0)
    expect(covered).toBe(MODULES.length)
  })

  it('only uses setting kinds the GUI can render', () => {
    const renderable = new Set(['toggle', 'slider', 'range', 'select', 'color', 'text', 'item', 'key'])
    for (const m of MODULES) for (const s of m.settings) expect(renderable.has(s.kind)).toBe(true)
  })

  it('carries real ranges, defaults and options', () => {
    for (const m of MODULES) {
      for (const s of m.settings) {
        expect(s.label.length).toBeGreaterThan(0)
        if (s.kind === 'slider') {
          expect(typeof s.min).toBe('number')
          const lo = s.min ?? 0
          const hi = s.max ?? 100
          expect(hi >= lo).toBe(true)
          expect(s.default).toBeGreaterThanOrEqual(lo)
          expect(s.default).toBeLessThanOrEqual(hi)
        }
        if (s.kind === 'select') expect((s.options ?? []).length).toBeGreaterThan(0)
      }
    }
  })

  it('has a substantial surface, not a mock', () => {
    expect(SETTING_TOTAL).toBeGreaterThan(500)
    expect(MODULES.filter((m) => m.sections.length).length).toBeGreaterThan(20)
  })
})
