import { useEffect, useMemo, useState, type CSSProperties } from 'react'
import { MODULES, byId } from '../lib/data'
import { useApp } from '../lib/store'
import { fmt } from '../lib/format'
import { Icon, logoMark } from '../data/icons'

/**
 * The in-game layer. Every widget is bound to a real module id from modules.json —
 * flip the module in the GUI and the HUD changes, because that is what the client does.
 */
export function Hud() {
  const { state, valueOf } = useApp()
  const on = (id: string) => !!state.enabled[id]
  const [tick, setTick] = useState(0)
  const [keys, setKeys] = useState<Record<string, boolean>>({})

  useEffect(() => {
    const t = window.setInterval(() => setTick((x) => x + 1), 500)
    const down = (e: KeyboardEvent) => {
      const k = norm(e.code)
      if (!k) return
      setKeys((s) => ({ ...s, [k]: true }))
      window.setTimeout(() => setKeys((s) => ({ ...s, [k]: false })), 420)
    }
    window.addEventListener('keydown', down)
    return () => {
      window.clearInterval(t)
      window.removeEventListener('keydown', down)
    }
  }, [])

  const fps = 240 + Math.round(Math.sin(tick / 3) * 14)
  const ping = 18 + Math.round(Math.abs(Math.cos(tick / 5)) * 9)
  const tps = 20 - Math.round(Math.abs(Math.sin(tick / 7)) * 10) / 10
  const list = useMemo(() => MODULES.filter((m) => state.enabled[m.id]).sort((a, b) => b.name.length - a.name.length), [state.enabled])

  const wm = byId.get('watermark')
  const nameSetting = wm?.settings.find((x) => x.label === 'Player Name')
  const showName = nameSetting && wm ? Boolean(valueOf(wm, nameSetting)) : true

  if (!state.hud) return null

  return (
    <div className="hud" style={{ opacity: state.theme.hudOpacity }}>
      {on('watermark') && (
        <div className="hud-widget hud-mark">
          <span className="mk">{logoMark(13)}</span>
          <b>Eradicate</b>
          <em>1.21.11</em>
          {showName && <em style={{ color: 'var(--accent)' }}>{state.theme.username}</em>}
        </div>
      )}

      {on('module-list') && list.length > 0 && (
        <div className="hud-widget hud-list">
          {list.slice(0, 12).map((m, idx) => {
            const tagged = m.settings
              .filter((s) => s.kind === 'select' || s.kind === 'slider')
              .slice(0, 1)
              .map((s) => fmt(state.values[`${m.id}::${s.label}`] ?? s.default, s))
            return (
              <span className="li" key={m.id} style={{ animationDelay: `${idx * 45}ms` }}>
                {m.name}
                {tagged.length > 0 && <em>{tagged[0]}</em>}
              </span>
            )
          })}
        </div>
      )}

      <div className="hud-widget hud-stats">
        {on('fps') && <span className="hud-pill good">FPS <b>{fps}</b></span>}
        {on('ping') && <span className={`hud-pill ${ping < 30 ? 'good' : 'warn'}`}>PING <b>{ping}</b></span>}
        {on('tps') && <span className="hud-pill">TPS <b>{tps.toFixed(1)}</b></span>}
        {on('cps') && <span className="hud-pill">CPS <b>{3 + (tick % 4)}</b></span>}
        {on('coordinates') && (
          <span className="hud-pill">XYZ <b>{`${(128 + (tick % 7)).toFixed(0)} / ${71} / ${(-404 + (tick % 11)).toFixed(0)}`}</b></span>
        )}
      </div>

      {(on('keyboard') || on('input-sounds')) && (
        <div className="hud-widget hud-keys">
          <div className="krow"><span className={`k${keys.KeyW ? ' hit' : ''}`}>W</span></div>
          <div className="krow">
            <span className={`k${keys.KeyA ? ' hit' : ''}`}>A</span>
            <span className={`k${keys.KeyS ? ' hit' : ''}`}>S</span>
            <span className={`k${keys.KeyD ? ' hit' : ''}`}>D</span>
          </div>
          <div className="krow"><span className={`k wide${keys.Space ? ' hit' : ''}`}>SPACE</span></div>
        </div>
      )}

      {(on('aim-assist') || on('trigger-bot')) && (
        <div className="hud-widget hud-cross" aria-hidden>
          <Icon name="target" size={22} />
        </div>
      )}

      {on('auto-totem') && tick % 9 < 2 && (
        <div className="hud-widget hud-totem" aria-hidden>
          <span className="totem-pop" key={Math.floor(tick / 9)}>
            <Icon name="shield" size={36} />
            {[0, 45, 90, 135, 180, 225, 270, 315].map((a) => (
              <span key={a} className="totem-particle" style={{ '--a': `${a}deg` } as CSSProperties} />
            ))}
          </span>
        </div>
      )}

      {on('clock') && (
        <div className="hud-widget hud-clock">
          <div className="big">{new Date().toLocaleTimeString('en-GB', { hour: '2-digit', minute: '2-digit', second: '2-digit' })}</div>
          <div className="lbl">session</div>
        </div>
      )}
    </div>
  )
}

function norm(code: string) {
  return /^Key[WASD]$|^Space$/.test(code) ? code : null
}
