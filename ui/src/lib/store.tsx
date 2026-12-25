import {
  createContext, useCallback, useContext, useEffect, useMemo, useReducer, type ReactNode,
} from 'react'
import { CLIENT, MODULES, byId } from './data'
import type { Category, Module, Setting } from './types'
import { DEFAULT_THEME, applyTheme, type Theme } from './theme'
import { KEY_BINDS, KEY_CONFIG, KEY_ENABLED, KEY_THEME, KEY_VALUES, loadJSON, saveJSON } from './config'

export type Layout = 'grid' | 'list'
export type Panel = 'none' | 'config' | 'theme' | 'binds' | 'account'

export interface Toast { id: number; text: string; icon?: string }

export interface State {
  tab: Category
  query: string
  layout: Layout
  open: string | null
  enabled: Record<string, boolean>
  values: Record<string, unknown>
  binds: Record<string, string>
  theme: Theme
  panel: Panel
  toasts: Toast[]
  hud: boolean
  menu: boolean
  activeConfig: string
}

type Action =
  | { t: 'tab'; tab: Category }
  | { t: 'query'; q: string }
  | { t: 'layout'; layout: Layout }
  | { t: 'open'; id: string | null }
  | { t: 'toggle'; id: string }
  | { t: 'set'; id: string; label: string; value: unknown }
  | { t: 'resetModule'; id: string }
  | { t: 'resetAll' }
  | { t: 'bind'; id: string; key: string | null }
  | { t: 'theme'; patch: Partial<Theme> }
  | { t: 'panel'; panel: Panel }
  | { t: 'toast'; toast: Toast }
  | { t: 'dropToast'; id: number }
  | { t: 'hud'; on: boolean }
  | { t: 'menu'; on?: boolean }
  | { t: 'activeConfig'; name: string }
  | { t: 'apply'; values: Record<string, unknown>; enabled: string[]; binds: Record<string, string> }

/** the widgets that make the client visible on first run */
export const seedEnabled = (): Record<string, boolean> => {
  const on: Record<string, boolean> = {}
  for (const id of ['watermark', 'module-list', 'fps', 'ping', 'tps', 'coordinates', 'clock',
                    // two combat modules so the default tab opens on live cards,
                    // the way the reference menu shows its enabled set
                    'auto-totem', 'aim-assist']) {
    if (byId.has(id)) on[id] = true
  }
  return on
}

export function reducer(s: State, a: Action): State {
  switch (a.t) {
    case 'tab': return { ...s, tab: a.tab, open: null, query: '' }
    case 'query': return { ...s, query: a.q }
    case 'layout': return { ...s, layout: a.layout }
    case 'open': return { ...s, open: s.open === a.id ? null : a.id }
    case 'toggle': return { ...s, enabled: { ...s.enabled, [a.id]: !s.enabled[a.id] } }
    case 'set': return { ...s, values: { ...s.values, [`${a.id}::${a.label}`]: a.value } }
    case 'resetModule': {
      const m = byId.get(a.id)
      if (!m) return s
      const values = { ...s.values }
      for (const st of m.settings) delete values[`${m.id}::${st.label}`]
      return { ...s, values }
    }
    case 'resetAll': return { ...s, values: {}, binds: {}, enabled: seedEnabled() }
    case 'bind': {
      const binds = { ...s.binds }
      if (a.key) binds[a.id] = a.key
      else delete binds[a.id]
      return { ...s, binds }
    }
    case 'theme': return { ...s, theme: { ...s.theme, ...a.patch } }
    case 'panel': return { ...s, panel: a.panel }
    case 'toast': return { ...s, toasts: [...s.toasts, a.toast].slice(-3) }
    case 'dropToast': return { ...s, toasts: s.toasts.filter((x) => x.id !== a.id) }
    case 'hud': return { ...s, hud: a.on }
    case 'menu': return { ...s, menu: a.on ?? !s.menu, panel: 'none' }
    case 'activeConfig': return { ...s, activeConfig: a.name }
    case 'apply':
      return {
        ...s,
        values: a.values,
        binds: a.binds,
        enabled: Object.fromEntries(MODULES.map((m) => [m.id, a.enabled.includes(m.id)])),
      }
  }
}

