export interface Theme {
  name: 'noir' | 'frost' | 'glide'
  accent: string
  accentMode: 'static' | 'rainbow' | 'galaxy'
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

export const DEFAULT_THEME: Theme = {
  name: 'noir',
  accent: '#8b5cf6', // dev/sober/setting/ColorSetting('Accent', …, new Color(139, 92, 246, 255))
  accentMode: 'static',
  blur: true,
  density: 'normal',
  motion: true,
  sounds: 'glass',
  volume: 0.35,
  scale: 1,
  radius: 18,
  hudOpacity: 0.92,
  username: 'salam4ik',
  tagline: 'winning is eradicate',
}

/** swatches taken from colours the client itself ships with */
export const ACCENTS = [
  { hex: '#8b5cf6', label: 'Accent (default)' },
  { hex: '#ffba48', label: 'Sus marker' },
  { hex: '#48dbfb', label: 'Frost' },
  { hex: '#4ade80', label: 'Verdant' },
  { hex: '#ff5f6d', label: 'Glint' },
  { hex: '#f5a3ff', label: 'Galaxy' },
  { hex: '#f4f4f6', label: 'Noir white' },
]

export const THEMES = [
  { id: 'noir', label: 'Noir', note: 'near-black, white ink' },
  { id: 'frost', label: 'Frost', note: 'light glass' },
  { id: 'glide', label: 'Glide', note: 'graphite + cool lines' },
] as const

export const SOUND_PACKS = ['glass', 'glide', 'pulse', 'silk', 'minecraft'] as const

export function hexToRgb(hex: string): [number, number, number] {
  const h = hex.replace('#', '')
  const f = h.length === 3 ? h.split('').map((c) => c + c).join('') : h.padEnd(6, '0')
  const n = parseInt(f.slice(0, 6), 16)
  return [(n >> 16) & 255, (n >> 8) & 255, n & 255]
}

const mix = (hex: string, amount: number): string => {
  const [r, g, b] = hexToRgb(hex)
  const to = amount > 0 ? 255 : 0
  const p = Math.abs(amount)
  const c = (v: number) => Math.round(v + (to - v) * p)
  return '#' + [c(r), c(g), c(b)].map((v) => v.toString(16).padStart(2, '0')).join('')
}

/** keep the hue, push it toward cyan for the gradient tail */
function shift(hex: string): string {
  const [r, g, b] = hexToRgb(hex)
  if (b > 200 && r > 120 && g < 180) return '#22d3ee'
  return mix(hex, 0.3)
}

export function applyTheme(t: Theme) {
  const el = document.documentElement
  el.dataset.theme = t.name
  el.dataset.accent = t.accentMode
  el.dataset.density = t.density
  el.dataset.blur = t.blur ? '1' : '0'
  el.dataset.motion = t.motion ? '1' : '0'
  const [r, g, b] = hexToRgb(t.accent)
  el.style.setProperty('--accent', t.accent)
  // violet → cyan is the accent pairing this genre settled on; the second stop only
  // shows up in gradients (avatar, fills, logo) so a lone accent stays monochrome
  el.style.setProperty('--accent-2', t.accentMode === 'static' ? shift(t.accent) : '#48dbfb')
  el.style.setProperty('--r-lg', `${t.radius}px`)
  el.style.setProperty('--r-md', `${Math.max(8, t.radius - 4)}px`)
  el.style.setProperty('--r-sm', `${Math.max(6, t.radius - 8)}px`)
  el.style.setProperty('--accent-soft', `rgba(${r},${g},${b},0.16)`)
  el.style.setProperty('--accent-line', `rgba(${r},${g},${b},0.36)`)
  el.style.setProperty('--hud-opacity', String(t.hudOpacity))
  el.style.setProperty('--gui-scale', String(t.scale))
  el.style.zoom = String(t.scale)
}
