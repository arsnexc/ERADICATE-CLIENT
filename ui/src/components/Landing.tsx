import { CLIENT, MODULES, SETTING_TOTAL } from '../lib/data'
import { Icon, logoMark } from '../data/icons'
import { TABS } from '../data/categories'

const FEATURES = [
  { icon: 'bolt', title: 'Weightless', body: 'The overlay costs frames. Nothing runs while you are not looking at it, and the render path stays single-pass.' },
  { icon: 'shield', title: 'Quiet', body: 'Behaviour is tuned per server, and the modules that type for you stay off shared configs by default.' },
  { icon: 'grid', title: '106 modules', body: 'Combat, movement, visuals, world, server tools and the interface itself — each one set up in a couple of clicks.' },
  { icon: 'folder', title: 'Configs follow you', body: 'Save a profile, load it on another machine, hand it to a friend. Command modules never travel with it.' },
  { icon: 'sparkles', title: 'Original effects', body: 'Weather, shockwave, plates, glint and the whole cosmetic suite ship inside the client, not as resource packs.' },
  { icon: 'code', title: 'Write your own', body: 'Drop a Lua file in scripts/. It lands in the Scripts tab with settings and a keybind, and hot-reloads while you play.' },
]

export function Landing({ onEnter }: { onEnter: () => void }) {
  return (
    <div className="site">
      <header className="top" style={{ position: 'sticky', top: 0, backdropFilter: 'blur(18px)', background: 'var(--glass)' }}>
        <span className="brand-mark" style={{ width: 34, height: 34, borderRadius: 12 }}>{logoMark(20)}</span>
        <b style={{ fontSize: 15, letterSpacing: '-0.02em' }}>Eradicate</b>
        <span className="chip top-meta">v{CLIENT.version}</span>
        <span className="top-spacer" />
        <button className="btn ghost" onClick={onEnter}><Icon name="play" /> open client</button>
        <a className="btn primary" href="https://github.com/arsnexc/ERADICATE-CLIENT" target="_blank" rel="noreferrer">
          <Icon name="download" /> get it
        </a>
      </header>

      <section className="hero">
        <div>
          <span className="eyebrow"><Icon name="sparkles" size={13} /> winning is eradicate</span>
          <h1>
            A client that gets out<br />of <span>your way</span>
          </h1>
          <p>
            Rebuilt interface for Minecraft {`1.21.11`} — one search field, six category spaces, {MODULES.length} modules and{' '}
            {SETTING_TOTAL} settings, all reachable without leaving the game.
          </p>
          <div className="cta">
            <button className="btn primary" onClick={onEnter}><Icon name="cursor" /> enter the menu</button>
            <a className="btn" href="#features"><Icon name="arrow" /> what is inside</a>
          </div>
        </div>
      </section>

      <section className="features" id="features">
        {FEATURES.map((f) => (
          <article className="feat" key={f.title}>
            <span className="fi"><Icon name={f.icon} /></span>
            <h3>{f.title}</h3>
            <p>{f.body}</p>
          </article>
        ))}
      </section>

      <section className="band">
        <h2>Pick a space</h2>
        <p>The rail is the whole navigation. Nothing lives two menus deep.</p>
        <div className="kv">
          {TABS.filter((t) => t.id !== 'scripts').map((t) => (
            <div key={t.id}>
              <span className="fi" style={{ display: 'grid', placeItems: 'center', width: 30, height: 30, borderRadius: 10, background: 'var(--accent-soft)', color: 'var(--accent)', border: '1px solid var(--accent-line)' }}>
                <Icon name={t.icon} size={15} />
              </span>
              <b style={{ marginTop: 10 }}>{MODULES.filter((m) => m.category === t.id).length}</b>
              <small>{t.label}</small>
            </div>
          ))}
        </div>
      </section>

      <section className="band">
        <h2>Ready when you are</h2>
        <p>Install the mod, launch Fabric, press Right Shift. That is the whole setup.</p>
        <div style={{ display: 'flex', gap: 10, flexWrap: 'wrap' }}>
          <button className="btn primary" onClick={onEnter}><Icon name="play" /> open the client</button>
          <a className="btn" href="https://github.com/arsnexc/ERADICATE-CLIENT" target="_blank" rel="noreferrer"><Icon name="book" /> changelog</a>
        </div>
      </section>
    </div>
  )
}
