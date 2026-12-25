# 07 — DonutSMP automation

16 modules sit in `Category.DONUT` (+1 in `DONUT_MACROS`). DonutSMP is a vanilla+ economy server, and
this group automates **its economy and its commands** — chat-scraping, GUI clicking and HTTP.

Everything below is evidence from `decompiled/dev/sober/modules/*`.

## 1. Shared plumbing

Two helpers do the server-specific parsing, and they explain a lot:

**`dev/sober/util/DonutUtils`** (207 ln) — `parsePrice, formatPrice, tooltip, extractPrice,
isSortActive, isShulkerBox, click, command, brand, onDonut`.

```
brand            → "donut"            (server brand check = are we on DonutSMP?)
isShulkerBox     → item id "shulker_box"
extractPrice     → regex (?i).*price\s*:.*   then   (\d+(?:\.\d+)?)\s*([KMBT])?
formatPrice      → "%.2f", "%.2fM", "%.2fB"
isSortActive     → reads the "Most Money Per Item" sort state out of the server GUI
```

`onDonut()` is a gate: the economy modules check the server brand before acting.

**`dev/sober/modules/ServerText`** (391 ln) — the chat/scoreboard scraper:
`normalize, key, parseMoney, moneyAll, moneyToken, displayStep, scale, exactMoney, shortMoney, trim,
roman, withoutRoman, lore, listingPrice, orderPrice`.

Two findings worth calling out:

- It carries a **small-caps transliteration table**
  `ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘʀѕꜱᴛᴜᴠᴡʏᴢ` ↔ `abcdefghijklmnoprsstuvwyz` plus `roman/withoutRoman`, because
  DonutSMP writes scores in decorative Unicode. Numbers must be recovered from that first.
- Money parsing is tolerant of the server's formats:
  `^\$?\s*([0-9][0-9,]*(?:\.[0-9]+)?)\s*([kmb])?$` and
  `\$?\s*([0-9][0-9,]*(?:\.[0-9]+)?)\s*([kmb])?(?![a-z])`, with keys `price` / `cost` / `dict` / `value`.

**`dev/sober/modules/Product`** (309 ln, extends `Record`) — `resolveItem, searchText, parseEnchants,
parseLevel, enchantsMatch, levelOf` — an item-spec matcher with an inner `Enchant` record, driven by
comma/semicolon lists (`[,;]`). It backs the "Item to snipe / to sell / to buy" settings.

## 2. Auction House & Auction Sniper — two different routes to the same data

### `AuctionHouse` (1,091 lines — the largest single module in the jar)

Not registered as a `Module` in the base list; it is the **GUI automation engine**:
`updatePrice, scan, ownListing, hasContent, isAhResultsNow, isAhRootNow, isChest, openYourItems,
collect, collectPass, relist, listFrom, stage, planStage, click, menuSlot, emptyMain, summary`.

It is a small **state machine that clicks the server's inventory GUI**, identified by screen title
(`order`, `auction`, `market`) and by chest contents:

- `isAhResultsNow` / `isAhRootNow` — which auction screen is open
- `menuSlot`, `emptyMain`, `isChest` — slot layout assumptions
- `ownListing`, `hasContent`, `scan` — enumerate your listings
- `collect` / `collectPass` — claim proceeds
- `planStage`, `stage`, `listFrom` — the listing flow
- `relist` when it sees *"price went up to $"*, else sell: *"no other listings, selling at $"*,
  *"cheapest is $…"*, *"selling at $… each."*

Config lives in `AuctionHouse$Config`, with `Listing` and `Problem` (`FAILED`) and `Stock` records.

### `AuctionSniper` (565 ln, `Module`, 14 settings)

> "Snipes cheap items from the auction house."

It has **two independent data paths**, and the settings select between them:

```java
tickManual()      → drive the GUI like AuctionHouse does
tickApi()         → GET https://api.donutsmp.net/v1/auction/list/1
handleApiResponse / handleAuctionList / handleConfirm / handleResell
matches(Product spec) / enchantmentIds / hasEnchantment
startPurchase / trackPurchase / sendWebhook
```

Network facts (the only hardcoded URL of its kind in the jar):

- `java.net.http.HttpClient.newBuilder().connectTimeout(6s).followRedirects(NORMAL)`
- endpoint `https://api.donutsmp.net/v1/auction/list/1`, plus `URI.create`
- `Mode` enum (`AuctionSniper$Mode`) chooses manual vs API
- settings `Item to snipe (item id, e.g. elytra)`, `Enchantments the item must have, comma separated
  (e.g. mending, unbreaking)`
