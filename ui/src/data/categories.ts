import type { Category } from '../lib/types'

export interface Tab {
  id: Category
  label: string
  icon: string
  blurb: string
  group: 'core' | 'system'
}

/** Rail order. The old client exposed 10 Java enums; this collapses them into the
 *  six browsable spaces a player actually thinks in, plus the script console. */
export const TABS: Tab[] = [
  { id: 'combat', label: 'Combat', icon: 'sword', blurb: 'Crystal, anchor, totem and melee automation. Timing controls are in ticks.', group: 'core' },
  { id: 'movement', label: 'Movement', icon: 'foot', blurb: 'Flight, velocity, boats, elytra and ground speed.', group: 'core' },
  { id: 'visuals', label: 'Visuals', icon: 'eye', blurb: 'Weather, cosmetics, glow, plates and screen effects.', group: 'core' },
  { id: 'world', label: 'World', icon: 'compass', blurb: 'Base finding: seed replay, geode timing, lights, spawners and ESP.', group: 'system' },
  { id: 'server', label: 'Server', icon: 'gift', blurb: 'DonutSMP automation — these send commands, so shared configs never overwrite them.', group: 'system' },
  { id: 'interface', label: 'Interface', icon: 'sliders', blurb: 'The menu itself, HUD widgets, clocks, configs and macros.', group: 'system' },
  { id: 'scripts', label: 'Scripts', icon: 'code', blurb: 'Drop a Lua file in scripts/ and it lands here. Reloads while you play.', group: 'system' },
]

export const tabOf = (id: Category): Tab => TABS.find((t) => t.id === id) ?? TABS[5]
