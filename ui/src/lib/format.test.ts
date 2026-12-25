import { describe, expect, it } from 'vitest'
import { clampStep, decimalsFor, fmt, unitFor } from './format'
import type { Setting } from './types'

const s = (over: Partial<Setting>): Setting => ({ kind: 'slider', source: 'test', label: 'X', default: 0, ...over })

describe('formatting', () => {
  it('picks the unit the client implies', () => {
    expect(unitFor(s({ label: 'Range', max: 32 }))).toBe('m')
    expect(unitFor(s({ label: 'Field of View', max: 360 }))).toBe('°')
    expect(unitFor(s({ label: 'Fill Opacity', max: 100 }))).toBe('%')
    expect(unitFor(s({ label: 'Place delay', max: 20 }))).toBe('t')
  })

  it('formats numbers, booleans and ranges', () => {
    expect(fmt(10, s({ label: 'Range', max: 32, step: 1 }))).toBe('10m')
    expect(fmt(true, s({ kind: 'toggle' }))).toBe('on')
    expect(fmt([9, 11], s({ kind: 'range', label: 'Hit delay', max: 20, step: 1 }))).toBe('9–11t')
  })

  it('snaps to the declared step and clamps to bounds', () => {
    expect(clampStep(7.4, s({ min: 1, max: 8, step: 0.5 }))).toBe(7.5)
    expect(clampStep(120, s({ min: 0, max: 100, step: 1 }))).toBe(100)
    expect(clampStep(-5, s({ min: 0, max: 100, step: 1 }))).toBe(0)
    expect(decimalsFor(0.05)).toBe(2)
    expect(decimalsFor(1)).toBe(0)
  })
})