- group **`Webhook`** → `StringSetting('Webhook Url', 'Discord webhook that gets a message for every
  sniped item (empty = off).', '')`

`sendWebhook(Purchase)` builds a Discord embed locally — `title: "Item Sniped"`,
`color: 16766720` (orange), fields `Item`/`Price` — and POSTs it **only if the user typed a URL**;
default is empty and it warns `"Invalid webhook URL."`. Nothing is sent anywhere unless configured.
See [09-SECURITY.md](09-SECURITY.md).

## 3. Auto Sell / Auto Shop / Panic Pay — command automation with real money consequences

### `AutoSell` (169 ln)
> "Automatically sells the chosen item via /sell or /order."
`openGui, depositItems, pickOrder`; sends `sell`, reads `Most Money Per Item`.
Settings (verbatim help): `Mode` = *"Sell: /sell GUI. Order: deliver to the best paying /order."*,
`Item` = *"Item to sell (item id, e.g. sea_pickle)."*,
`Order Player` = *"Only deliver to orders of this player (empty = anyone)."*,
`Delay` = *"Delay in ticks between moving stacks."*, `Quick Deliver` = *"Move all matching stacks in a
single tick."*

### `AutoShop` (355 ln)
> "Automatically buys the chosen item from /shop."
`dropItems, deliverItems, pickOrder`; sends `shop`.
Settings: `Item to buy from /shop (item id, e.g. ender_pearl)`, `Mode`,
`Amount` = *"Stacks of 64 to buy before emptying the inventory."*, `Delay`,
`Drop Delay` = *"Ticks between dropped stacks."*

### `PanicPay` (545 ln) — `DONUT_MACROS`, id **`panic-pay`**
The one-shot "dump everything and hand it to someone" macro:

```java
run() → openSell() → sellRounds()/sellMenuOpen() → takeOff() →
        inventoryCounts() → readBalance() → payBalance() → finish()
commands issued: /sell  /sell-armor  /sell-offhand  /pay <target> <amount>
```

Settings include `Pay To` (`pay-to`), `Sell Armor` (`sell-armor`), `Sell Offhand` (`sell-offhand`),
plus a `Payment` enum with states ending in `FAILED`. Guard messages recovered:
*"Join a server first."*, *"Set Pay To to a player name first."*, *"Pay To is your own name."*,
*"Panic Pay started"*. Logged under the chat prefix **"Sober Panic Pay"**.

## 4. Fake Pay / Fake Stats — client-side deception

These do **not** lie to the server; they lie to *you* (or to a screenshot). Both operate on the
client's own render/text path only.

### `FakePay` (273 ln)
> "While it is on, /pay <player> <amount> is not sent to the …"
`allowCommand, register, run, intercept, status, amountList, showPaid, showReceived, show, fill,
grouped, parse, flush`. It intercepts the outgoing `/pay` command and renders a fabricated receipt
using templates the user edits:

```
&fYou paid %icon%%player% &a$ %amount%            (Chat Paid)
&fYou paid %player% &a$ %amount%                  (Action Bar Paid)
&f%icon%%player% paid you &…                      (Chat Received)
```
plus an `Icon` setting and "Action bar text after /pay. Empty shows nothing."

### `FakeStats` (353 ln)
> "Changes your money, shards, kills, deaths and playtime on …"
It rewrites the **sidebar scoreboard** locally: `line, changed, beginSidebar, applyLine, applyScore,
labelEnd, indexOfWord, normalize, valueStart, firstStyle, replace`.
Settings: `Money`, `Shards` (*"Shards shown on the scoreboard. Empty keeps your real shards."*),
`Kills`, … i.e. empty = real value, non-empty = cosmetic replacement. Inner `Stat` enum.

`RelogMethod`'s counterpart for scoreboard reading is `dev/sober/mixin/PlayerListHudAccessor`
(`sober$getHeader`, `sober$getFooter` on `class_355` PlayerListHud) — that is how sidebar text is
obtained at all.

## 5. Relog / RTP / Auto Log / Auto Reconnect — survivability and travel