const initial = (): State => ({
  tab: loadJSON<Category>(`${KEY_CONFIG}.tab`, 'interface'),
  query: '',
  layout: loadJSON<Layout>(`${KEY_CONFIG}.layout`, 'grid'),
  open: null,
  enabled: loadJSON(KEY_ENABLED, seedEnabled()),
  values: loadJSON(KEY_VALUES, {} as Record<string, unknown>),
  binds: loadJSON(KEY_BINDS, {} as Record<string, string>),
  theme: { ...DEFAULT_THEME, ...loadJSON<Partial<Theme>>(KEY_THEME, {}) },
  panel: 'none',
  toasts: [],
  hud: true,
  menu: true,
  activeConfig: loadJSON(`${KEY_CONFIG}.active`, 'vanilla+'),
})

interface Api {
  state: State
  setTab: (t: Category) => void
  setQuery: (q: string) => void
  setLayout: (l: Layout) => void
  toggle: (id: string) => void
  setOpen: (id: string | null) => void
  valueOf: (m: Module, s: Setting) => unknown
  setValue: (m: Module, s: Setting, v: unknown) => void
  resetModule: (id: string) => void
  resetAll: () => void
  bind: (id: string, key: string | null) => void
  setTheme: (patch: Partial<Theme>) => void
  setPanel: (p: Panel) => void
  toast: (text: string, icon?: string) => void
  setHud: (on: boolean) => void
  setMenu: (on?: boolean) => void
  setActiveConfig: (name: string) => void
  applyImport: (values: Record<string, unknown>, enabled: string[], binds: Record<string, string>) => void
  enabledModules: Module[]
}

const Ctx = createContext<Api | null>(null)
let toastSeq = 0

export function AppProvider({ children }: { children: ReactNode }) {
  const [state, dispatch] = useReducer(reducer, undefined, initial)

  useEffect(() => applyTheme(state.theme), [state.theme])
  useEffect(() => saveJSON(KEY_ENABLED, state.enabled), [state.enabled])
  useEffect(() => saveJSON(KEY_VALUES, state.values), [state.values])
  useEffect(() => saveJSON(KEY_BINDS, state.binds), [state.binds])
  useEffect(() => saveJSON(KEY_THEME, state.theme), [state.theme])
  useEffect(() => saveJSON(`${KEY_CONFIG}.layout`, state.layout), [state.layout])
  useEffect(() => saveJSON(`${KEY_CONFIG}.tab`, state.tab), [state.tab])
  useEffect(() => {
    if (!state.toasts.length) return
    const id = state.toasts[0].id
    const t = window.setTimeout(() => dispatch({ t: 'dropToast', id }), 2600)
    return () => window.clearTimeout(t)
  }, [state.toasts])

  const toast = useCallback((text: string, icon?: string) => {
    dispatch({ t: 'toast', toast: { id: ++toastSeq, text, icon } })
  }, [])

  const valueOf = useCallback(
    (m: Module, s: Setting) => {
      const key = `${m.id}::${s.label}`
      return key in state.values ? state.values[key] : s.default
    },
    [state.values],
  )

  const enabledModules = useMemo(() => MODULES.filter((m) => state.enabled[m.id]), [state.enabled])

  const api: Api = {
    state,
    setTab: (tab) => dispatch({ t: 'tab', tab }),
    setQuery: (q) => dispatch({ t: 'query', q }),
    setLayout: (layout) => dispatch({ t: 'layout', layout }),
    toggle: (id) => dispatch({ t: 'toggle', id }),
    setOpen: (id) => dispatch({ t: 'open', id }),
    valueOf,
    setValue: (m, s, v) => dispatch({ t: 'set', id: m.id, label: s.label, value: v }),
    resetModule: (id) => dispatch({ t: 'resetModule', id }),
    resetAll: () => dispatch({ t: 'resetAll' }),
    bind: (id, key) => dispatch({ t: 'bind', id, key }),
    setTheme: (patch) => dispatch({ t: 'theme', patch }),
    setPanel: (panel) => dispatch({ t: 'panel', panel }),
    toast,
    setHud: (on) => dispatch({ t: 'hud', on }),
    setMenu: (on) => dispatch({ t: 'menu', on }),
    setActiveConfig: (name) => { saveJSON(`${KEY_CONFIG}.active`, name); dispatch({ t: 'activeConfig', name }) },
    applyImport: (values, enabled, binds) => dispatch({ t: 'apply', values, enabled, binds }),
    enabledModules,
  }

  return <Ctx.Provider value={api}>{children}</Ctx.Provider>
}

export function useApp(): Api {
  const c = useContext(Ctx)
  if (!c) throw new Error('useApp() must be used inside <AppProvider>')
  return c
}

export { CLIENT, MODULES, byId }
