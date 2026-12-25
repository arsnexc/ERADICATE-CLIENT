# 09 — Security and privacy assessment

Method: every string constant in all 716 first-party classes was decoded and searched; every
reference to `java.net.*`, `java/lang/Runtime`, `ProcessBuilder`, `java.io`/`java.nio.file`,
`java.awt.Robot`, `sun.misc.Unsafe`, `javax.script`, `java.lang.reflect` and
`java.lang.invoke` was enumerated from the constant pools; the two embedded PowerShell scripts were
read in full. **Nothing was executed.**

## Verdict

> **This is a game cheat, not malware.** No credential theft, no exfiltration, no command-and-control,
> no persistence mechanism, no downloader, no obfuscated payload, no other-mod tampering.
> The real risks are (1) **anti-cheat/server bans**, (2) **money loss from the economy macros**, and
> (3) **the PowerShell child processes**, which are benign by inspection but are exactly the shape
> antivirus flags.

## 1. External network surface — 5 hosts, all accounted for

A scan of every `String` constant in the jar found **only five domains**. There are **zero** Discord
webhook URLs, telemetry endpoints, update servers, or IP literals anywhere.

| Host | Caller | Purpose | Data sent |
|---|---|---|---|
| `api.donutsmp.net/v1/auction/list/1` | `AuctionSniper.tickApi()` | read the public auction list | GET, no auth |
| `lrclib.net/api/get`, `/api/search` | `dusk/NowPlaying` | synced lyrics for the Spotify card | GET; UA `SoberClient/1.0 (Minecraft mod; synced lyrics)`; query = song title + artist |
| `youtube.com/@…/streams`, `/@{}/live` | `StaffLive.youtube()` | check if a staff member is live | GET on public pages |
| `tiktok.com/api-live/user/room/?aid=1988&sourceType=54&uniqueId={}` | `StaffLive.tiktokApi()/tiktokPage()` | same, TikTok | GET on a public endpoint |
| `donutglint.com/` | `Gamble` | *opens in the OS browser*, not fetched | — |

Hardcoded staff handles being monitored: **`Pastagamer08`, `W1zox_` (`@wizoxlol`), `Munkerlich`**.
Channels beyond those are user-added strings.

All three HTTP users share one pattern:
`HttpClient.newBuilder().connectTimeout(6s).followRedirects(NORMAL)` + 10 s request timeout +
`HttpResponse.BodyHandlers.ofString(UTF_8)`. **No cookies, no Authorization headers, no
`User-Agent` spoofing of a real client, no certificate overrides.** Nothing is uploaded.

**Only three classes in the entire jar reference `java.net.http.HttpClient`**
(`AuctionSniper`, `StaffLive`, `dusk/NowPlaying`).

### Optional, user-supplied outbound path

`AuctionSniper` group **`Webhook`** → `StringSetting("Webhook Url", "Discord webhook that gets a
message for every sniped item (empty = off).", "")`. `sendWebhook(Purchase)` builds
`{embed:{title:"Item Sniped", color:16766720, fields:[Item, Price]}}` and POSTs **only if non-empty**;
otherwise warns `"Invalid webhook URL."`. **Default is off. No URL is embedded in the jar.**

## 2. Process execution — 2 classes, 2 scripts, both inspected

Only `dev/sober/music/SpotifyLink` and `dusk/NowPlaying` construct a `ProcessBuilder`. Both spawn
PowerShell, both from `%SystemRoot%`, both with `-NoProfile -NonInteractive -redirectError(DISCARD)`:

```java
// dusk/NowPlaying  — script kept in memory
String s = new String(getResourceAsStream("/dusk/Media.ps1").readAllBytes(), UTF_8)
              .replace("PARENTID", String.valueOf(ProcessHandle.current().pid()));
new ProcessBuilder(systemRoot + "\\System32\\WindowsPowerShell\\v1.0\\powershell.exe",
                   "-NoLogo","-NoProfile","-NonInteractive","-Command", s)
        .redirectError(DISCARD).start();

// dev/sober/music/SpotifyLink — script written to a file
// extracted from /dusk/SoberSpotify.ps1, same PARENTID substitution → "sober-spotify.ps1"
new ProcessBuilder(powershell, "-NoLogo","-NoProfile","-NonInteractive",
                   "-ExecutionPolicy","Bypass","-File", path)
        .redirectError(DISCARD).start();
commands = new OutputStreamWriter(process.getOutputStream(), UTF_8);   // media-key channel
```

Both are **Windows-only** and gated behind the Spotify modules.

