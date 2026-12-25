# Class inventory (716 first-party classes, 767 in JAR)

Every class file in the JAR, grouped by package. `★` marks a class the registry recognises as a user-facing module. `dev/sober` and `dusk` are first-party; the rest are bundled.

| tree | classes | |
|---|---|---|
| `dev` | 444 | **first-party** |
| `dusk` | 272 | **first-party** |
| `org` | 51 | bundled LWJGL NanoVG Java bindings |

**767 classes in 48 packages.**

## `dev/sober`  (5)
  `ClickGuiKey`  `Config`  `ConfigSlots`  `ResetAll`  `SoberClient`

## `dev/sober/chat`  (2)
  `ModuleChat`  `ModuleChat$Body`

## `dev/sober/combat`  (37)
  `Action`  `AimAssistModule`★  `AimAssistModule$AimAt`  `AnchorMacroModule`★  `AutoCrystalModule`★  `AutoDoubleHandModule`★  `AutoHitCrystalModule`★  `AutoInvTotemModule`★  `AutoInvTotemModule$Mode`  `AutoJumpResetModule`★  `AutoTotemModule`★  `AutomatedInventoryScreen`  `Combat`  `CrystalOptimizerModule`★  `DoubleAnchorModule`★  `ElytraSwapModule`★  `HitBoxModule`★  `HoverTotemModule`★  `Inventory`  `InventoryUtils`  `ItemUtils`  `MaceBomberModule`★  `MaceBomberModule$Phase`  `MaceBomberModule$TargetPriority`  `MaceSwapModule`★  `NoHitDelayModule`★  `NoHitDelayModule$1`  `ShieldBreakerModule`★  `ShieldBreakerModule$Mode`  `SoberModule`  `SoberModule$NumberOption`  `SoberModule$RangeOption`  `SpearSwapModule`★  `StaticHitBoxesModule`★  `TotemMode`  `TotemOffhandModule`★  `TriggerBotModule`★

## `dev/sober/combat/mix`  (7)
  `Controls`  `Crystals`  `SlotAccess`  `Standing`  `Sync`  `Targeting`  `Totems`

## `dev/sober/config`  (1)
  `FriendStore`

## `dev/sober/event`  (22)
  `CancellableEvent`  `CancellableEventType`  `Event`  `EventBus`  `EventBus$1`  `EventBus$2`  `EventBus$HandlerSpec`  `EventBus$RegistrationEntry`  `EventHandler`  `EventListener`  `EventPool`  `EventPriority`  `EventType`  `LambdaListenerFactory`  `Listener`  `ListenerErrorReporter`  `ListenerHandle`  `ListenerList`  `ListenerList$Handles`  `PooledCancellableEventType`  `PooledEventType`  `Stage`

## `dev/sober/event/impl`  (12)
  `KeyInputEvent`  `ModuleToggleEvent`  `MouseInputEvent`  `PacketAppliedEvent`  `PacketReceiveEvent`  `PacketReceiveNettyEvent`  `PacketSendEvent`  `PlayerAttackEntityEvent`  `PlayerMoveEvent`  `Render2DEvent`  `Render3DEvent`  `TickEvent`

