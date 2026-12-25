import type { ReactNode } from 'react'

/**
 * Icon set — one 24×24 stroke grid, 1.7px, round caps.
 * The old UI drew its own vector glyph table in Java; this is a clean rebuild
 * in SVG so icons stay crisp at every GUI scale and follow `currentColor`.
 */
const P: Record<string, string> = {
  /* filled silhouettes (prefix F:) — the reference rail glyphs are solid, not hairline */
  sword: 'F:M12.6 11.4 18.9 4.1q.7-.9 1.5-.3.8.6.1 1.5l-5.9 7.3ZM8.6 10.8l1.2-1.2 4.6 4.6-1.2 1.2ZM10.9 11.9l1.2 1.2-4 4-1.2-1.2ZM6.2 16.1a1.7 1.7 0 1 1-.01 0Z',
  run: 'F:M12.6 5.2a2.3 2.3 0 1 1 .01 0ZM10.6 8.1l3.4 1.1-1.6 4.9-3.2-1.2ZM15.6 9.6l4.4.7-.3 2.2-4.4-.8ZM11.1 8.6l-2.2 2.6.7 2.6 1.8-.7 2.2-3.7ZM13.6 13l3.9 1.1-.5 2.1-3.8-1.1ZM16.4 15.7l2 .6-.5 4.4-2.1-.6ZM11.6 12.9l1.8 1-3.9 6.1-1.9-1.3Z',
  eye: 'F:M2.2 12S5.8 5.2 12 5.2 21.8 12 21.8 12 18.2 18.8 12 18.8 2.2 12 2.2 12ZM12 9.2a2.8 2.8 0 1 0 0 5.6 2.8 2.8 0 1 0 0-5.6Z',
  user: 'F:M7.8 12a4.2 4.2 0 1 1 8.4 0 4.2 4.2 0 1 1-8.4 0ZM3.4 20.6a8.6 7 0 0 1 17.2 0Z',
  gift: 'F:M6.8 4.4a2.4 2.2 0 1 1 .01 0ZM17.2 4.4a2.4 2.2 0 1 1 .01 0ZM3 10.6h7.6v9H3ZM13.4 10.6H21v9h-7.6ZM6.2 10.6h1.2v9H6.2ZM16.6 10.6h1.2v9h-1.2Z',
  burst: 'M10 12a2 2 0 1 1 4 0 2 2 0 1 1-4 0M12 2.8v2.6M12 18.6v2.6M2.8 12h2.6M18.6 12h2.6M5.2 5.2l1.8 1.8M17 17l1.8 1.8M18.8 5.2L17 7M7 17l-1.8 1.8',
  blade: 'M12 3v12M8 19h8M9 6l3-3 3 3v7l-3 3-3-3z',
  foot: 'M7 4h3l1 6c0 2-1 3-1 5v4H8v-6c0-2 1-3 1-5S7 6 7 4m9 2h2v6h-2zM7 13h4',
  bolt: 'M13 2 4.5 13.5H11l-1 8.5L19 10h-6.5z',
  'eye-off': 'M3 3l18 18M10.6 6.1A9.7 9.7 0 0 1 12 6c6 0 9.5 6 9.5 6a17 17 0 0 1-3.2 3.9M6.3 8.2A17 17 0 0 0 2.5 12S6 18 12 18a9.4 9.4 0 0 0 3.4-.6M9.9 9.9a3 3 0 0 0 4.2 4.2',
  'user-x': 'M4 21v-1a6 6 0 0 1 6-6h1M12 11a4 4 0 1 0 0-8 4 4 0 0 0 0 8M16 16l5 5m0-5-5 5',
  code: 'M8 8 4 12l4 4m8-8 4 4-4 4m-3-11-2 14',
  sliders: 'M4 7h10m4 0h2M4 17h4m4 0h8M14 4v6M8 14v6',
  terminal: 'M4 5h16v14H4zM7 10l2 2-2 2m5 0h4',
  folder: 'M3 7a2 2 0 0 1 2-2h4l2 2h8a2 2 0 0 1 2 2v8a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z',
  save: 'M5 4h11l3 3v13H5zM8 4v6h8V4M8 20v-6h8v6',
  keyboard: 'M3 7h18v10H3zM6.5 10.5h.01M10 10.5h.01M13.5 10.5h.01M17 10.5h.01M7 14h10',
  palette: 'M12 3a9 9 0 1 0 0 18c1.5 0 2-1 2-2s-.5-2 1-2h2a4 4 0 0 0 4-4c0-5-4-10-9-10M7.5 12a1.5 1.5 0 1 0 0-3 1.5 1.5 0 0 0 0 3m4 3a1.5 1.5 0 1 0 0-3 1.5 1.5 0 0 0 0 3m4-5a1.5 1.5 0 1 0 0-3 1.5 1.5 0 0 0 0 3',
  search: 'M11 18a7 7 0 1 0 0-14 7 7 0 0 0 0 14m5-2 4 4',
  check: 'M4 12.5 9.5 18 20 6',
  chevron: 'm6 9 6 6 6-6',
  dots: 'M5 12h.01M12 12h.01M19 12h.01',
  plus: 'M12 5v14M5 12h14',
  minus: 'M5 12h14',
  close: 'M6 6l12 12M18 6 6 18',
  trash: 'M4 7h16M9 7V4h6v3M6 7l1 13h10l1-13M10 11v6m4-6v6',
  copy: 'M9 9h11v11H9zM15 9V4H4v11h5',
  download: 'M12 4v11m0 0-4-4m4 4 4-4M5 20h14',
  upload: 'M12 20V9m0 0 4 4M12 9l-4 4M5 4h14',
  refresh: 'M20 12a8 8 0 1 1-2.3-5.6M20 4v5h-5',
  shield: 'M12 3l8 3v6c0 4.5-3.2 7.6-8 9-4.8-1.4-8-4.5-8-9V6z',
  heart: 'M12 20s-7-4.3-7-9.3A3.7 3.7 0 0 1 12 8a3.7 3.7 0 0 1 7 2.7c0 5-7 9.3-7 9.3',
  gem: 'M6 3h12l3 6-9 12L3 9zM3 9h18M9 3 6 9l6 12 6-12-3-6',
  crosshair: 'M12 21a9 9 0 1 0 0-18 9 9 0 0 0 0 18M12 3v4m0 10v4M3 12h4m10 0h4',
  target: 'M12 21a9 9 0 1 0 0-18 9 9 0 0 0 0 18m0-5a4 4 0 1 0 0-8 4 4 0 0 0 0 8M12 12h.01',
  pick: 'M14 3l7 7-2 2-1-1-8 8 1 1-2 2-7-7 2-2 1 1 8-8-1-1z',
  cube: 'M12 3l8 4.5v9L12 21l-8-4.5v-9zM4 7.5l8 4.5 8-4.5M12 12v9',
  feather: 'M20 4c-6 0-13 4-14 12l-2 4m4-6h6m-4-4h6M20 4c0 6-4 11-11 12',
  wings: 'M12 6c-3-2-7-2-9 0 3 1 5 3 6 6 1-3 3-4 6-4m3 2c2 0 4 1 5 3-2-1-4-1-6 0',
  wave: 'M2 8c3 0 3 3 6 3s3-3 6-3 3 3 6 3M2 15c3 0 3 3 6 3s3-3 6-3 3 3 6 3',
  flame: 'M12 21c3.5 0 6-2.4 6-5.5 0-4.5-5-6-5-10.5-3 2-5 4.5-5 8 0 1.5.5 2.5.5 2.5S8 14 8.5 12C7 13.5 6 15 6 17.5 6 19.5 8.5 21 12 21',
  snow: 'M12 2v20M4 6l16 12M20 6 4 18M9 4l3 3 3-3M9 20l3-3 3 3',
  sun: 'M12 17a5 5 0 1 0 0-10 5 5 0 0 0 0 10M12 2v2m0 16v2M2 12h2m16 0h2M5 5l1.5 1.5M17.5 17.5 19 19M19 5l-1.5 1.5M6.5 17.5 5 19',
  moon: 'M20 14.5A8.5 8.5 0 0 1 9.5 4a8.5 8.5 0 1 0 10.5 10.5',
  cloud: 'M7 18a4 4 0 0 1-.6-8A5.5 5.5 0 0 1 17 11a3.5 3.5 0 0 1 0 7z',
  music: 'M9 18V5l11-2v13M9 18a3 3 0 1 1-6 0 3 3 0 0 1 6 0m11-2a3 3 0 1 1-6 0 3 3 0 0 1 6 0',
  clock: 'M12 21a9 9 0 1 0 0-18 9 9 0 0 0 0 18M12 7v5l4 2',
  gauge: 'M4 18a8 8 0 1 1 16 0M12 14l4-4',
  wifi: 'M5 12a10 10 0 0 1 14 0M8 15.5a6 6 0 0 1 8 0M12 19h.01M2 8.5a15 15 0 0 1 20 0',
  radar: 'M12 12 8 6m4 6 6-2m-6 2v6M12 3a9 9 0 1 0 6.4 15.4',
  map: 'M9 4 3 6v14l6-2 6 2 6-2V4l-6 2zM9 4v14m6-12v14',
  list: 'M8 6h13M8 12h13M8 18h13M3.5 6h.01M3.5 12h.01M3.5 18h.01',
  layers: 'M12 3 3 8l9 5 9-5zM3 13l9 5 9-5M3 16.5l9 5 9-5',
  camera: 'M4 8h3l2-2.5h6L17 8h3v11H4zM12 17a3.5 3.5 0 1 0 0-7 3.5 3.5 0 0 0 0 7',
  sparkles: 'M12 3l1.7 4.3L18 9l-4.3 1.7L12 15l-1.7-4.3L6 9l4.3-1.7zM18.5 15l.9 2.1 2.1.9-2.1.9-.9 2.1-.9-2.1-2.1-.9 2.1-.9z',
  tag: 'M4 4h7l9 9-7 7-9-9zM8.5 8.5h.01',
  cart: 'M4 5h2l2 9h9l2-6H7M9 20h.01M17 20h.01',
  card: 'M3 6h18v12H3zM3 10h18M7 15h3',
  chart: 'M4 20V9m5 11V4m5 16v-7m5 7V7M2 20h20',
  dice: 'M4 4h16v16H4zM9 9h.01M15 9h.01M12 12h.01M9 15h.01M15 15h.01',
  video: 'M3 6h13v12H3zM16 10l5-3v10l-5-3z',
  anchor: 'M12 7a2.5 2.5 0 1 0 0-5 2.5 2.5 0 0 0 0 5M12 7v14M5 13a7 7 0 0 0 14 0M4 13h2m12 0h2',
  timer: 'M12 21a8 8 0 1 0 0-16 8 8 0 0 0 0 16M12 9v4l3 1M9 2h6',
  bag: 'M6 8h12l1 12H5zM9 8a3 3 0 0 1 6 0',
  link: 'M9.5 14.5 14.5 9.5M8 12l-2 2a3.5 3.5 0 0 0 5 5l2-2m1-8 2-2a3.5 3.5 0 0 1 5 5l-2 2',
  lock: 'M6 11h12v9H6zM9 11V8a3 3 0 0 1 6 0v3M12 15v2',
  drop: 'M12 3s6 6.5 6 10a6 6 0 1 1-12 0c0-3.5 6-10 6-10',
  shirt: 'M8 4 4 6.5 6 11l2-1v10h8V10l2 1 2-4.5L16 4a4 4 0 0 1-8 0',
  bell: 'M6 16V11a6 6 0 1 1 12 0v5l2 2H4zM10 21h4',
  alert: 'M12 4 3 20h18zM12 10v5m0 2.5h.01',
  grid: 'M4 4h7v7H4zM13 4h7v7h-7zM4 13h7v7H4zM13 13h7v7h-7z',
  compass: 'M12 21a9 9 0 1 0 0-18 9 9 0 0 0 0 18m3.5-12.5-2 5-5 2 2-5z',
  bot: 'M7 9h10v8H7zM12 5v4M9 13h.01m6 0h.01M4 12h3m10 0h3',
  mask: 'M4 6h16v6a8 8 0 0 1-16 0zM9 10h.01m6 0h.01M9 15c1.8 1.4 4.2 1.4 6 0',
  hammer: 'M13 4l7 7-3 3-7-7zM10 7 3 14l4 4 7-7',
  arrow: 'M5 12h13m0 0-5-5m5 5-5 5',
  book: 'M4 5a2 2 0 0 1 2-2h13v18H6a2 2 0 0 1-2-2zM19 17H6a2 2 0 0 0-2 2',
  cursor: 'M5 3l6 18 2.5-6.5L20 12z',
  star: 'M12 3.5 14.6 9l5.9.8-4.3 4.1 1.1 5.9-5.3-2.9-5.3 2.9 1.1-5.9L3.5 9.8 9.4 9z',
  play: 'M7 4l12 8-12 8z',
  stop: 'M6 6h12v12H6z',
  'logo-e': 'M6 5h12M6 12h8M6 19h12',
}

