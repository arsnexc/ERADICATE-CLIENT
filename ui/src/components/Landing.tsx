import { useEffect, useState } from 'react'
import { CLIENT, MODULES } from '../lib/data'
import { Icon, logoMark } from '../data/icons'

/*
  Site page, modelled section-for-section on the aesthetic.pub landing:
  hero with the menu shot, What's inside, Write your own (Lua), pricing,
  gameplay poster, FAQ accordion, final call to action, footer.
  Brand, prices and store links are Eradicate's to set — the plan values
  below are placeholders carried over from the reference layout.
*/
const REPO = 'https://github.com/arsnexc/ERADICATE-CLIENT'

const FEATURES = [
  { icon: 'bolt', title: 'Performance', body: 'The client runs light. Your frames and input latency stay where vanilla left them.' },
  { icon: 'shield', title: 'Safety', body: 'Built to stay silent under any anticheat, with updates rolling out as they change.' },
  { icon: 'grid', title: 'Modules', body: `${MODULES.length} modules for every playstyle, and each one is set up in a couple of clicks.` },
  { icon: 'folder', title: 'Cloud configs', body: 'Your settings follow you. Save a config once, load it on any machine, and share it with anyone.' },
  { icon: 'sparkles', title: 'Customization', body: "Original visual modules and effects you won't find in any other clients." },
  { icon: 'heart', title: 'Support', body: 'Any client question or install issue: open a ticket and a human gets back to you as soon as possible.' },
]

const PLANS = [
  { name: '1 Month', price: '$6.30', was: '$7', note: 'billed monthly', badge: '', feats: ['Basic Functions', 'Personal Assistant', 'Early Access'] },
  { name: '3 Months', price: '$14.40', was: '$16', note: 'save $4.50', badge: '', feats: ['Basic Functions', 'Personal Assistant', 'Early Access'] },
  { name: 'Lifetime', price: '$18', was: '$20', note: 'one payment, forever', badge: 'Most popular', feats: ['Basic Functions', 'Personal Assistant', 'Early Access'] },
  { name: 'Beta access', price: '$8.10', was: '$9', note: 'add-on to any plan', badge: 'Add-on', feats: ['Basic Functions', 'Personal Assistant', 'Early Access'] },
]

const FAQ = [
  { q: 'What are the PC requirements?', a: 'Anything that runs Minecraft 1.21.11. The interface is one lightweight pass over the game — your frames stay where vanilla left them.' },
  { q: 'How do I install it?', a: 'Install Fabric Loader for Minecraft 1.21.11, drop the jar into your mods folder, launch the game and press Right Shift.' },
  { q: 'Which Minecraft version does the client support?', a: 'Minecraft 1.21.11 on Fabric, Java 21. Client-side only — there is no server component.' },
  { q: 'Can I use it on more than one PC?', a: 'Yes. Export your config as a single file and import it anywhere — enabled modules, settings and keybinds travel together.' },
  { q: 'Are updates included?', a: 'Yes. Every plan is the same client, and updates roll out as the game and servers change.' },
  { q: "What if the client won't start?", a: 'Double-check Fabric and the game version first. Still stuck? Open a ticket and a human will walk you through it.' },
]

const LUA = `local module = ui.create("code", "Auto Greet")
local delay  = module:slider("Delay", 1, 100, 20, 1, "t")
local text   = module:input("Text", "hello")
local ticks  = 0

module:event("tick", function()
    ticks = ticks + 1
    if ticks % delay:get() == 0 then
        print(text:get())
    end
end)`

