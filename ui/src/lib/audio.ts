import type { Theme } from './theme'

let ctx: AudioContext | null = null
const ac = () => (ctx ??= new (window.AudioContext || (window as any).webkitAudioContext)())

/**
 * The old client shipped 112 keyboard .ogg files plus five sound packs.
 * The rebuild synthesises the same gestures instead, so the UI carries no assets.
 */
const PACKS: Record<Theme['sounds'], { f: number; q: number; d: number; type: OscillatorType }> = {
  glass: { f: 1750, q: 12, d: 0.07, type: 'triangle' },
  glide: { f: 880, q: 6, d: 0.12, type: 'sine' },
  pulse: { f: 420, q: 3, d: 0.09, type: 'square' },
  silk: { f: 1200, q: 20, d: 0.05, type: 'sine' },
  minecraft: { f: 300, q: 2, d: 0.06, type: 'square' },
}

export function blip(kind: 'on' | 'off' | 'tick' | 'open' | 'slide', theme: Theme) {
  if (!theme.volume) return
  try {
    const c = ac()
    if (c.state === 'suspended') void c.resume()
    const p = PACKS[theme.sounds] ?? PACKS.glass
    const o = c.createOscillator()
    const g = c.createGain()
    const f = c.createBiquadFilter()
    f.type = 'bandpass'
    f.frequency.value = p.f
    f.Q.value = p.q
    const base = kind === 'on' ? 1.25 : kind === 'off' ? 0.8 : kind === 'slide' ? 1.6 : 1
    o.type = p.type
    o.frequency.setValueAtTime(p.f * base, c.currentTime)
    if (kind === 'open') o.frequency.exponentialRampToValueAtTime(p.f * 1.5, c.currentTime + 0.08)
    g.gain.setValueAtTime(0, c.currentTime)
    g.gain.linearRampToValueAtTime(Math.min(0.5, theme.volume), c.currentTime + 0.008)
    g.gain.exponentialRampToValueAtTime(0.0001, c.currentTime + p.d)
    o.connect(f).connect(g).connect(c.destination)
    o.start()
    o.stop(c.currentTime + p.d + 0.02)
  } catch {
    /* audio is a garnish */
  }
}
