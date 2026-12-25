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
      <Hud />
      <div className="toast-wrap">
        {state.toasts.map((t) => (
          <div className="toast" key={t.id}>
            <Icon name={t.icon ?? 'sparkles'} /> {t.text}
          </div>
        ))}
      </div>
      <div className="hud-hint">
        right shift closes · \ hides the hud · ctrl+f search · double-click a card toggles it · {onCount} of{' '}
        {MODULES.length} on · <button className="linkish" onClick={onExit}>site</button>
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
      t += state.theme.motion ? 0.0035 : 0
      // neutral stand-in for the game frame — no hue anywhere
      const g = ctx.createLinearGradient(0, 0, 0, h)
      g.addColorStop(0, '#111113')
      g.addColorStop(0.55, '#0d0d0e')
      g.addColorStop(1, '#08080a')
      ctx.fillStyle = g
      ctx.fillRect(0, 0, w, h)
      ctx.save()
      ctx.globalAlpha = 0.42
      for (let i = 0; i < 26; i++) {
        const x = ((i * 137 + t * 900) % (w + 240)) - 120
        const y = h * 0.62 + Math.sin(i * 1.7 + t * 2) * 12 + i * 3
        const s = 22 + (i % 5) * 12
        ctx.fillStyle = i % 3 === 0 ? '#1a1a1c' : i % 3 === 1 ? '#202023' : '#151517'
        ctx.fillRect(x, y, s, s)
      }
      ctx.restore()
      ctx.globalAlpha = 0.16
      ctx.fillStyle = '#ffffff'
      for (let i = 0; i < 40; i++) {
        const x = (i * 191) % w
        const y = (i * 97 + t * 400 * (1 + (i % 4))) % h
        ctx.fillRect(x, y, 2, 2)
      }
      ctx.globalAlpha = 1
      raf = requestAnimationFrame(draw)
    }
    draw()
    return () => cancelAnimationFrame(raf)
  }, [state.theme.accent, state.theme.motion])
  return ref
}