export function Landing({ onEnter }: { onEnter: () => void }) {
  const [open, setOpen] = useState(0)
  /* sections rise in as they scroll into view; the Motion theme toggle
     (data-motion="0") collapses the transition to instant via tokens.css */
  useEffect(() => {
    const io = new IntersectionObserver(
      (entries) => {
        for (const e of entries) {
          if (e.isIntersecting) {
            e.target.classList.add('in')
            io.unobserve(e.target)
          }
        }
      },
      { threshold: 0.12 },
    )
    document.querySelectorAll('[data-reveal]').forEach((el) => io.observe(el))
    return () => io.disconnect()
  }, [])
  return (
    <div className="site">
      <header className="site-nav">
        <span className="brand-mark" style={{ width: 34, height: 34, borderRadius: 12 }}>{logoMark(20)}</span>
        <b className="site-name">Eradicate</b>
        <nav className="links" aria-label="Site">
          <a href="#features">Features</a>
          <a href="#scripts">Scripts</a>
          <a href="#pricing">Pricing</a>
          <a href="#faq">FAQ</a>
        </nav>
        <span className="top-spacer" />
        <button className="btn ghost" onClick={onEnter}><Icon name="play" /> open client</button>
        <a className="btn primary" href="#pricing">Buy now</a>
      </header>

      <section className="hero">
        <h1>Winning is eradicate</h1>
        <p>We provide you with the best and most comfortable Minecraft client that will give you the best gaming experience.</p>
        <div className="cta">
          <a className="btn primary lg" href="#pricing">Buy now</a>
          <a className="btn lg" href="#features">Learn more</a>
        </div>
        <MenuShot onEnter={onEnter} />
      </section>

      <section className="sect" id="features">
        <h2>What&rsquo;s inside</h2>
        <p className="sect-sub">Smooth performance, effortless setup, and the freedom to play your way.</p>
        <div className="features">
          {FEATURES.map((f, i) => (
            <article className="feat" data-reveal style={{ transitionDelay: `${i * 70}ms` }} key={f.title}>
              <span className="fi"><Icon name={f.icon} /></span>
              <h3>{f.title}</h3>
              <p>{f.body}</p>
            </article>
          ))}
        </div>
        <div className="ticket" data-reveal>
          <span className="ticket-tag">Support</span>
          <div className="ticket-msgs">
            <p><span>How do I install it?</span></p>
            <p><span>Fabric 1.21.11, drop it in mods/, press Right Shift. You&rsquo;re in.</span></p>
          </div>
        </div>
      </section>

      <section className="sect" id="scripts">
        <div className="scripts-grid">
          <div data-reveal>
            <h2>Write your own</h2>
            <p className="sect-sub">
              Drop a Lua file into the scripts folder. It lands in the Scripts tab beside the built-in
              modules, settings and keybinds included.
            </p>
            <div className="mini-notes">
              <div>
                <h4><Icon name="refresh" size={14} /> Reloads while you play</h4>
                <p>Hit save and the client picks up the new file without a restart. Your setting values and the enabled state carry over.</p>
              </div>
              <div>
                <h4><Icon name="sparkles" size={14} /> LLM ready</h4>
                <p>The whole module catalogue is documented in one place. Hand that link to a model and it writes the module.</p>
              </div>
            </div>
            <div className="cta left">
              <a className="btn" href="https://chatgpt.com/?q=Write%20an%20Eradicate%20client%20Lua%20script%20that%20automatically%20takes%20a%20totem%20from%20my%20inventory%20when%20my%20health%20is%20low" target="_blank" rel="noreferrer">Ask ChatGPT</a>
              <a className="btn" href="https://claude.ai/new?q=Write%20an%20Eradicate%20client%20Lua%20script%20that%20automatically%20takes%20a%20totem%20from%20my%20inventory%20when%20my%20health%20is%20low" target="_blank" rel="noreferrer">Ask Claude</a>
              <a className="btn ghost" href={`${REPO}/tree/main/docs`} target="_blank" rel="noreferrer"><Icon name="book" /> docs</a>
            </div>
          </div>
          <div data-reveal>
            <div className="code">
              <div className="code-bar">
                <span className="dots3"><i /><i /><i /></span>
                <span className="path">eradicate/scripts/my-module.lua</span>
              </div>
              <pre aria-label="Example Lua script">{LUA}</pre>
            </div>
            <div className="term">
              <span className="cmd">lua »</span> <span className="ok">Loaded my-module.lua</span>
            </div>
          </div>
        </div>
      </section>

      <section className="sect" id="pricing">
        <h2>Pick how long you need it</h2>
        <p className="sect-sub">Every plan is the same client. Beta access is an add-on to your subscription that unlocks the unfinished builds.</p>
        <div className="plans">
          {PLANS.map((pl, i) => (
            <article className={`plan${pl.badge === 'Most popular' ? ' popular' : ''}`} data-reveal style={{ transitionDelay: `${i * 70}ms` }} key={pl.name}>
              {pl.badge && <span className="plan-badge">{pl.badge}</span>}
              <h3>{pl.name}</h3>
              <p className="plan-price">{pl.price} <s>{pl.was}</s></p>
              <p className="plan-note">{pl.note}</p>
              <ul>
                {pl.feats.map((f) => (
                  <li key={f}><Icon name="check" size={14} strokeWidth={2.4} /> {f}</li>
                ))}
              </ul>
              <a className={`btn wide${pl.badge === 'Most popular' ? ' primary' : ''}`} href={REPO} target="_blank" rel="noreferrer">Buy now</a>
            </article>
          ))}
        </div>
      </section>

      <section className="sect">
        <h2>See it in action</h2>
        <p className="sect-sub">Below you can watch a little gameplay with our client.</p>
        <button className="poster" data-reveal onClick={onEnter} title="Open the live menu">
          <span className="poster-play"><Icon name="play" size={30} /></span>
          <span className="poster-cap">live menu — click to open</span>
        </button>
      </section>

      <section className="sect" id="faq">
        <h2>Questions, answered</h2>
        <p className="sect-sub">Short answers to what people ask us most. For anything else, support is one message away.</p>
        <div className="faq" data-reveal>
          {FAQ.map((f, i) => (
            <div className={`faq-item${open === i ? ' open' : ''}`} key={f.q}>
              <button onClick={() => setOpen(open === i ? -1 : i)} aria-expanded={open === i}>
                {f.q}
                <Icon name="chevron" size={16} className="faq-chev" />
              </button>
              <div className="faq-body"><p>{f.a}</p></div>
            </div>
          ))}
        </div>
      </section>

      <section className="final-cta" data-reveal>
        <h2>Ready when you are</h2>
        <p>Subscribe, download the client, and play.</p>
        <div className="cta center">
          <a className="btn primary lg" href="#pricing">Buy now</a>
          <button className="btn lg" onClick={onEnter}><Icon name="play" /> open client</button>
        </div>
      </section>

      <footer className="site-foot">
        <span className="brand-mark" style={{ width: 30, height: 30, borderRadius: 10 }}>{logoMark(18)}</span>
        <div>
          <b>Eradicate</b>
          <small>Winning is eradicate — Minecraft {CLIENT.version}</small>
        </div>
        <span className="top-spacer" />
        <nav aria-label="Footer">
          <a href="#features">Features</a>
          <a href="#pricing">Pricing</a>
          <a href="#faq">FAQ</a>
          <a href={REPO} target="_blank" rel="noreferrer">GitHub</a>
        </nav>
        <small className="foot-note">© {new Date().getFullYear()} Eradicate. Not affiliated with Mojang or Microsoft.</small>
      </footer>
    </div>
  )
}

