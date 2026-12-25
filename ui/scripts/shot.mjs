/**
 * Render the interface and drop PNGs into shots/ for the CI job to publish.
 *
 *   node scripts/shot.mjs [baseUrl]
 *
 * The viewport is 1538x930 at DPR 2 because that is what the reference
 * screenshot measures: 3077x1860 source pixels, 60px top-bar tiles, 38x22
 * switches, 16px card radius. Anything rendered at another scale cannot be
 * compared against the reference pixel for pixel.
 */
import { chromium } from 'playwright'
import { mkdirSync } from 'node:fs'

const base = process.argv[2] ?? 'http://127.0.0.1:4173/'
mkdirSync('shots', { recursive: true })

const browser = await chromium.launch()
const page = await browser.newPage({ viewport: { width: 1538, height: 930 }, deviceScaleFactor: 2 })
page.on('console', (m) => m.type() === 'error' && console.log('console error:', m.text()))
page.on('pageerror', (e) => console.log('page error:', String(e)))

await page.goto(base, { waitUntil: 'networkidle' })
await page.waitForSelector('.app', { timeout: 20000 })
await page.waitForTimeout(600)

const shoot = async (name) => {
  await page.screenshot({ path: `shots/${name}.png` })
  console.log('wrote', `shots/${name}.png`)
}

// the rail tab whose title starts with Combat, then mimic the reference state:
// one card expanded, one switch flipped on, one row value typed
const tab = async (label) => {
  const t = page.locator(`.tab[title^="${label}"]`).first()
  if (await t.count()) {
    await t.click()
    await page.waitForTimeout(350)
  }
}

await tab('Combat')
const first = page.locator('.mod').first()
if (await first.count()) await first.locator('.mod-head').click()
await page.waitForTimeout(400)
const second = page.locator('.mod').nth(1)
if (await second.count()) {
  const sw = second.locator('.sw').first()
  if (await sw.count()) await sw.click()
}
await page.mouse.move(4, 4)
await page.waitForTimeout(500)
await shoot('combat')

await tab('Interface')
await page.waitForTimeout(300)
const sounds = page.locator('.mod:has(.mod-title:text-is("Input Sounds"))').first()
if (await sounds.count()) await sounds.locator('.mod-head').click()
await page.waitForTimeout(400)
await page.mouse.move(4, 4)
await shoot('interface')

// the Configurations panel, the third thing the reference brief names
const cfg = page.locator('.icon-btn[title*="onfig"], .icon-btn:has(svg)').first()
if (await cfg.count()) {
  await cfg.click()
  await page.waitForTimeout(400)
  await shoot('panel')
}

// and the HUD-only state, with the menu closed
await page.keyboard.press('ShiftRight')
await page.waitForTimeout(600)
await shoot('hud')

const css = await page.evaluate(() => {
  const s = getComputedStyle(document.querySelector('.app'))
  const tok = (n) => getComputedStyle(document.documentElement).getPropertyValue(n).trim()
  return { app: s.backgroundColor, tokens: ['--bg', '--bg-2', '--card', '--hair', '--ink', '--ink-3', '--track'].map((k) => [k, tok(k)]) }
})
console.log(JSON.stringify(css))
await browser.close()
