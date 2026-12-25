# Mixin injection map

124 mixin classes, 162 injector methods, declared by 12 mixin configs.

| Config | Package | Purpose | Mixins | Injectors |
|---|---|---|---|---|
| `sober-donut.mixins.json` | `dev/sober/mixin` | Sober's own Minecraft hooks: events, chunk/light accessors for base finding, Anubis feature mixins | 22 | 35 |
| `sobercombat.mixins.json` | `dev/sober/combat/mix` | Combat suite hooks | 7 | 9 |
| `sober-player.mixins.json` | `dusk/playerhooks` | Player tools (fire overlay, tab role) | 3 | 4 |
| `sober-cameras.mixins.json` | `dusk/camhooks` | Camera / freelook / input hooks | 5 | 8 |
| `sober-wear.mixins.json` | `dusk/wearhooks` | Cosmetics and keybind/step hooks | 6 | 6 |
| `sober-light.mixins.json` | `dusk/lighthooks` | Light finder + fullbright hooks | 8 | 9 |
| `sober-wave.mixins.json` | `dusk/wavehooks` | Shockwave module hooks | 4 | 5 |
| `sober-air.mixins.json` | `dusk/airhooks` | Atmosphere / weather / sky hooks | 5 | 8 |
| `sober-optics.mixins.json` | `dusk/optics/hooks` | Visual particle/model hooks | 9 | 6 |
| `soberwidgets.mixins.json` | `dusk/cord/input` | HUD widgets, clear-view, field kit signals | 12 | 16 |
| `pearl-impact.mixins.json` | `dusk/impact` | Ender pearl trajectory/impact visuals | 3 | 4 |
| `dusk.mixins.json` | `dusk/mix` | Dusk visuals: glint, sky, clouds, outfits, plates | 13 | 17 |

## Injector vocabulary used here

| Annotation | Count | What it does |
|---|---|---|
| `@Inject` | 100 | run code at HEAD/TAIL/RETURN or an @At point |
| `@Accessor` | 25 | expose a private field (getter/setter) |
| `@ModifyReturnValue` | 11 | transform the returned value |
| `@Invoker` | 6 | expose a private method |
| `@ModifyVariable` | 6 | rewrite a local variable |
| `@ModifyArg` | 6 | change one argument of a call |
| `@Shadow` | 6 | declare an existing member to reference it |
| `@Redirect` | 1 | replace a call target |
| `@ModifyArgs` | 1 | change all arguments of a call |


## `sober-donut.mixins.json` → package `dev/sober/mixin`

| Mixin | Targets | Injectors |
|---|---|---|
| `BlockCollisionAccessor` | class_4970 → Block | `@Accessor` sober$elytraFlyHasCollision |
| `ChunkGeneratorAccessor` | class_2794 → ChunkGenerator | `@Accessor` sober$indexedFeatures |
| `ChunkLightProviderAccessor` | class_3558 → ChunkLightProvider | `@Accessor` sober$getLightStorage |
| `ChunkToNibbleArrayMapAccessor` | class_3556 → ChunkToNibbleArrayMap | `@Accessor` sober$getArrays |
| `ClientPlayerEntityMixin` | class_746 → ClientPlayerEntity | `@Inject` method_6007 @  HEAD |
| `ClientPlayerStateAccessor` | class_746 → ClientPlayerEntity | `@Accessor` sober$wasSprinting<br>`@Accessor` sober$lastSentInput |
| `ClientWorldAccessor` | class_638 → ClientWorld | `@Accessor` sober$atmosphereSkyFlash<br>`@Accessor` sober$blockStatePredictionHandler |
| `DialogScreenAccessor` | class_11473 → DialogScreen | `@Accessor` sober$dialog |
| `EntityMixin` | class_1297 → Entity | `@Inject` method_5784 @  HEAD |
| `GameRendererAccessor` | class_757 → GameRenderer | `@Invoker` sober$getFov<br>`@Accessor` sober$getFogRenderer<br>`@Invoker` sober$shouldRenderBlockOutline<br>`@Accessor` sober$getGuiRenderer |
| `HudEventsMixin` | class_329 → InGameHud | `@Inject` method_1753 @  TAIL |
| `InGameHudMixin` | class_329 → InGameHud | `@Inject` method_1757(Lnet/minecraft/class_332;Lnet/minecraft/class_266;)V @  HEAD |
| `InteractionManagerAccessor` | class_636 → ClientPlayerInteractionManager | `@Invoker` sober$elytraFlySyncSelected<br>`@Accessor` sober$breakingProgress<br>`@Accessor` sober$setBreakingProgress<br>`@Accessor` sober$setBreakingCooldown<br>`@Accessor` sober$breakingPos<br>`@Accessor` sober$breaking |
| `KeyboardInputMixin` | class_743 → KeyboardInput | `@Inject` method_3129 @  TAIL |
| `LightStorageAccessor` | class_3560 → LightStorage | `@Accessor` sober$getStorage |
| `MouseEventsMixin` | class_312 → Mouse | `@Inject` method_1601 @  HEAD |
| `NameProtectMixin` | class_5223 → TextRenderer | `@ModifyVariable` *(Ljava/lang/String;ILnet/minecraft/class_2583;Lnet/minecraft/class_2583;Lnet/minecraft/class_5224;)Z/method_27479(Ljava/lang/String;Lnet/minecraft/class_2583;Lnet/minecraft/class_5224;)Z @ HEAD ordinal=0 |
| `PlayerListHudAccessor` | class_355 → PlayerListHud | `@Accessor` sober$getHeader<br>`@Accessor` sober$getFooter |
| `PortedBlockUpdateMixin` | class_638 → ClientWorld | `@Inject` method_41928 @  HEAD |
| `PortedLightFeedMixin` | class_634 → ClientPlayNetworkHandler | `@Inject` method_11143 @  HEAD |
| `TickEventsMixin` | class_310 → MinecraftClient | `@Inject` method_1574 @  HEAD<br>`@Inject` method_1574 @  RETURN |
| `WorldEventsMixin` | class_761 → ServerWorld | `@ModifyArg` method_22710 @ INVOKE Lnet/minecraft/class_863;method_23099(Lnet/minecraft/class_4604;DDDF)V<br>`@Inject` method_22710 @  TAIL |

