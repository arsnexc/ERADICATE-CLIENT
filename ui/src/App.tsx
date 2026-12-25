import { useEffect, useRef, useState } from 'react'
import { AppProvider, useApp } from './lib/store'
import { Rail } from './components/Rail'
import { TopBar } from './components/TopBar'
import { Canvas } from './components/Canvas'
import { Panels } from './components/Panels'
import { Hud } from './components/Hud'
import { Landing } from './components/Landing'
import { blip } from './lib/audio'
import { Icon, logoMark } from './data/icons'
import { MODULES } from './lib/data'

export default function App() {
  const [view, setView] = useState<'site' | 'gui'>('gui')
  return (
    <AppProvider>
      {view === 'gui' ? <Gui onExit={() => setView('site')} /> : <Landing onEnter={() => setView('gui')} />}
    </AppProvider>
  )
}

function Gui({ onExit }: { onExit: () => void }) {
  const { state, setPanel, setHud, setMenu, toast } = useApp()

  // Right Shift opens and closes the menu, exactly as it does in-game;
  // backslash hides the HUD layer.
  useEffect(() => {
    const onKey = (e: KeyboardEvent) => {
      const typing = /input|textarea/i.test((e.target as HTMLElement)?.tagName ?? '')
      if (e.code === 'ShiftRight') {
        e.preventDefault()
        setMenu()
        blip('open', state.theme)
      }
      if (e.code === 'Backslash' && !typing) {
        e.preventDefault()
        setHud(!state.hud)
        toast(state.hud ? 'HUD hidden' : 'HUD visible', 'eye')
      }
    }
    window.addEventListener('keydown', onKey)
    return () => window.removeEventListener('keydown', onKey)
  }, [setPanel, setHud, setMenu, state.hud, state.theme, toast])

  const onCount = MODULES.filter((m) => state.enabled[m.id]).length

  if (!state.menu) {
    return (
      <>
        <Backdrop />
        <Hud />
        <button className="reopen" onClick={() => setMenu(true)}>
          <span className="mk">{logoMark(15)}</span> right shift to open the menu
        </button>
        <div className="hud-hint">
          \ hides the hud · {onCount} of {MODULES.length} on ·{' '}
          <button className="linkish" onClick={onExit}>site</button>
        </div>
        <div className="toast-wrap">
          {state.toasts.map((t) => (
            <div className="toast" key={t.id}><Icon name={t.icon ?? 'sparkles'} /> {t.text}</div>
          ))}
        </div>
      </>
    )
  }

  return (
    <>
      <Backdrop />
      <div className="app">
        <div className="brand">
          <button className="brand-mark" title="Eradicate — close the menu (Right Shift)" onClick={() => setMenu(false)}>
            {logoMark(24)}
          </button>
        </div>
        <TopBar />
        <Rail />
        <Canvas />
        <Panels />
      </div>
      <div className="toast-wrap">
        {state.toasts.map((t) => (
          <div className="toast" key={t.id}>
            <Icon name={t.icon ?? 'sparkles'} /> {t.text}
          </div>
        ))}
      </div>
    </>
  )
}

/** a stand-in for the game frame behind the overlay */
function Backdrop() {
  const { state } = useApp()
  const scene = useScene()
  return (
    <>
      <canvas id="mc" ref={scene} />
      <div className="vignette" style={{ opacity: state.theme.blur ? 0.7 : 0.35 }} />
    </>
  )
}

function useScene() {
  const ref = useRef<HTMLCanvasElement>(null)
  const { state } = useApp()
  useEffect(() => {
    const c = ref.current
    if (!c) return
    const ctx = c.getContext('2d')
    if (!ctx) return
    let raf = 0
    let t = 0
    const draw = () => {
      const { clientWidth: w, clientHeight: h } = c
      if (c.width !== w || c.height !== h) {
        c.width = w
        c.height = h
      }
      t += state.theme.motion ? 0.0012 : 0
      // neutral stand-in for the game frame — no hue anywhere, kept near-still
      // so the HUD layer reads over a calm dark scene, not an animation loop
      const g = ctx.createLinearGradient(0, 0, 0, h)
      g.addColorStop(0, '#101010')
      g.addColorStop(0.55, '#0c0c0c')
      g.addColorStop(1, '#070707')
      ctx.fillStyle = g
      ctx.fillRect(0, 0, w, h)
      ctx.save()
      ctx.globalAlpha = 0.16
      for (let i = 0; i < 18; i++) {
        const x = ((i * 137 + t * 900) % (w + 240)) - 120
        const y = h * 0.62 + Math.sin(i * 1.7 + t * 2) * 12 + i * 3
        const s = 18 + (i % 5) * 9
        ctx.fillStyle = i % 3 === 0 ? '#161616' : i % 3 === 1 ? '#1a1a1a' : '#131313'
        ctx.fillRect(x, y, s, s)
      }
      ctx.restore()
      // soft ambient glows drifting near the horizon (monochrome, barely there)
      for (let i = 0; i < 3; i++) {
        const gx = (((i * 0.37 + t * 0.11) % 1.3) - 0.15) * w
        const gy = h * (0.52 + i * 0.14) + Math.sin(t * 1.4 + i * 2.1) * 14
        const gr = ctx.createRadialGradient(gx, gy, 0, gx, gy, 190 + i * 60)
        gr.addColorStop(0, 'rgba(255,255,255,0.05)')
        gr.addColorStop(1, 'rgba(255,255,255,0)')
        ctx.fillStyle = gr
        ctx.fillRect(gx - 300, gy - 300, 600, 600)
      }
      // dust motes: slow upward drift, each twinkling on its own phase
      for (let i = 0; i < 46; i++) {
        const speed = 26 + (i % 5) * 13
        const x = (i * 191 + Math.sin(t * 0.7 + i) * 9) % w
        const y = (((i * 97) - t * speed * 10) % h + h) % h
        ctx.globalAlpha = 0.04 + 0.1 * (0.5 + 0.5 * Math.sin(t * 2.2 + i * 1.7))
        ctx.fillStyle = '#ffffff'
        const s = i % 7 === 0 ? 2.4 : 1.5
        ctx.fillRect(x, y, s, s)
      }
      ctx.globalAlpha = 1
      raf = requestAnimationFrame(draw)
    }
    draw()
    return () => cancelAnimationFrame(raf)
  }, [state.theme.accent, state.theme.motion])
  return ref
}
