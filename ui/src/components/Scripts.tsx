import { useMemo, useState } from 'react'
import { Icon } from '../data/icons'
import { useApp } from '../lib/store'

const SAMPLE = `-- eradicate/scripts/auto-greet.lua
local module = ui.create("code", "Auto Greet")
local delay  = module:slider("Delay", 1, 100, 20, 1, "t")
local text   = module:input("Text", "gg")
local ticks  = 0

module:event("tick", function()
    ticks = ticks + 1
    if ticks % delay:get() == 0 then
        chat.send(text:get())
    end
end)
`

type Line = { t: 'cmd' | 'ok' | 'warn' | 'out'; s: string }

export function Scripts() {
  const { state, toast } = useApp()
  const [code, setCode] = useState(SAMPLE)
  const [log, setLog] = useState<Line[]>([
    { t: 'cmd', s: 'lua » watching eradicate/scripts/' },
    { t: 'ok', s: 'lua » loaded auto-greet.lua' },
  ])
  const files = useMemo(() => {
    const name = /^\s*--\s*([^\s]+\.lua)/m.exec(code)
    return ['auto-greet.lua', 'totem-ping.lua', name ? name[1].split('/').pop()! : 'untitled.lua']
  }, [code])

  const run = () => {
    const events = [...code.matchAll(/module:event\("(\w+)"/g)].map((m) => m[1])
    const sliders = [...code.matchAll(/module:(\w+)\("([^"]+)"/g)]
    setLog((l) => [
      ...l,
      { t: 'cmd', s: `lua » load ${files[files.length - 1]}` },
      { t: 'ok', s: `parsed ${code.split('\n').length} lines · ${events.length} events · ${sliders.length} settings` },
      ...sliders.map((m) => ({ t: 'out' as const, s: `  ${m[1]}("${m[2]}") → ${m[3] ?? 'default'}` })),
      { t: events.length ? 'ok' : 'warn', s: events.length ? `registered: ${events.join(', ')}` : 'no event handlers — module will idle' },
    ])
    toast('Script hot-reloaded', 'terminal')
  }

  return (
    <div className="scripts">
      <div className="code">
        <div className="code-bar">
          <span className="dots3"><i /><i /><i /></span>
          <span className="path">eradicate/scripts/{files[files.length - 1]}</span>
          <span style={{ flex: 1 }} />
          <button className="btn ghost" onClick={run}><Icon name="play" /> reload</button>
          <button
            className="btn ghost"
            onClick={() => {
              navigator.clipboard?.writeText(code)
              toast('Copied', 'copy')
            }}
          >
            <Icon name="copy" /> copy
          </button>
        </div>
        <textarea
          spellCheck={false}
          value={code}
          onChange={(e) => setCode(e.target.value)}
          aria-label="script source"
        />
      </div>

      <div>
        <div className="group-label" style={{ marginTop: 0 }}>Files</div>
        <div className="list">
          {files.map((f) => (
            <div key={f} className="list-row">
              <Icon name="code" />
              <span className="grow"><b>{f}</b><small>{f === files[files.length - 1] ? 'editing' : 'loaded'}</small></span>
              <span className="chip">lua</span>
            </div>
          ))}
        </div>

        <div className="group-label">Console</div>
        <div className="term">
          {log.map((l, i) => (
            <div key={i} className={l.t === 'out' ? '' : l.t}>
              {l.t === 'ok' ? '✓ ' : l.t === 'warn' ? '! ' : ''}
              {l.s}
            </div>
          ))}
          <div className="cmd">lua » {state.theme.username}@eradicate ~ %</div>
        </div>
        <p className="note">
          Drop a file in <code>scripts/</code> and it lands in this tab with settings and a keybind. Saving hot-reloads it
          without a restart — values and enabled state carry over.
        </p>
      </div>
    </div>
  )
}