## `sobercombat.mixins.json` → package `dev/sober/combat/mix`

| Mixin | Targets | Injectors |
|---|---|---|
| `Controls` | class_310 → MinecraftClient | `@Inject` method_1536 @  HEAD<br>`@Inject` method_1583 @  HEAD<br>`@Inject` method_1590 @  HEAD |
| `Crystals` | class_636 → ClientPlayerInteractionManager | `@Inject` method_2918 @  TAIL |
| `SlotAccess` | class_465 → Screen | `@Accessor` sober$focusedSlot |
| `Standing` | class_1309 → LivingEntity | `@Inject` method_55694 @  HEAD |
| `Sync` | class_636 → ClientPlayerInteractionManager | `@Invoker` sober$sync |
| `Targeting` | class_1297 → Entity | `@Inject` method_5871 @  HEAD |
| `Totems` | class_634 → ClientPlayNetworkHandler | `@Inject` method_11148 @  TAIL |

## `sober-player.mixins.json` → package `dusk/playerhooks`

| Mixin | Targets | Injectors |
|---|---|---|
| `FireOverlay` | class_4603 → GameOverlayRenderer | `@ModifyArg` method_23070 @ INVOKE Lnet/minecraft/class_4587;method_46416(FFF)V |
| `MinecraftClientAccessor` | class_310 → MinecraftClient | `@Accessor` sober$getItemUseCooldown<br>`@Accessor` sober$setItemUseCooldown |
| `TabRole` | class_355 → PlayerListHud | `@Inject` method_1918 @  RETURN |

## `sober-cameras.mixins.json` → package `dusk/camhooks`

| Mixin | Targets | Injectors |
|---|---|---|
| `CameraMixin` | class_4184 → Camera | `@Shadow` method_19325<br>`@Shadow` method_19322<br>`@Shadow` method_19324<br>`@Shadow` method_19318<br>`@Inject` method_19321 @  TAIL |
| `EntityLookMixin` | class_1297 → Entity | `@Inject` method_5872 @  HEAD |
| `GameRendererMixin` | class_757 → GameRenderer | — |
| `KeyboardInputMixin` | class_743 → KeyboardInput | `@Inject` method_3129 @  TAIL |
| `MouseMixin` | class_312 → Mouse | `@Inject` method_1598 @  HEAD |

## `sober-wear.mixins.json` → package `dusk/wearhooks`