## `dev/sober/gui`  (103)
  `Avatars`  `Backdrop`  `Backdrop$Mapping`  `Backdrop$Texture`  `BlockPickerScreen`  `BrandTextures`  `BrandTextures$Sprite`  `CardTexture`  `ColorWheel`  `ConfigPanel`★  `ConfigPanel$Button`  `CrispText`  `CrispText$Atlas`  `CrispText$Glyph`  `CrispText$Page`  `CrispText$Texture`  `Drift`  `DropdownScreen`  `DropdownScreen$1`  `DropdownScreen$Hit`  `DropdownScreen$Key`  `DropdownScreen$Kind`  `DropdownScreen$Panel`  `DropdownScreen$Timed`  `ExactImage`  `Fonts`  `Fonts$Family`  `Fonts$Weight`  `GlassScreen`  `GlassScreen$Hit`  `GlassScreen$Open`  `GlassScreen$Tab`  `GuiBatch`  `GuiBatch$Element`  `GuiQuads`  `GuiQuads$Element`  `Icons`  `Icons$Icon`  `LivePalette`  `MenuFace`  `MenuKit`  `MenuKit$1`  `MenuKit$2`  `MenuOptions`★  `MenuOptions$AccentMode`  `MenuOptions$Format`  `MenuOptions$HoverStyle`  `MenuOptions$SoundPack`  `MenuOptions$Style`  `ModuleIcons`  `ModuleMenu`  `ModulePreview`  `MonoKit`  `NamedPresets`  `Notifications`  `Notifications$Entry`  `Notifications$Type`  `OverlayCanvas`  `PanelScreen`  `PanelScreen$1`  `PanelScreen$Hit`  `PanelScreen$Key`  `PanelScreen$Tab`  `Profiles`  `Profiles$Slot`  `PublicCodes`  `RegionMap`  `RegionMap$Region`  `RegionMap$Server`  `ScSpotifyCard`  `ScSpotifyCard$Layout`  `ScWidgets`  `ScWidgets$Metrics`  `ScreenStyle`  `ScreenStyle$Run`  `ScrollPreview`  `SdfText`  `SettingsPane`  `SettingsPane$Hit`  `SettingsPane$Key`  `SettingsPane$Kind`  `SettingsPane$Palette`  `SharpTexture`  `Silver`  `SkinTab`  `SkinTab$Hit`  `Smooth`  `Smooth$LinearTexture`  `SoberScreen`  `Storm`  `Theme`  `Theme$1`  `TypedText`  `TypedText$Arrivals`  `TypedText$Draw`  `TypedText$Ghost`  `TypedText$Glyph`  `TypedText$Measure`  `UiSounds`  `UiSounds$1`  `UiTheme`  `UiTheme$Preset`  `WorldLabel`

## `dev/sober/input`  (2)
  `ModuleKeybinds`  `SoberKeyPolling`

## `dev/sober/mixin`  (22)
  `BlockCollisionAccessor`  `ChunkGeneratorAccessor`  `ChunkLightProviderAccessor`  `ChunkToNibbleArrayMapAccessor`  `ClientPlayerEntityMixin`  `ClientPlayerStateAccessor`  `ClientWorldAccessor`  `DialogScreenAccessor`  `EntityMixin`  `GameRendererAccessor`  `HudEventsMixin`  `InGameHudMixin`  `InteractionManagerAccessor`  `KeyboardInputMixin`  `LightStorageAccessor`  `MouseEventsMixin`  `NameProtectMixin`  `PlayerListHudAccessor`  `PortedBlockUpdateMixin`  `PortedLightFeedMixin`  `TickEventsMixin`  `WorldEventsMixin`

## `dev/sober/mixin/feature`  (27)
  `BoatNoclipMixin`  `CriticalsMixin`  `ElytraFlyMixin`  `EntityControlBoatMixin`  `EntityControlEntityMixin`  `EntityControlMobMixin`  `EntityControlPlayerMixin`  `FlyEntityMixin`  `FlyPlayerMixin`  `JesusCollisionMixin`  `JesusEntityMixin`  `JesusFluidMixin`  `JesusPowderSnowMixin`  `KeyEventsMixin`  `NetworkEventsMixin`  `NoJumpDelayMixin`  `PacketEventsMixin`  `PlayerAttackMixin`  `PlayerMoveEventsMixin`  `ReachMixin`  `SneakInputMixin`  `SneakInteractMixin`  `SneakPlayerMixin`  `SpeedMixin`  `TimerMixin`  `TridentBoostMixin`  `VelocityMixin`

## `dev/sober/module`  (12)
  `BusModule`  `Category`  `CombatMacroLock`  `Exclusions`  `HudOverlayProvider`  `Module`  `ModuleCategory`  `ModuleManager`  `ModuleRegistry`  `Presets`  `Status`  `Status$Row`