/* ---------------------------------------------------------- hero menu shot
   A static, shrunken recreation of the live GUI (the reference menu.webp
   slot) built from the same tokens — no external image assets. */
function MenuShot({ onEnter }: { onEnter: () => void }) {
  return (
    <button className="shot" onClick={onEnter} title="Open the live menu" aria-label="Open the live Eradicate menu">
      <span className="mock" aria-hidden="true">
        <span className="mock-top">
          <span className="mock-logo">{logoMark(18)}</span>
          <span className="mock-search"><Icon name="search" size={12} /><span className="mock-search-text">Search for module...</span><span className="mock-ctrl">CTRL + F</span></span>
          <span className="mock-folder"><Icon name="folder" size={12} /> vanilla+<span className="mock-div" /><Icon name="save" size={12} /></span>
          <span className="mock-tile"><Icon name="keyboard" size={13} /></span>
          <span className="mock-tile"><Icon name="palette" size={13} /></span>
          <span className="mock-spacer" />
          <span className="mock-profile"><span className="mock-who"><b>salam4ik</b><small>22.08.27</small></span><span className="mock-ava">S</span></span>
        </span>
        <span className="mock-body">
          <span className="mock-rail">
            <span className="mock-rail-label">CORE</span>
            <span className="mock-tab on"><Icon name="sword" size={15} /></span>
            <span className="mock-tab"><Icon name="run" size={15} /></span>
            <span className="mock-tab"><Icon name="eye" size={15} /></span>
            <span className="mock-tab"><Icon name="user" size={15} /></span>
            <span className="mock-tab"><Icon name="gift" size={15} /></span>
            <span className="mock-tab"><Icon name="code" size={15} /></span>
          </span>
          <span className="mock-main">
            <span className="mock-cat">Combat</span>
            <span className="mock-cols">
              <span className="mock-col">
                <span className="mock-card">
                  <span className="mock-head"><Icon name="anchor" size={14} className="mock-ico" /><span className="mock-title">Anchor Aura</span><span className="mock-sw" /></span>
                  <span className="mock-row"><span>Range</span><span className="mock-slider"><i className="mock-fill" style={{ width: '72%' }} /><i className="mock-knob" style={{ left: '72%' }} /></span><span className="mock-badge">10.0m</span></span>
                  <span className="mock-row"><span>Damage</span><span className="mock-dots">···</span><span className="mock-slider"><i className="mock-fill dim" style={{ width: '22%' }} /><i className="mock-knob" style={{ left: '22%' }} /></span><span className="mock-badge">9.0</span></span>
                  <span className="mock-row"><span>Auto Place</span><span className="mock-dots">···</span><span className="mock-check"><Icon name="check" size={10} strokeWidth={2.6} /></span></span>
                  <span className="mock-row"><span>Render</span><span className="mock-dots">···</span><span className="mock-check"><Icon name="check" size={10} strokeWidth={2.6} /></span></span>
                </span>
                <span className="mock-card on">
                  <span className="mock-head"><Icon name="target" size={14} className="mock-ico" /><span className="mock-title">Auto Attack</span><span className="mock-sw on" /></span>
                  <span className="mock-row"><span>Field of View</span><span className="mock-dots">···</span><span className="mock-slider"><i className="mock-fill on" style={{ width: '100%' }} /><i className="mock-knob ring" style={{ left: '100%' }} /></span><span className="mock-badge">180°</span></span>
                  <span className="mock-row"><span>Targets</span><span className="mock-dots">···</span><span className="mock-pill">Players, Invisible <Icon name="chevron" size={11} /></span></span>
                  <span className="mock-row"><span>Aiming</span><span className="mock-dots">···</span><span className="mock-pill">Instant <Icon name="chevron" size={11} /></span></span>
                </span>
              </span>
              <span className="mock-col">
                <span className="mock-card">
                  <span className="mock-head"><Icon name="gem" size={14} className="mock-ico" /><span className="mock-title">Anti Crystal</span><span className="mock-sw" /></span>
                </span>
                <span className="mock-card on">
                  <span className="mock-head"><Icon name="burst" size={14} className="mock-ico" /><span className="mock-title">Anti Knockback</span><span className="mock-sw on" /></span>
                  <span className="mock-row"><span>Mode</span><span className="mock-pill">Jump Reset <Icon name="chevron" size={11} /></span></span>
                  <span className="mock-row"><span>Only If Moving</span><span className="mock-check on"><Icon name="check" size={10} strokeWidth={2.6} /></span></span>
                </span>
                <span className="mock-card fade">
                  <span className="mock-head"><Icon name="anchor" size={14} className="mock-ico" /><span className="mock-title">Auto Anchor</span><span className="mock-sw" /></span>
                  <span className="mock-row"><span>Charge</span><span className="mock-dots">···</span><span className="mock-check"><Icon name="check" size={10} strokeWidth={2.6} /></span></span>
                </span>
              </span>
            </span>
          </span>
        </span>
      </span>
    </button>
  )
}