| Mixin | Targets | Injectors |
|---|---|---|
| `Keys` | class_309 → Keyboard | `@Inject` method_1466 @  HEAD |
| `M1423` | class_1007 → HeldItemRenderer/similar | `@Inject` <init> @  TAIL |
| `M1439` | class_922 → ItemRenderer/similar | `@Invoker` soberWear$addLayer |
| `M1790` | class_979 → HeldItemRenderer | `@Inject` method_17161(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10034;FF)V @  HEAD |
| `M1791` | class_1007 → HeldItemRenderer/similar | `@Inject` <init> @  TAIL |
| `Steps` | class_591 → PlayerEntity/similar | `@Inject` method_62110(Lnet/minecraft/class_10055;)V @  TAIL |

## `sober-light.mixins.json` → package `dusk/lighthooks`

| Mixin | Targets | Injectors |
|---|---|---|
| `Hit` | class_634 → ClientPlayNetworkHandler | `@Inject` method_49034 @  TAIL |
| `M1605` | class_630 → PlayerListEntry | `@Accessor` soberGlow$cubes<br>`@Accessor` soberGlow$children |
| `M1670` | class_898 → EntityRenderer | `@Inject` method_72977 @  RETURN |
| `M1671` | class_757 → GameRenderer | `@Inject` method_3188 @  INVOKE Lnet/minecraft/class_4603;method_23067(ZFLnet/minecraft/class_11659;)V |
| `M1672` | class_759 | — |
| `M1673` | class_761 → ServerWorld | `@Inject` method_22710 @  HEAD<br>`@Inject` method_22710 @  RETURN |
| `M1674` | class_4618 → ChunkRenderer/similar | `@Inject` method_73477 @  HEAD |
| `M1677` | class_1921 → LightBlockEntity | `@Accessor` soberGlow$setup |

## `sober-wave.mixins.json` → package `dusk/wavehooks`