export type IconProps = { name: string; size?: number; className?: string; strokeWidth?: number }

export function Icon({ name, size = 18, className, strokeWidth = 1.7 }: IconProps): ReactNode {
  const d = P[name] ?? P.grid
  /* F: paths are solid silhouettes (the reference rail glyphs); the rest are hairline strokes */
  if (d.startsWith('F:')) {
    return (
      <svg
        viewBox="0 0 24 24"
        width={size}
        height={size}
        fill="currentColor"
        className={className}
        aria-hidden="true"
        focusable="false"
      >
        <path d={d.slice(2)} fillRule="evenodd" />
      </svg>
    )
  }
  return (
    <svg
      viewBox="0 0 24 24"
      width={size}
      height={size}
      fill="none"
      stroke="currentColor"
      strokeWidth={strokeWidth}
      strokeLinecap="round"
      strokeLinejoin="round"
      className={className}
      aria-hidden="true"
      focusable="false"
    >
      <path d={d} />
    </svg>
  )
}

export const hasIcon = (n: string) => n in P

/** module name → glyph. Keyword table, in priority order; falls back per category. */
const KEYWORDS: [RegExp, string][] = [
  [/anchor/, 'anchor'],
  [/crystal|geode|netherite|ingot|pearl/, 'gem'],
  [/knockback|velocity/, 'burst'],
  [/aura|trigger|aim|hit|reach|hitbox|kill|attack|critical/, 'target'],
  [/totem|shield|protect|shield breaker|anti/, 'shield'],
  [/mace|hammer|spear|bow|weapon/, 'hammer'],
  [/swap|hotbar|inventory|double hand|equip/, 'bag'],
  [/l-step|sky wave|side glide|citrus|ribbon|shuffle|clockwork|comet|velvet|laser|windmill|billy|bounce|wave rider/, 'music'],
  [/fly|elytra|glide|trident|boat/, 'wings'],
  [/speed|fast|sprint|jump|entity speed|timer|strafe/, 'bolt'],
  [/no fall|slow|spider|jesus|liquid/, 'drop'],
  [/sneak|deep|hide/, 'eye-off'],
  [/freecam|camera|panorama|freelook/, 'camera'],
  [/light|fullbright|sun|clear view|shockwave|atmosphere|weather/, 'sun'],
  [/esp|radar|sus|cord|finder|scanner|chunk/, 'radar'],
  [/spawner|flame|fire|burn|blast|smoke|particle/, 'flame'],
  [/snow|ice|frost/, 'snow'],
  [/cloud|rain|sky/, 'cloud'],
  [/name ?tag|username|name protect/, 'tag'],
  [/watermark/, 'sparkles'],
  [/module list|arraylist/, 'list'],
  [/clock|time/, 'clock'],
  [/coord|position|block entity|storage|activity/, 'map'],
  [/fps|performance|tps|ping|cps/, 'gauge'],
  [/key|input|creamy|keyboard/, 'keyboard'],
  [/spotify|music|emote|sound|audio|now playing|beat|choreo|dance/, 'music'],
  [/auction|sell|shop|pay|order|balance|cart|money|rtp|home/, 'cart'],
  [/gamble|dice|wheel/, 'dice'],
  [/staff|live|stream|video/, 'video'],
  [/fake|mask/, 'mask'],
  [/relog|reconnect|auto ?log|panic/, 'refresh'],
  [/auto ?mine|tool|pick/, 'pick'],
  [/cosmetic|wardrobe|plate|cap|outfit|wear|skin/, 'shirt'],
  [/click ?gui|gui|menu|layout|widget|hud|panor|effects/, 'layers'],
  [/config|slot|profile/, 'folder'],
  [/macro|script|command|cmd|console/, 'terminal'],
  [/lock|private|secret|api/, 'lock'],
  [/emote|dance|wave/, 'wave'],
  [/item glow|glint|item/, 'star'],
  [/player|user|freelook/, 'user'],
  [/grid|block/, 'grid'],
  [/bot|autoclick|auto/, 'bot'],
]