### `RelogMethod` (228 ln)
> "Logs out when you reach a set height or press your relog key."
`past, relog, tickAlways`; settings `Mode`, `Relog Key`, `Height` (*"Y level that triggers the
relog."*), `Trigger` (*"Relog when you go below or above the height."*), `Rejoin` (*"Joins the server
again right after the logout."*), `Rejoin Delay` (ms), `Auto Off`.
Chat output: `"Relogged at Y %d. Relog Method is now off."` / `"… Press %s to relog again."`,
prefix **"SoberClient Relog Method"**. This is the classic height-based pearl/relog trick.

### `RtpMethod` (417 ln, 11 settings)
> "Runs a random teleport command again and again until you land …"
`limit, distance, send, waitTeleport, check, wet, reject, retry, found, onMessage`.
Sends `rtp east`; settings `Command`, `Delay` (12, range 3–120), `Teleport Timeout`
(*"Seconds to wait for the teleport before trying again."*), `Max Tries`
(*"Stops after this many tries. 0 means no limit."*), `Good Coordinates`, `Mode`, `Test Tries`
(*"Spots Smart only looks at to learn …"*). Inner enums `Mode`, `Stage`, `Trigger`.
`wet`/`reject`/`distance` show it **evaluates the landing spot from chat messages** (`onMessage`) and
re-rolls until the destination matches a rule (e.g. not in water, far enough).

### `AutoLog` (77 ln) + `AutoReconnect`
> Auto Log: "Leaves the server when a player comes near you or your heart…"
`nearest()` + settings `Range` (32, 0–128), `Health` (*"Also logs out at or below this many hearts.
0 turns it off."*), `Auto Off` (*"Turns Auto Log off after it logged you out, so you can join again."*).
Two anonymous inner classes handle the disconnect path. `AutoReconnect`
(*"Joins the server again a few seconds after you were kicked"*) closes the loop, using saved
server data — together they implement automatic "see player → quit → rejoin".

### `HomeReset` (60 ln) + `KeyHomesetter`
`HomeReset`: *"Deletes a home and sets it again where you stand, with one key press."* → sends
`delhome <name>` then `sethome <name>` after `Delay` ticks ("Ticks between /delhome and /sethome");
confirms `"Home %s was reset here."`, guards `"Set a home name first."`.
`KeyHomesetter`: *"Sets a home where you stand each time you press the key."* → `sethome <name>`.
This is home-trap/anti-trap workflow on servers that allow home commands.

## 6. Staff Live — the only active surveillance feature

`dev/sober/modules/StaffLive` (326 ln) — `poll, check, youtube, tiktok, tiktokPage, tiktokApi,
announce`; implements a `Status` interface and has inner `Entry`, `Platform`, `Stream`.

> "Notifies you when Pastagamer08, W1zox_ or Munkerlich goes live."

It **polls public creator pages** so the player can tell whether staff are streaming (and therefore
whether a raid is being watched). Exact endpoints recovered from the constant pool:

```
https://www.youtube.com/@pastagamer08/streams
https://www.youtube.com/@wizoxlol/streams
https://www.youtube.com/@Munkerlich/streams
https://www.tiktok.com/@pastagamer08/live
https://www.tiktok.com/api-live/user/room/?aid=1988&sourceType=54&uniqueId={}
https://www.youtube.com/@{}/live      (templated, for user-added channels)
```

- `HttpClient` with `connectTimeout`, `followRedirects(NORMAL)`, 10 s request timeout
- settings: `Interval` (seconds between polls), one `BoolSetting` per staff member with help text
  *"Notifies when <name> goes live on TikTok or YouTube."*, and a list of extra platforms
  (`StaffLive$Platform.YouTube` / `.TikTok`)
- `tiktokPage`/`tiktokApi` parse TikTok's live-room JSON; `youtube` scrapes the `/streams` page
- **Nothing is sent to these hosts except a GET**; no cookies or credentials are attached

## 7. Gamble — a link, not a cheat

`dev/sober/modules/Gamble` is 21 lines total:

> "Ask to open DonutGlint in your browser." → `https://donutglint.com/`

`URI.create` + `dev/sober/gui/MenuKit` (also uses `URI.create`) open the OS browser. DonutGlint is a
third-party cosmetic/market site; the module only opens the link.

## 8. Fake Roles and the cosmetic Donut extras

- `dusk/PlayerTools$Roles` — *"Preview a local role beside your name in Tab."* backed by
  `dusk/playerhooks/TabRole` (`@Inject class_355.method_1918 @At …`), i.e. it edits the tab list
  **locally only**.
- `dusk/Username` and `dusk/Landing` persist in `config/dusk-visuals.properties` and change local
  profile rendering (`dusk/mix/LocalProfile → class_640`).

## 9. Why config import deliberately skips three modules

A UI string in `dev/sober/gui/*` states the policy:

> "Imported configs never change Auction Sniper, Auto Sell or Panic Order, because they send commands."

`ConfigSlots.sensitive(...)` implements it. That is the clearest signal of the authors' own risk model:
**the money-moving modules never change state implicitly.**
