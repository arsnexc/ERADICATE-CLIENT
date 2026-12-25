export type SettingKind = 'toggle' | 'slider' | 'range' | 'select' | 'color' | 'text' | 'item' | 'key'

export interface Setting {
  kind: SettingKind
  /** the client-side class or builder that declared it (BoolSetting, flag, number, …) */
  source: string
  label: string
  help?: string
  default: unknown
  min?: number
  max?: number
  step?: number
  options?: string[]
  alpha?: number
  placeholder?: string
  section?: string
}

export interface Section { title: string; count: number }

export interface Module {
  id: string
  name: string
  description: string
  category: Category
  rawCategory: string | null
  klass: string
  base: string
  sections: Section[]
  settings: Setting[]
}

export interface ClientData { client: string; origin: string; version: string; modules: Module[] }

export type Category = 'combat' | 'movement' | 'visuals' | 'world' | 'server' | 'interface' | 'scripts'
