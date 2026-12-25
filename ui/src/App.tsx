import { useEffect, useRef, useState } from 'react'
import { AppProvider, useApp } from './lib/store'
import { Rail } from './components/Rail'
import { TopBar } from './components/TopBar'
import { Canvas } from './components/Canvas'
import { Panels } from './components/Panels'
import { Hud } from './components/Hud'
import { Landing } from './components/Landing'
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
  const { state, setPanel, setHud, toast } = useApp()

  useEffect(() => {
    const onKey = (e: KeyboardEvent) => {
      if (e.code === 'ShiftRight') {
        e.preventDefault()
        onExit()
      }
      if (e.code === 'Backslash' && !/input|textarea/i.test((e.target as HTMLElement)?.tagName ?? '')) {
        e.preventDefault()
        setHud(!state.hud)
        toast(state.hud ? 'HUD hidden' : 'HUD visible', 'eye')
      }
    }
    window.addEventListener('keydown', onKey)
    return () => window.removeEventListener('keydown', onKey)
  }, [onExit, setPanel, setHud, state.hud, toast])

  const onCount = MODULES.filter((m) => state.enabled[m.id]).length

  return (
    <>
      <Backdrop />
      <div className="app">
        <div className="brand">
          <button className="brand-mark" title="Eradicate — back to site" onClick={onExit}>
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
        right click clears a bind · double-click a card toggles it · {onCount} of {MODULES.length} on · right shift = site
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
      const g = ctx.createLinearGradient(0, 0, 0, h)
      g.addColorStop(0, '#101522')
      g.addColorStop(0.55, '#141a26')
      g.addColorStop(1, '#0b0e15')
      ctx.fillStyle = g
      ctx.fillRect(0, 0, w, h)
      ctx.save()
      ctx.globalAlpha = 0.42
      for (let i = 0; i < 26; i++) {
        const x = ((i * 137 + t * 900) % (w + 240)) - 120
        const y = h * 0.62 + Math.sin(i * 1.7 + t * 2) * 12 + i * 3
        const s = 22 + (i % 5) * 12
        ctx.fillStyle = i % 3 === 0 ? '#1b2434' : i % 3 === 1 ? '#20304a' : '#171f2c'
        ctx.fillRect(x, y, s, s)
      }
      ctx.restore()
      ctx.globalAlpha = 0.5
      ctx.fillStyle = state.theme.accent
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