## `dev/sober/modules`  (101)
  `AdvancedFinder`  `AdvancedFinder$MissingVisitor`  `AdvancedFinder$Probe`  `AdvancedFinder$ProbeVisitor`  `AdvancedFinder$Scan`  `AuctionHouse`  `AuctionHouse$Config`  `AuctionHouse$Listing`  `AuctionHouse$Problem`  `AuctionHouse$Stock`  `AuctionSniper`★  `AuctionSniper$Mode`  `AuctionSniper$Purchase`  `AutoJump`★  `AutoLog`★  `AutoLog$1`  `AutoLog$2`  `AutoMine`★  `AutoReconnect`★  `AutoReconnect$1`  `AutoSell`★  `AutoSell$Mode`  `AutoShop`★  `AutoShop$Mode`  `AutoTool`★  `AutoWalk`★  `BoatNoclip`★  `Boatfly`★  `ClickTp`★  `CombatItems`  `Criticals`★  `Dialogs`  `Dialogs$1`  `Dialogs$Button`  `Dialogs$View`  `ElytraFly`★  `ElytraFly$1`  `ElytraSwap`★  `EntityControl`★  `EntitySpeed`★  `FakePay`★  `FakeStats`★  `FakeStats$1`  `FakeStats$Stat`  `FastUse`★  `FastUse$Mode`  `Fly`★  `FlySpeed`★  `Freecam`★  `Freelook`★  `Gamble`★  `Gui`  `HomeReset`★  `Jesus`★  `KeyHomesetter`★  `KillAura`★  `LightFinder`★  `LightFinder$LitBlock`  `LightFinder$Show`  `MacroWorker`  `MacroWorker$Cancelled`  `NetheriteFinder`★  `NetheriteVisuals`  `NetheriteVisuals$Label`  `NetheriteVisuals$Options`  `NetheriteVisuals$Section`  `NetheriteVisuals$Wave`  `NoFall`★  `NoJumpDelay`★  `PanicPay`★  `PanicPay$Payment`  `PlayerESP`★  `Product`  `Product$Enchant`  `Reach`★  `RelogMethod`★  `RelogMethod$Mode`  `RelogMethod$Trigger`  `RtpMethod`★  `RtpMethod$1`  `RtpMethod$Mode`  `RtpMethod$Stage`  `ServerText`  `Sneak`★  `SpawnerBeam`★  `Speed`★  `SpeedMine`★  `SpeedMine$Mode`  `Spider`★  `Sprint`★  `StaffLive`★  `StaffLive$Entry`  `StaffLive$Platform`  `StaffLive$Stream`  `SusChunks`★  `SusChunks$Area`  `SusChunks$Flag`  `SusChunks$Obs`  `SusChunks$Read`  `TridentBoost`★  `Velocity`★

## `dev/sober/modules/elytrafly`  (6)
  `BounceMode`  `ElytraFlightMode`  `ElytraFlightModes`  `ElytraFlyInventory`  `Pitch40Mode`  `VanillaMode`

## `dev/sober/modules/entitycontrol`  (1)
  `EntityControlVehicleHook`

## `dev/sober/modules/sc`  (13)
  `NameProtect`★  `ScClock`★  `ScCoords`★  `ScEffects`★  `ScFps`★  `ScModuleList`★  `ScModuleList$Sort`  `ScPing`★  `ScSpeed`★  `ScSpotify`★  `ScTps`★  `ScWatermark`★  `ScWidget`

## `dev/sober/modules/speed`  (3)
  `SpeedMode`  `StrafeSpeedMode`  `VanillaSpeedMode`

## `dev/sober/music`  (1)
  `SpotifyLink`

## `dev/sober/render`  (7)
  `ChunkMarker`  `Color`  `Glow`  `Glow$Draw`  `Render3D`  `ShapeMode`  `TracerHud`

## `dev/sober/setting`  (9)
  `BlockListSetting`  `BoolSetting`  `ColorSetting`  `EnumSetting`  `IntSetting`  `ItemSetting`  `KeySetting`  `Setting`  `StringSetting`

## `dev/sober/setting/lite`  (12)
  `BooleanSetting`  `BooleanSetting$Value`  `ColorSetting`  `KeySetting`  `LiteSetting`  `ModeSetting`  `ModeSetting$Choice`  `ModeSetting$Slot`  `NumberSetting`  `NumberSetting$Grid`  `StringSetting`  `StringSetting$Preset`

## `dev/sober/util`  (26)
  `Chat`  `ChunkScanner`  `DonutUtils`  `ExactDensity`  `ExactDensity$Flat`  `ExactDensity$Interpolated`  `FoglessLines`  `GeodeClock`  `GeodeClock$Measure`  `InvUtil`  `LightLeak`  `MobilePerformance`  `PerformanceBudget`  `SeedCarvers`  `SeedCarvers$1`  `SeedGeodes`  `SeedGeodes$1`  `SeedGeodes$Geode`  `SeedGeodes$Stand`  `SeedWorld`  `SeedWorld$1`  `SeedWorld$2`  `SeedWorld$3`  `ShaderOverlay`  `TickWorkBudget`  `TracerEngine`

## `dev/sober/util/glyph`  (5)
  `GlyphCanvas`  `GlyphShapes`  `GlyphShapes$Builder`  `GlyphSwarm`  `GlyphTint`

