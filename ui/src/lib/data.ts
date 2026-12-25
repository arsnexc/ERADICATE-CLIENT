import raw from '../data/modules.json'
import type { ClientData, Module } from './types'

export const CLIENT = raw as unknown as ClientData
export const MODULES: Module[] = CLIENT.modules

export const byId = new Map(MODULES.map((m) => [m.id, m]))
export const countOf = (cat: string) => MODULES.filter((m) => m.category === cat).length
export const SETTING_TOTAL = MODULES.reduce((n, m) => n + m.settings.length, 0)
/** settings that mention "api key" — Addons.secret() keeps them out of exports */
export const SECRET_LABEL = /api[ -]?key/i