**`dusk/Media.ps1`** (2,662 bytes) — read it yourself; it is plain text in the jar. It
`Add-Type -AssemblyName System.Runtime.WindowsRuntime` and uses
`Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager` to poll the session whose
`SourceAppUserModelId` matches `Spotify`, then emits one JSON line per 850 ms on stdout:
`{title, artist, pos, duration, playing, cover?}` where `cover` is the thumbnail as base64.
Loop condition is `while (Get-Process -Id PARENTID)` — it exits when Java exits.
**No network calls, no filesystem writes, no registry, no `Invoke-WebRequest`, no `Start-Process`, no
`iwr`, no encoded command.**

**`dusk/SoberSpotify.ps1`** (9,289 bytes) — SMTC playback control plus **WASAPI per-app volume**: it
`Add-Type` compiles inline C# declaring `MMDeviceEnumerator`, `IMMDeviceEnumerator`, `IMMDevice`,
`IAudioSessionManager2`, `IAudioSessionEnumerator`, `IAudioSessionControl2`, `ISimpleAudioVolume`
(COM GUIDs `BCDE0395-…`, `A95664D2-…`, `77AA99A0-…`, `87CE5498-…`) so it can find the **Spotify
process's own audio sessions** and read/set their volume. It also accepts commands on stdin (play /
pause / next / prev / volume) — that's the `OutputStreamWriter`.
**Scanned for network/exec/registry/persistence primitives: zero matches** except one
`Get-Process` and one `ToBase64String` (album art).

**The `-ExecutionPolicy Bypass` + inline-C# + process-ID-keyed loop combination is precisely what
heuristics-based AV flags.** Expect detections on this jar; they are false positives with respect to
malware, but they are *technically accurate* descriptions of what the code does.

## 3. Filesystem

No `java.nio.file.Files` write outside the config directory was found. All paths are
`FabricLoader.getInstance().getConfigDir()`-rooted (21 distinct files, inventoried in
[02-CORE.md §5](02-CORE.md)). Notable:

- `ResetAll.moveFiles()` **relocates** to `config/sober-backups` instead of deleting
  (*"Your old files are moved to config/sober-backups, nothing is deleted."*)
- `Config.backup()` snapshots before writes
- `dev/sober/config/FriendStore` writes `config/sober/friends.json`
- `SpotifyLink` writes one temp `.ps1` — the only file written outside `config/`
- **No** access to `.minecraft/credentials.json`, `versions/*/`, `bin/`, launchers, browser profiles,
  `%APPDATA%` outside Fabric's config dir, or any other mod's files. No `System.getProperty("user.home")`
  traversal was found.

## 4. Reflection / bytecode / hooking

| Technique | Where | Notes |
|---|---|---|
| `Proxy.newProxyInstance` | **only** `dev/sober/util/SeedGeodes` | fabricates an implementation to reach private generator internals; not a plugin/loader |
| Access widener | `soberclient.accesswidener` | opens **4** `DensityFunction` inner classes — narrow and declared |
| Mixins | 124 classes / 162 injectors | all `client`-side; no `@Overwrite`, no server mixins (`environment: client`) |
| `MethodHandles` / `LambdaMetafactory` | widespread | normal for Java 21 lambdas + `LambdaListenerFactory`'s fast event dispatch |
| `sun.misc.Unsafe` | **absent** | |
| `java.awt.Robot` | **absent** | no synthetic input at the OS level |
| `javax.script` | **absent** | no scripting engine |
| `java.net.ServerSocket` / `Socket` | **absent** | **it cannot listen or accept connections** |
| `NetworkInterface` / DNS tricks / `.onion` / `transfer.sh` / `pastebin` / `ngrok` | **absent** | |
| `Runtime.exec` | **absent** (only `getRuntime().availableProcessors()` in `SeedGeodes`) | |

## 5. Behaviour that is legitimately "cheat", stated plainly

These are the parts that get accounts banned; none of them are malware concerns but all of them are
protocol/anti-cheat relevant:

- **Client-side packet interception before Minecraft parses them.**
  `feature/PacketEventsMixin` injects at `HEAD` of `class_2535.method_10770(ChannelHandlerContext,
  class_2596)` (Netty `channelRead`) and `method_52906(class_2596, ChannelFutureListener, boolean)`
  (write path). `Fly` uses this to `suppressFlightVerticalInput` — cancelling the server's own motion
  corrections rather than reacting to them. `Velocity`, `NoFall` and `Criticals` ride the same hooks.
- **Movement substitution**: `@ModifyReturnValue` on `LivingEntity`/`Entity` travel methods
  (`FlyEntityMixin` → `class_1297.method_5799/method_5771`, `ElytraFlyMixin` →
  `class_1309.method_6128`, `SpeedMixin`/`EntityControlEntityMixin` → `method_5784`),
  plus `PlayerMoveEventsMixin` on `class_746`.
- **Combat range/timing**: `ReachMixin` and `PlayerAttackMixin` (`method_7324`, `method_55755`,
  `method_55754`), `@Inject class_636.method_2918` for `Criticals`, `class_1657.method_49484`
  return-value rewrite.
