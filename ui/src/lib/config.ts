import { CLIENT, MODULES, SECRET_LABEL } from './data'
import type { Module } from './types'

export const NS = 'eradicate.v2'
export const KEY_ENABLED = `${NS}.enabled`
export const KEY_VALUES = `${NS}.values`
export const KEY_BINDS = `${NS}.binds`
export const KEY_THEME = `${NS}.theme`
export const KEY_CONFIG = `${NS}.config`
export const KEY_CONFIGS = `${NS}.configs`

export interface ConfigMeta {
  name: string
  savedAt: string
  modules: number
  settings: number
  shared: boolean
  payload: ShareFile
}

export interface ShareFile {
  client: 'Eradicate'
  version: string
  from: string
  name: string
  enabled: string[]
  binds: Record<string, string>
  values: Record<string, unknown>
  skipped?: string[]
}

export function loadJSON<T>(key: string, fallback: T): T {
  try {
    const raw = localStorage.getItem(key)
    return raw ? (JSON.parse(raw) as T) : fallback
  } catch {
    return fallback
  }
}

export function saveJSON(key: string, value: unknown, sub?: string) {
  try {
    localStorage.setItem(sub ? `${key}.${sub}` : key, JSON.stringify(value))
  } catch {
    /* private mode / quota — the session keeps working in memory */
  }
}

/**
 * The share policy is inherited from the client's own bridge:
 *   dusk.bridge.Addons.secret()  — nothing whose label mentions an api key leaves the file
 *   dusk.bridge.Addons.share()   — DONUT modules that send commands are never exported
 * and the UI states it verbatim:
 *   "Imported configs never change Auction Sniper, Auto Sell or Panic Order,
 *    because they send commands."
 */
export const COMMAND_MODULES = [
  'Gamble', 'Panic Order/Pay', 'Auto Shop', 'RTP Method', 'Relog Method',
  'Home Reset', 'Key Homesetter', 'Auction Sniper', 'Auto Sell', 'Auto Reconnect',
]
const SHIELDED = new Set(COMMAND_MODULES)

export function isShielded(m: Module) {
  return m.category === 'server' && SHIELDED.has(m.name)
}

export function serialize(opts: {
  name: string
  from: string
  enabled: Record<string, boolean>
  values: Record<string, unknown>
  binds: Record<string, string>
}): ShareFile {
  const enabled: string[] = []
  const values: Record<string, unknown> = {}
  const skipped: string[] = []
  for (const m of MODULES) {
    if (isShielded(m)) {
      if (opts.enabled[m.id]) skipped.push(m.name)
      continue
    }
    if (opts.enabled[m.id]) enabled.push(m.id)
    for (const s of m.settings) {
      if (SECRET_LABEL.test(s.label)) continue
      const key = `${m.id}::${s.label}`
      if (key in opts.values) values[key] = opts.values[key]
    }
  }
  const binds: Record<string, string> = {}
  for (const [id, k] of Object.entries(opts.binds)) {
    const m = MODULES.find((x) => x.id === id)
    if (m && !isShielded(m)) binds[id] = k
  }
  return {
    client: 'Eradicate',
    version: CLIENT.version,
    from: opts.from,
    name: opts.name,
    enabled,
    binds,
    values,
    skipped: skipped.length ? skipped : undefined,
  }
}

/**
 * The saved-config list, shared by the Configurations panel and the save tile in
 * the top bar so both write the same record. Saving goes through serialize(), so
 * a local snapshot follows the same shielded-module policy as a share file.
 */
export interface SavedConfig {
  name: string
  savedAt: string
  enabled: string[]
  values: Record<string, unknown>
  binds: Record<string, string>
}

export const savedChanged = new EventTarget()

const stamp = () => new Date().toISOString().slice(0, 16).replace('T', ' ')

export function readSaved(): SavedConfig[] {
  return loadJSON<SavedConfig[]>(KEY_CONFIGS, [])
}

export function saveSessionConfig(opts: {
  name: string
  from: string
  enabled: Record<string, boolean>
  values: Record<string, unknown>
  binds: Record<string, string>
}): SavedConfig {
  const s = serialize(opts)
  const entry: SavedConfig = {
    name: s.name,
    savedAt: stamp(),
    enabled: s.enabled,
    values: s.values,
    binds: s.binds,
  }
  const rest = readSaved().filter((c) => c.name !== entry.name)
  saveJSON(KEY_CONFIGS, [...rest, entry])
  savedChanged.dispatchEvent(new Event('change'))
  return entry
}

export interface ImportResult {
  enabled: string[]
  values: Record<string, unknown>
  binds: Record<string, string>
  kept: string[]
  errors: string[]
}

/** Merge an imported file, never touching the command-sending modules. */
export function mergeImport(file: unknown): ImportResult {
  const out: ImportResult = { enabled: [], values: {}, binds: {}, kept: [], errors: [] }
  if (!file || typeof file !== 'object') {
    out.errors.push('not a config file')
    return out
  }
  const f = file as Partial<ShareFile>
  if (f.client && f.client !== 'Eradicate') out.errors.push(`foreign client tag: ${f.client}`)
  const known = new Map(MODULES.map((m) => [m.id, m]))
  for (const id of f.enabled ?? []) {
    const m = known.get(id)
    if (!m) continue
    if (isShielded(m)) {
      out.kept.push(m.name)
      continue
    }
    out.enabled.push(id)
  }
  for (const [key, value] of Object.entries(f.values ?? {})) {
    const [id, label] = key.split('::')
    const m = known.get(id)
    if (!m || isShielded(m)) continue
    if (!m.settings.some((s) => s.label === label)) continue
    if (SECRET_LABEL.test(label)) continue
    out.values[key] = value
  }
  for (const [id, k] of Object.entries(f.binds ?? {})) {
    const m = known.get(id)
    if (m && !isShielded(m) && typeof k === 'string') out.binds[id] = k
  }
  return out
}

export function download(name: string, text: string) {
  const url = URL.createObjectURL(new Blob([text], { type: 'application/json' }))
  const a = document.createElement('a')
  a.href = url
  a.download = name.endsWith('.json') ? name : `${name}.eradicate.json`
  a.click()
  setTimeout(() => URL.revokeObjectURL(url), 4000)
}