## `dev/sober/util/netherite`  (6)
  `HiddenDebrisScanner`  `HiddenDebrisScanner$PaletteRead`  `NetheriteChunkTracker`  `NetheriteChunkTracker$Candidate`  `NetheriteChunkTracker$CandidateListener`  `NetheriteChunkTracker$RevealListener`

## `dev/sober/util/pvp`  (1)
  `InputControl`

## `dev/sober/util/spotify`  (1)
  `AlbumArt`

## `dusk`  (73)
  `Atmosphere`★  `Atmosphere$Amount`  `Atmosphere$Choice`  `Atmosphere$Type`  `BeatsCard`  `Cameras`  `Choreo`  `Dance`  `Dusk`  `Dusk$Finish`  `Dusk$Glint`  `Dusk$Pearl`  `Dusk$Skin`  `Dusk$Sky`  `Dusk$Tags`  `Dusk$Totem`  `Dusk$Visual`  `Dusk$Weapon`  `Fullbright`★  `GlintFilter`  `ItemGlow`★  `ItemGlow$1`  `ItemGlow$Amount`  `ItemGlow$Choice`  `ItemGlow$Mobs`  `ItemGlow$Style`  `Landing`  `LiveGlint`  `NowPlaying`  `NowPlaying$Art`  `NowPlaying$Track`  `NowPlaying$Words`  `NvgCanvas`  `NvgCanvas$GlState`  `NvgCanvas$Painter`  `Panorama`  `Plates`★  `Plates$Card`  `Plates$Font`  `Plates$Health`  `Plates$Items`  `Plates$Sight`  `Plates$Style`  `Plates$Walls`  `PlayerTools`  `PlayerTools$Fire`★  `PlayerTools$Rank`  `PlayerTools$Roles`★  `SkinLayout`  `SkyMotion`  `StreamGlass`  `StreamHud`  `StreamHud$Player`★  `StreamHud$Songs`★  `Username`  `Wardrobe`★  `Wardrobe$Amount`  `Wardrobe$Cap`  `Wardrobe$Design`  `Wardrobe$Hat`  `Wardrobe$Keys`★  `Wardrobe$Keys$Voice`  `Wardrobe$Rest`  `Wardrobe$Tint`  `Wardrobe$Wings`  `Wave`★  `Wave$Amount`  `Wave$Choice`  `Wave$Look`  `Wave$Option`  `Wave$Palette`  `Wave$Tint`  `Wheel`

## `dusk/air`  (17)
  `Format`  `Powder`  `Powder$Cap`  `Powder$Puff`  `Settling`  `Settling$Spot`  `d`  `g`  `l`  `o`  `o$m`  `o$r`  `t`  `u`  `u$l`  `u$o`  `u$r`

## `dusk/airhooks`  (5)
  `FreshBlock`  `M1786`  `M1787`  `M1788`  `SnowBlast`

## `dusk/bridge`  (2)
  `Addons`  `BaseFindingPort`

## `dusk/camhooks`  (5)
  `CameraMixin`  `EntityLookMixin`  `GameRendererMixin`  `KeyboardInputMixin`  `MouseMixin`

## `dusk/cord`  (41)
  `BlockDodge`  `BoostPace`  `ClearView`★  `ClientWidgets`  `ClientWidgets$ClickSound`  `ClientWidgets$Clicks`★  `ClientWidgets$Creamy`★  `ClientWidgets$Frames`★  `ClientWidgets$Hud`★  `ClientWidgets$Hud$1`  `ClientWidgets$Keyboard`★  `ClientWidgets$Position`★  `ClientWidgets$Preset`  `ClientWidgets$Row`  `ClientWidgets$Style`  `ClientWidgets$Tone`  `ClientWidgets$Widget`  `Colors`  `CordFinder`★  `CordFinder$Beam`  `CordFinder$PathStyle`  `FieldKit`  `FieldKit$Activity`★  `FieldKit$Blocks`★  `FieldKit$Debug`★  `FieldKit$Lens`  `FieldKit$Look`  `FieldKit$Storage`★  `FlightPlan`  `FlightPlan$Heading`  `FlightPlan$Probe`  `Gfx`  `KeyBed`  `Liquid`  `LobbyGlass`  `Route`  `Route$Checkpoints`  `ScHudInput`  `Shaders`★  `Shaders$Look`  `SurfaceMarks`