- **Timer manipulation**: `feature/TimerMixin` targets `class_9779$class_9781.method_60639(J)I` —
  this is what the `Timer` settings in `Speed`/`Fly` actually do.
- **World-data reading beyond what is rendered**: the `LightStorage` /
  `ChunkToNibbleArrayMap` / `ChunkLightProvider` accessor chain exposes light for chunks the player
  is not shown, which is the mechanical core of Light Finder and Sus Chunks.
- **Server-GUI automation**: `AuctionHouse` (1,091 ln) drives the auction inventory by slot index and
  screen title; `AutoSell`/`AutoShop`/`PanicPay` issue `/sell`, `/order`, `/shop`, `/pay`.
- **Deception of other players**: `StaffLive` (monitoring whether staff are streaming),
  `PlayerESP`/`Tracers` (seeing players through walls), `FakePay`/`FakeStats`/`Fake Roles`
  (fabricated receipts, scoreboard and tab text — **local-only rendering**, they do not modify server
  state), `NameProtect` (`@ModifyVariable` at `HEAD` in `class_5223.method_27479`, rewriting the
  rendered username).

**Economic risk:** `PanicPay` sells the entire inventory **and armor** and then pays the balance to a
configured player, from one keybind. `AutoShop` buys until the inventory is full. `AuctionSniper`
spends money automatically. `Exclusions` and `Addons.share()` both reflect the authors' own awareness
of this — and `ConfigSlots.sensitive()` keeps those modules out of imported configs so a shared code
cannot silently re-point `Pay To`.

## 6. Supply-chain notes for anyone rebuilding this

- **Unsigned.** No `META-INF/MANIFEST.MF` at all, so no `Main-Class`, no `Class-Path`, no
  `Signature-*`. `java -jar` will not run it; it is a Fabric mod, drop-in to `mods/`.
- **Repacked by hand.** 1,771 zip entries with 2026-12-18/19 timestamps except the LWJGL files
  (2023-09-16), and directory entries present — not a plain Gradle output.
- **Native binary present.** `lwjgl_nanovg.dll` (526,848 B). Its SHA-1 sidecar is in
  `META-INF/windows/x64/…dll.sha1`, so the file **can be verified** against the upstream LWJGL 3.3.3
  artifact: `sha1sum windows/x64/org/lwjgl/nanovg/lwjgl_nanovg.dll` compared with that `.sha1`.
  Sidecars for the other 7 platforms remain but their binaries were stripped.
- **GPL-3.0-only**, with `LICENSE`, `LICENSE_anubis`, `NOTICE.md` (an unusually thorough attribution
  document naming Anubis 0.9.9 / 0.9.9.1 / 0.9.9.3 by *4ldenz*, Odin by *odtheking* under BSD-3,
  LWJGL/NanoVG, 13 fonts, Ouranos skyboxes, a CC-BY-4.0 Sketchfab model, the Unshaded Blocks pack),
  `FONT-LICENSES.txt` (26 KB) and four credit files.
  `PEARL-CREDITS.txt` / `TOTEM-CREDITS.txt` list 15 and 20 third-party **resource packs** whose
  textures were extracted into the jar ("*Chill resource pack selections. Textures belong to their
  respective authors*") — i.e. redistribution of other people's texture packs, which is the one part
  of this jar with unclear licensing.
- **Provenance is self-documented.** `META-INF/Sober-Combat-Atmosphere.txt` openly names the donor jar
  `Sober-Player-PvP-Fire-Particles-1.21.11.jar`, says `Krypton-master.zip` was consulted "as a module
  inventory only", and states the build was validated by "bytecode analysis … no Minecraft runtime
  launch" — the authors themselves never ran it in-game during the merge.

## 7. If you are deciding whether to run it

1. **It will not steal anything you own** (based on exhaustive static review) — but only if you run it
   **exactly as shipped**. `-ExecutionPolicy Bypass` + PowerShell + a writable `.ps1` in a temp
   location means: if the file is ever replaced or a modified build is obtained elsewhere, the
   PowerShell path is the soft spot. Inspect the two `.ps1` entries of any build you run.
2. **It will get you banned** on any server with anti-cheat; `Velocity`, `Reach`, `Timer`, `Fly`,
   `X-Ray`-adjacent light access and the auto-commands are all detectable.
3. **`PanicPay`/`AutoShop`/`AuctionSniper` move real currency.** `Pay To` is a plain string setting;
   a typo or a malicious shared config is a one-keybind irreversible transfer — the client mitigates
   this by excluding the module from imports, but not from typos.
4. **StaffLive is the privacy-sensitive one**: a hardcoded list of named players' YouTube/TikTok
   channels is polled automatically, and the results are displayed. That is unremarkable as
   behaviour but the list is baked in.