const CAT_FALLBACK: Record<string, string> = {
  combat: 'sword',
  movement: 'foot',
  visuals: 'eye',
  world: 'compass',
  server: 'gift',
  interface: 'sliders',
  scripts: 'code',
}

export function iconFor(name: string, category = 'interface'): string {
  const n = name.toLowerCase()
  for (const [re, icon] of KEYWORDS) if (re.test(n)) return icon
  return CAT_FALLBACK[category] ?? 'sliders'
}

export function logoMark(size = 24) {
  /** The "æ" ligature on the white tile, drawn stroke by stroke to the reference tile. */
  return (
    <svg viewBox="0 0 24 24" width={size} height={size} fill="none" aria-hidden="true">
      <g stroke="currentColor" strokeWidth="2.2" strokeLinecap="round" strokeLinejoin="round">
        <path d="M6.5 8.5h4a4.5 4.5 0 0 1 4.5 4.5 4.5 4.5 0 0 1-4 3.5h6.5" />
        <path d="M6.5 12.5h11" />
        <path d="M13.5 8.5a4.5 4.5 0 0 1 4 4" />
        <path d="M6.5 12.5a4.5 4.5 0 0 0 4.5 4.5c1.3 0 2.3-.6 3.1-1.6" />
      </g>
    </svg>
  )
}