## `dusk/cord/input`  (12)
  `ChatEditor`  `ClearFog`  `ClearOverlay`  `ClearRain`  `FieldSignals`  `FieldUpdates`  `GlassAccess`  `HudClock`  `KeyboardHook`  `MouseHook`  `PearlHook`  `ToyHook`

## `dusk/feather`  (22)
  `d`  `e`  `f`  `f$b`  `i`  `l`  `l$c`  `l$r`  `m`  `m$v`  `m$w`  `n`  `t`  `t$b`  `t$p`  `t$u`  `t$v`  `w`  `w$a`  `w$n`  `y`  `y$j`

## `dusk/festive`  (10)
  `Bounds`  `b`  `b$g`  `b$r`  `i`  `r`  `r$w`  `w`  `w$b`  `x`

## `dusk/gifts`  (8)
  `Collection`  `Custom`  `PackLoot`  `Packs`  `Packs$Scrap`  `Prizes`  `Reel`  `Wrap`

## `dusk/impact`  (3)
  `Light`  `PearlGone`  `PearlHit`

## `dusk/light`  (13)
  `Entry`  `Pipelines`  `j`  `q`  `q$e`  `s`  `s$h`  `s$i`  `s$k`  `s$n`  `s$o`  `w`  `w$a`

## `dusk/lighthooks`  (8)
  `Hit`  `M1605`  `M1670`  `M1671`  `M1672`  `M1673`  `M1674`  `M1677`

## `dusk/mix`  (13)
  `CloudHook`  `FinishTexture`  `GlintDraw`  `GlintQueue`  `Items`  `LocalProfile`  `Outfit`  `PlateEntity`  `PlateHud`  `Shine`  `SkyHook`  `Speed`  `Strength`

## `dusk/optics`  (6)
  `VisualTrio`  `VisualTrio$Flame`  `VisualTrio$Option`  `VisualTrio$Part`  `VisualTrio$Shape`  `VisualTrio$Sprites`

## `dusk/optics/hooks`  (9)
  `AnchorSparks`  `AspectView`  `BlastDebris`  `FirePalette`  `FlameModel`  `QuietParticles`  `Smoke`  `TotemPop`  `VisualUpdate`

## `dusk/playerhooks`  (3)
  `FireOverlay`  `MinecraftClientAccessor`  `TabRole`

## `dusk/toys`  (6)
  `Stage`  `ToyRenderer`  `ToyRenderer$Preview`  `Toys`  `Toys$Mesh`  `Wardrobe`

## `dusk/wave`  (6)
  `d`  `d$h`  `f`  `i`  `i$f`  `v`

## `dusk/wavehooks`  (4)
  `M1692`  `M1693`  `M1695`  `M1696`

## `dusk/wearhooks`  (6)
  `Keys`  `M1423`  `M1439`  `M1790`  `M1791`  `Steps`

## `org/lwjgl/nanovg`  (51)
  `BNDnodeTheme`  `BNDnodeTheme$Buffer`  `BNDtheme`  `BNDtheme$Buffer`  `BNDwidgetTheme`  `BNDwidgetTheme$Buffer`  `Blendish`  `LibNanoVG`  `NSVGGradient`  `NSVGGradient$Buffer`  `NSVGGradientStop`  `NSVGGradientStop$Buffer`  `NSVGImage`  `NSVGImage$Buffer`  `NSVGPaint`  `NSVGPaint$Buffer`  `NSVGPath`  `NSVGPath$Buffer`  `NSVGShape`  `NSVGShape$Buffer`  `NVGColor`  `NVGColor$Buffer`  `NVGGlyphPosition`  `NVGGlyphPosition$Buffer`  `NVGLUFramebuffer`  `NVGLUFramebuffer$Buffer`  `NVGLUFramebufferBGFX`  `NVGLUFramebufferBGFX$Buffer`  `NVGPaint`  `NVGPaint$Buffer`  `NVGTextRow`  `NVGTextRow$Buffer`  `NanoSVG`  `NanoVG`  `NanoVGBGFX`  `NanoVGBGFX$BGFX`  `NanoVGBGFX$Functions`  `NanoVGGL2`  `NanoVGGL3`  `NanoVGGLConfig`  `NanoVGGLES2`  `NanoVGGLES3`  `OUI`  `UIHandler`  `UIHandler$Container`  `UIHandlerI`  `UIRect`  `UIRect$Buffer`  `UIVec2`  `UIVec2$Buffer`  `package-info`
