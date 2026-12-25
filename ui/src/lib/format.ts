import type { Setting } from './types'

/** Suffix the client implies from a label — 'Range' is blocks, 'Delay' is ticks. */
export function unitFor(s: Setting): string {
  const l = s.label.toLowerCase()
  if (/opacity|percent|alpha|chance|volume|probability|scale %/.test(l)) return '%'
  if (/fov|field of view|angle|yaw|pitch|rotation|arc|tilt/.test(l)) return '°'
  if (/tick|delay|interval|cooldown|hold/.test(l) && (s.max ?? 0) <= 120) return 't'
  if (/range|distance|radius|depth|height|reach|pixel|size|length/.test(l) && (s.max ?? 0) >= 2) return 'm'
  if (/hp|health|hearts/.test(l)) return ' HP'
  return ''
}

export function decimalsFor(step: number | undefined): number {
  if (!step || Number.isInteger(step)) return 0
  const t = step.toString()
  return t.includes('.') ? Math.min(2, t.split('.')[1].length) : 1
}

export function fmt(value: unknown, s: Setting): string {
  if (typeof value === 'boolean') return value ? 'on' : 'off'
  if (typeof value === 'number') {
    const d = decimalsFor(s.step)
    return `${d ? value.toFixed(d) : String(value)}${unitFor(s)}`
  }
  if (Array.isArray(value)) return `${value[0]}–${value[1]}${unitFor(s)}`
  return String(value ?? '')
}

export function clampStep(v: number, s: Setting): number {
  const min = s.min ?? 0
  const max = s.max ?? 100
  const step = s.step ?? 1
  const snapped = Math.round((v - min) / step) * step + min
  const fixed = Math.round(snapped * 1e4) / 1e4
  return Math.min(max, Math.max(min, fixed))
}

const KEYS: Record<string, string> = {
  ' ': 'SPACE', Control: 'CTRL', Shift: 'SHIFT', Alt: 'ALT', Tab: 'TAB', Escape: 'ESC', Enter: 'ENTER',
  ArrowUp: '↑', ArrowDown: '↓', ArrowLeft: '←', ArrowRight: '→', Backspace: '⌫',
  Button_1: 'MOUSE 1', Button_2: 'MOUSE 2', Button_3: 'MOUSE 3',
}

export function keyName(e: KeyboardEvent | string): string {
  const code = typeof e === 'string' ? e : e.code
  const label = typeof e === 'string' ? e : e.key
  if (KEYS[code]) return KEYS[code]
  if (KEYS[label]) return KEYS[label]
  if (/^Key([A-Z])$/.test(code)) return code.slice(3)
  if (/^Digit(\d)$/.test(code)) return code.slice(5)
  return (label || code || '?').toUpperCase().slice(0, 10)
}

export const humanDate = (d = new Date()) =>
  `${String(d.getDate()).padStart(2, '0')}.${String(d.getMonth() + 1).padStart(2, '0')}.${String(d.getFullYear()).slice(2)}`
