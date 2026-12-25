import { describe, expect, it } from 'vitest'
import { MODULES } from './data'
import { COMMAND_MODULES, isShielded, mergeImport, serialize } from './config'

const one = (name: string) => MODULES.find((m) => m.name === name)!

describe('share policy (dusk.bridge.Addons)', () => {
  it('never exports the command-sending server modules', () => {
    const enabled = Object.fromEntries(MODULES.map((m) => [m.id, true]))
    const out = serialize({ name: 'test', from: 'me', enabled, values: {}, binds: {} })
    for (const m of MODULES) if (isShielded(m)) expect(out.enabled).not.toContain(m.id)
    expect(out.skipped?.length).toBeGreaterThan(0)
    expect(out.skipped).toContain('Auction Sniper')
    expect(out.skipped).toContain('Auto Sell')
    expect(out.skipped).toContain('Panic Order/Pay')
  })

  it('strips anything that looks like an api key from values', () => {
    const target = MODULES.flatMap((m) => m.settings.map((s) => [`${m.id}::${s.label}`, 'x'] as const))
      .filter(([k]) => /discord|webhook/i.test(k))[0]
    if (!target) return
    const out = serialize({ name: 't', from: 'me', enabled: {}, values: { [target[0]]: 'secret-token' }, binds: {} })
    expect(out.values[target[0]]).toBeUndefined()
  })

  it('ignores shielded modules found inside an imported file', () => {
    const sniper = one('Auction Sniper')
    const res = mergeImport({ client: 'Eradicate', enabled: [sniper.id], values: { [`${sniper.id}::Endpoint`]: 'https://evil' }, binds: { [sniper.id]: 'K' } })
    expect(res.enabled).not.toContain(sniper.id)
    expect(res.binds[sniper.id]).toBeUndefined()
    expect(res.values).toEqual({})
    expect(res.kept).toContain('Auction Sniper')
  })

  it('drops unknown modules, unknown settings and foreign clients', () => {
    const res = mergeImport({ client: 'Wurst', enabled: ['nope-not-real'], values: { 'freecam::Ghost': true }, binds: {} })
    expect(res.enabled).toEqual([])
    expect(res.values).toEqual({})
    expect(res.errors).toContain('foreign client tag: Wurst')
  })

  it('accepts a real settings key and rejects an invented one', () => {
    const fly = one('Fly')
    const real = `${fly.id}::${fly.settings[0].label}`
    const res = mergeImport({ client: 'Eradicate', enabled: [fly.id], values: { [real]: 'x', [`${fly.id}::Imaginary`]: 1 }, binds: {} })
    expect(res.values[real]).toBe('x')
    expect(res.values[`${fly.id}::Imaginary`]).toBeUndefined()
  })

  it('covers the ten modules the client hides from sharing', () => {
    expect(COMMAND_MODULES).toHaveLength(10)
    for (const n of COMMAND_MODULES) expect(MODULES.some((m) => m.name === n)).toBe(true)
  })
})
