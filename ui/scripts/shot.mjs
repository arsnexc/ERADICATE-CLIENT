/**
 * Render the interface and drop PNGs into shots/ for the CI job to publish.
 *
 *   node scripts/shot.mjs [baseUrl]
 *
 * The viewport is 1538x930 at DPR 2 because that is what the reference
 * screenshot measures: 3077x1860 source pixels, 60px top-bar tiles, 38x22
 * switches, 16px card radius. Anything rendered at another scale cannot be
 * compared against the reference pixel for pixel.
 *
 * Every interaction is wrapped so that a missing selector costs a shot, not the
 * whole job — the PNGs are the deliverable here.
 */
import { chromium } from 'playwright'
import { mkdirSync, writeFileSync } from 'node:fs'

const base = process.argv[2] ?? 'http://127.0.0.1:4173/'
mkdirSync('shots', { recursive: true })
const notes = []
const log = (line) => {
  console.log(line)
  notes.push(line)
}

// FreeType's LCD subpixel pass tints the edges of grey glyphs blue/orange, which a
// chroma census against the reference counts as a hue the real client never has.
const browser = await chromium.launch({ args: ['--disable-lcd-text', '--font-render-hinting=none', '--force-color-profile=srgb'] })
const page = await browser.newPage({ viewport: { width: 1538, height: 930 }, deviceScaleFactor: 2 })
page.on('console', (m) => m.type() === 'error' && log(`console error: ${m.text()}`))
page.on('pageerror', (e) => log(`page error: ${String(e)}`))

const attempt = async (label, fn) => {
  try {
    await fn()
    log(`ok: ${label}`)
  } catch (err) {
    log(`skipped: ${label} — ${String(err).split('\n')[0].slice(0, 160)}`)
  }
}

await page.goto(base, { waitUntil: 'load' })
await page.waitForSelector('.app, #root', { timeout: 30000 })
await page.waitForTimeout(700)

// tokens and element boxes as the browser actually resolved them: this is the
// numbers-only comparison against the reference probe (tools/ref-measure.py)
await attempt('read computed styles', async () => {
  const got = await page.evaluate(() => {
    const cs = (el, pseudo) => getComputedStyle(el, pseudo ?? null)
    const read = (n) => cs(document.documentElement).getPropertyValue(n).trim()
    const names = ['--bg', '--bg-2', '--bg-3', '--panel', '--card', '--card-top', '--card-bot',
      '--field', '--field-2', '--track', '--thumb', '--line', '--hair', '--card-line', '--ink',
      '--ink-2', '--ink-3', '--ink-4', '--r-lg', '--rail', '--topbar', '--gap', '--gap-x',
      '--card-pad', '--row-h', '--f-xl', '--f-lg', '--tile', '--ctl-h']
    const tokens = {}
    for (const n of names) tokens[n] = read(n)
    const box = (sel, props, pseudo) => {
      const el = document.querySelector(sel)
      if (!el) return null
      const r = el.getBoundingClientRect()
      const c = cs(el, pseudo)
      const out = { w: +r.width.toFixed(1), h: +r.height.toFixed(1), x: Math.round(r.x), y: Math.round(r.y) }
      for (const p of props) out[p] = c[p]
      return out
    }
    return {
      tokens,
      elements: {
        brand: box('.brand-mark', ['borderRadius', 'backgroundColor']),
        search: box('.search', ['borderRadius', 'backgroundColor', 'borderColor']),
        folder: box('.folder-chip', ['borderRadius', 'backgroundColor']),
        iconBtn: box('.icon-btn', ['borderRadius', 'backgroundColor', 'color']),
        avatar: box('.avatar', ['borderRadius']),
        tab: box(".tab[aria-selected='true']", ['borderRadius', 'backgroundColor', 'color']),
        tabGlyph: box(".tab[aria-selected='true'] svg", []),
        canvas: box('.canvas', ['paddingLeft', 'paddingTop']),
        head: box('.canvas-head h1', ['fontSize', 'color']),
        grid: box('.grid', ['columnGap', 'rowGap']),
        mod: box('.mod', ['borderRadius', 'backgroundColor', 'borderColor', 'padding']),
        modHead: box('.mod-head', ['minHeight']),
        modTitle: box('.mod-title', ['fontSize', 'color', 'fontWeight']),
        modIco: box('.mod-ico', ['width', 'color']),
        rows: box('.rows', ['marginTop']),
        row: box('.row', ['minHeight']),
        rowLabel: box('.row-label', ['fontSize', 'color']),
        sw: box('.sw', ['borderRadius', 'backgroundColor']),
        swThumb: box('.sw', ['width', 'height', 'backgroundColor', 'transform'], '::after'),
        slider: box('.slider', ['width']),
        sliderTrack: box('.slider-track', ['height', 'backgroundColor']),
        sliderKnob: box('.slider-knob', ['width', 'backgroundColor']),
        value: box('.value', ['width', 'height', 'backgroundColor', 'color', 'borderRadius', 'textAlign']),
        pill: box('.pill', ['width', 'height', 'backgroundColor', 'borderColor', 'borderRadius', 'color']),
        check: box('.check', ['width', 'height', 'backgroundColor', 'borderRadius']),
      },
    }
  })
  writeFileSync('shots/tokens.json', JSON.stringify(got, null, 2))
  for (const [k, v] of Object.entries(got.elements)) {
    if (v) log(`${k.padEnd(11)} ${JSON.stringify(v)}`)
  }
})

const tab = async (label) => {
  const t = page.locator(`.tab[title^="${label}"]`).first()
  await t.click({ timeout: 6000 })
  await page.waitForTimeout(400)
}

await attempt('combat view', async () => {
  await tab('Combat')
  await page.locator('.mod').first().locator('.mod-head').click({ timeout: 6000 })
  await page.waitForTimeout(450)
  const second = page.locator('.mod').nth(1)
  await second.locator('.sw').first().click({ timeout: 4000 })
  await page.mouse.move(2, 2)
  await page.waitForTimeout(450)
  await page.screenshot({ path: 'shots/combat.png' })
})

await attempt('interface view (Input Sounds)', async () => {
  await tab('Interface')
  const card = page.locator('.mod', { has: page.locator('.mod-title', { hasText: /^Input Sounds$/ }) }).first()
  await card.locator('.mod-head').click({ timeout: 6000 })
  await page.mouse.move(2, 2)
  await page.waitForTimeout(450)
  await page.screenshot({ path: 'shots/interface.png' })
})

await attempt('configurations panel', async () => {
  const btn = page.locator('.icon-btn').first()
  await btn.click({ timeout: 5000 })
  await page.waitForTimeout(450)
  await page.screenshot({ path: 'shots/panel.png' })
})

await attempt('hud only (menu closed)', async () => {
  await page.keyboard.press('ShiftRight')
  await page.waitForTimeout(700)
  await page.screenshot({ path: 'shots/hud.png' })
  await page.keyboard.press('ShiftRight')
  await page.waitForTimeout(400)
})

log(`files: ${['combat', 'interface', 'panel', 'hud'].join(', ')}`)
await browser.close()
