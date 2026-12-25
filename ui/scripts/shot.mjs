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

const browser = await chromium.launch()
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

// tokens as the browser actually resolved them — this is the numbers-only proof
await attempt('read computed tokens', async () => {
  const got = await page.evaluate(() => {
    const read = (n) => getComputedStyle(document.documentElement).getPropertyValue(n).trim()
    const names = ['--bg', '--bg-2', '--bg-3', '--panel', '--card', '--card-top', '--card-bot',
      '--field', '--field-2', '--track', '--thumb', '--line', '--hair', '--ink', '--ink-2',
      '--ink-3', '--ink-4', '--r-lg', '--rail', '--topbar', '--gap', '--gap-x', '--card-pad',
      '--row-h', '--f-xl', '--f-lg', '--tile', '--ctl-h']
    const out = {}
    for (const n of names) out[n] = read(n)
    const mod = document.querySelector('.mod')
    const sw = document.querySelector('.sw')
    const title = document.querySelector('.mod-title')
    return {
      tokens: out,
      measured: {
        mod: mod ? { w: mod.getBoundingClientRect().width, radius: getComputedStyle(mod).borderRadius, bg: getComputedStyle(mod).backgroundImage.slice(0, 90) } : null,
        sw: sw ? { w: sw.getBoundingClientRect().width, h: sw.getBoundingClientRect().height, bg: getComputedStyle(sw).backgroundColor } : null,
        title: title ? { size: getComputedStyle(title).fontSize, color: getComputedStyle(title).color } : null,
      },
    }
  })
  writeFileSync('shots/tokens.json', JSON.stringify(got, null, 2))
  log(`tokens: ${JSON.stringify(got.measured)}`)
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
