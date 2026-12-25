export interface Theme {
  name: 'noir' | 'frost' | 'glide'
  accent: string
  accentMode: 'static' | 'sheen' | 'dim'
  blur: boolean
  density: 'compact' | 'normal' | 'roomy'
  motion: boolean
  sounds: 'glass' | 'glide' | 'pulse' | 'silk' | 'minecraft'
  volume: number
  scale: number
  radius: number
  hudOpacity: number
  username: string
  tagline: string
}

/**
 * The palette is deliberately neutral: the reference interface has no coloured
 * accent at all — the "on" state is white. The ramp below is greys only.
 */
export const DEFAULT_THEME: Theme = {
  name: 'noir',
  accent: '#ffffff',   /* the reference's on-state is pure white, measured #ffffff */
  accentMode: 'static',
  blur: true,
  density: 'normal',
  motion: true,
  sounds: 'glass',
  volume: 0.35,
  scale: 1,
  radius: 16,
  hudOpacity: 0.94,
  username: 'salam4ik',
  tagline: 'winning is eradicate',
}

export const ACCENTS = [
  { hex: '#f5f5f5', label: 'White (default)' },
  { hex: '#dcdcdc', label: 'Bright grey' },
  { hex: '#b4b4b4', label: 'Silver' },
  { hex: '#8a8a8a', label: 'Grey' },
  { hex: '#5c5c5c', label: 'Dim' },
  { hex: '#ffffff', label: 'Pure white' },
  { hex: '#e8e8e8', label: 'Warm white' },
]

export const THEMES = [
  { id: 'noir', label: 'Noir', note: '#0a0a0a canvas' },
  { id: 'glide', label: 'Graphite', note: '#111111 canvas' },
] as const

export const ACCENT_MODES = [
  { id: 'static', label: 'Static' },
  { id: 'sheen', label: 'Sheen' },
  { id: 'dim', label: 'Dim' },
] as const

export const SOUND_PACKS = ['glass', 'glide', 'pulse', 'silk', 'minecraft'] as const

export function hexToRgb(hex: string): [number, number, number] {
  const h = hex.replace('#', '')
  const f = h.length === 3 ? h.split('').map((c) => c + c).join('') : h.padEnd(6, '0')
  const n = parseInt(f.slice(0, 6), 16)
  return [(n >> 16) & 255, (n >> 8) & 255, n & 255]
}

const luminance = (hex: string) => {
  const [r, g, b] = hexToRgb(hex)
  return (0.2126 * r + 0.7152 * g + 0.0722 * b) / 255
}

export function applyTheme(t: Theme) {
  const el = document.documentElement
  /* the canvas is near-black, always — a saved light theme resolves to noir */
  el.dataset.theme = t.name === 'frost' ? 'noir' : t.name
  el.dataset.accent = t.accentMode
  el.dataset.density = t.density
  el.dataset.blur = t.blur ? '1' : '0'
  el.dataset.motion = t.motion ? '1' : '0'
  const bright = luminance(t.accent) > 0.5
  el.style.setProperty('--accent', t.accent)
  el.style.setProperty('--accent-2', bright ? '#ffffff' : '#000000')
  el.style.setProperty('--accent-soft', bright ? 'rgba(255,255,255,0.06)' : 'rgba(0,0,0,0.05)')
  el.style.setProperty('--accent-line', bright ? 'rgba(255,255,255,0.14)' : 'rgba(0,0,0,0.16)')
  el.style.setProperty('--on-accent', bright ? '#000000' : '#ffffff')  /* thumb on an on-switch is #000 */
  el.style.setProperty('--anim-accent', `linear-gradient(90deg, ${mix(t.accent, -0.18)}, ${t.accent}, ${mix(t.accent, -0.18)})`)
  el.style.setProperty('--r-lg', `${t.radius}px`)
  /* module cards use a tighter cut of the same corner-radius setting */
  el.style.setProperty('--r-mod', `${Math.max(4, t.radius - 6)}px`)
  el.style.setProperty('--r-md', `${Math.max(8, t.radius - 4)}px`)
  // the reference's dropdown corner decays over ~8px at the default card radius
  el.style.setProperty('--r-sm', `${Math.max(6, t.radius - 8)}px`)
  el.style.setProperty('--hud-opacity', String(t.hudOpacity))
  el.style.zoom = String(t.scale)
}

/** nudge a grey lighter (+) or darker (−) without introducing any hue */
function mix(hex: string, amount: number): string {
  const [r, g, b] = hexToRgb(hex)
  const to = amount > 0 ? 255 : 0
  const p = Math.abs(amount)
  const c = (v: number) => Math.round(v + (to - v) * p)
  return '#' + [c(r), c(g), c(b)].map((v) => v.toString(16).padStart(2, '0')).join('')
}