| Mixin | Targets | Injectors |
|---|---|---|
| `M1692` | class_1297 → Entity | `@Inject` method_5623 @  INVOKE Lnet/minecraft/class_2248;method_9554(Lnet/minecraft/class_1937;Lnet/minecraft/class_2680;Lnet/minecraft/class_2338;Lnet/minecraft/class_1297;D)V<br>`@Inject` method_51297 @  HEAD |
| `M1693` | class_757 → GameRenderer | `@Inject` method_3188 @  INVOKE Lnet/minecraft/class_761;method_22710(Lnet/minecraft/class_9922;Lnet/minecraft/class_9779;ZLnet/minecraft/class_4184;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V shift=At$Shift.AFTER |
| `M1695` | class_761 → ServerWorld | `@Inject` method_22710 @  HEAD |
| `M1696` | class_634 → ClientPlayNetworkHandler | `@Inject` method_11124 @  TAIL |

## `sober-air.mixins.json` → package `dusk/airhooks`

| Mixin | Targets | Injectors |
|---|---|---|
| `FreshBlock` | class_638 → ClientWorld | `@Inject` method_8413 @  HEAD |
| `M1786` | class_9976 → WeatherRenderer/similar | `@Inject` method_62315 @  HEAD<br>`@Inject` method_62319 @  HEAD |
| `M1787` | class_757 → GameRenderer | `@Inject` method_3188 @  INVOKE Lnet/minecraft/class_761;method_22710(Lnet/minecraft/class_9922;Lnet/minecraft/class_9779;ZLnet/minecraft/class_4184;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V shift=At$Shift.AFTER |
| `M1788` | class_761 → ServerWorld | `@Inject` method_22710 @  HEAD<br>`@Inject` method_62201 @  HEAD<br>`@Inject` method_62201 @  TAIL |
| `SnowBlast` | class_634 → ClientPlayNetworkHandler | `@Inject` method_11124(Lnet/minecraft/class_2664;)V @  TAIL |

## `sober-optics.mixins.json` → package `dusk/optics/hooks`

| Mixin | Targets | Injectors |
|---|---|---|
| `AnchorSparks` | class_4969 | — |
| `AspectView` | class_757 → GameRenderer | — |
| `BlastDebris` | class_638 → ClientWorld | `@Inject` method_73228 @  HEAD |
| `FirePalette` | class_324 → SpriteAtlasSource | `@Inject` method_1689 @  RETURN |
| `FlameModel` | class_773 → EntityRenderer | `@ModifyReturnValue` method_3335 @  RETURN |
| `QuietParticles` | class_702 → ParticleManager | `@Inject` method_3056 @  HEAD |
| `Smoke` | class_4770 | — |
| `TotemPop` | class_4603 → GameOverlayRenderer | `@ModifyArgs` method_70939 @  INVOKE Lnet/minecraft/class_4587;method_22905(FFF)V |
| `VisualUpdate` | class_310 → MinecraftClient | `@Inject` method_1574 @  TAIL |

## `soberwidgets.mixins.json` → package `dusk/cord/input`

| Mixin | Targets | Injectors |
|---|---|---|
| `ChatEditor` | class_408 → ChatScreen | `@Inject` method_25394 @  TAIL<br>`@Inject` method_25402 @  HEAD<br>`@Inject` method_25401 @  HEAD |
| `ClearFog` | class_758 → World | `@Inject` method_71652 @  RETURN |
| `ClearOverlay` | class_4603 → GameOverlayRenderer | `@Inject` method_23069 @  HEAD<br>`@Inject` method_23070 @  HEAD |
| `ClearRain` | class_9976 → WeatherRenderer/similar | `@Inject` method_62320 @  HEAD<br>`@Inject` method_62319 @  HEAD |
| `FieldSignals` | class_638 → ClientWorld | `@Inject` method_16109 @  HEAD |
| `FieldUpdates` | class_634 → ClientPlayNetworkHandler | `@Inject` method_11094 @  RETURN |
| `GlassAccess` | class_332 → DrawContext | `@Invoker` sober$glass |
| `HudClock` | class_634 → ClientPlayNetworkHandler | `@Inject` method_11079 @  RETURN |
| `KeyboardHook` | class_309 → Keyboard | `@Inject` method_1466 @  HEAD |
| `MouseHook` | class_312 → Mouse | `@Inject` method_1601 @  HEAD |
| `PearlHook` | class_1776 → EnderPearlItem | `@Inject` method_7836 @  RETURN |
| `ToyHook` | class_922 → ItemRenderer/similar | `@Inject` method_4054(Lnet/minecraft/class_10042;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V @  HEAD |

## `pearl-impact.mixins.json` → package `dusk/impact`

| Mixin | Targets | Injectors |
|---|---|---|
| `Light` | class_765 → LivingEntity | `@ModifyArg` method_3313 @ INVOKE Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder;<br>`@ModifyArg` method_3313 @ INVOKE Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder; |
| `PearlGone` | class_638 → ClientWorld | `@Inject` method_2945 @  HEAD |
| `PearlHit` | class_1684 → ThrownEntity | `@Inject` method_7488 @  HEAD |

## `dusk.mixins.json` → package `dusk/mix`

| Mixin | Targets | Injectors |
|---|---|---|
| `CloudHook` | class_315 → GameOptions | `@Inject` method_1632 @  HEAD |
| `FinishTexture` | class_12247 → ItemRenderer/similar | `@ModifyArg` method_75926 @ INVOKE Lnet/minecraft/class_1060;method_4619(Lnet/minecraft/class_2960;)Lnet/minecraft/class_1044; |
| `GlintDraw` | class_11228 → GlintProgram/similar | `@Inject` method_70889 @  HEAD<br>`@Inject` method_70889 @  RETURN |
| `GlintQueue` | class_11246 → GlintQueue/similar | `@Inject` method_70920 @  HEAD |
| `Items` | class_10442 → Items/similar | `@ModifyVariable` method_65596 @ STORE ordinal=0 |
| `LocalProfile` | class_640 → PlayerList | `@Inject` method_52810 @  RETURN |
| `Outfit` | class_742 | `@Inject` method_52814 @  RETURN |
| `PlateEntity` | class_897 → PlayerEntity | `@Inject` method_62425 @  RETURN |
| `PlateHud` | class_329 → InGameHud | `@Inject` method_1753 @  TAIL |
| `Shine` | class_1799 → ItemStack | `@Inject` method_7958 @  HEAD |
| `SkyHook` | class_9975 → SkyRenderer/similar | `@ModifyVariable` method_62302 @ HEAD ordinal=0<br>`@Inject` method_62302 @  HEAD<br>`@Inject` method_62306/method_62307 @  HEAD<br>`@Inject` close @  HEAD |
| `Speed` | class_12250 | `@Redirect` method_76031 @ INVOKE Ljava/lang/Double;doubleValue()D |
| `Strength` | class_757 → GameRenderer | `@ModifyArg` method_3192 @ INVOKE Lnet/minecraft/class_11284;method_71116(IIDJLnet/minecraft/class_9779;ILnet/minecraft/class_4184;Z)V |
