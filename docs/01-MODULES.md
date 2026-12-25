# Module registry — every module in the client

Auto-reconstructed from bytecode: `tools/registry.py` simulates the operand stack of every
`Module` subclass constructor to recover the exact `super(id, name, description, category)`
arguments, and `tools/settings.py` does the same for every `*Setting` constructor.

**106 module classes recovered.**

| Category | Count |
|---|---|
| COMBAT | 22 |
| MOVEMENT | 24 |
| BASE_FINDING | 8 |
| DONUT | 16 |
| DONUT_MACROS | 1 |
| VISUALS | 12 |
| CLIENT | 11 |
| CONFIG | 1 |
| EMODES | 1 |
| None | 10 |


---

## Category: `COMBAT`  (22 modules)


### Aim Assist

| | |
|---|---|
| Class | `dev/sober/combat/AimAssistModule` |
| Extends | `SoberModule` |
| Description | Track a nearby player with separate yaw and pitch speeds |
| Settings | 0 |
| Methods | 6 · 230 lines of bytecode |
| Minecraft hooks | `class_1657`, `class_1802`, `class_239`, `class_3532`, `class_3959`, `class_3966` |

Methods: `angleDistance`, `anglesTo`, `clearRay`, `findTarget`, `interpolateAngle`, `visible`


### Anchor Macro

| | |
|---|---|
| Class | `dev/sober/combat/AnchorMacroModule` |
| Extends | `SoberModule` |
| Description | Charge and use a targeted anchor while holding use |
| Settings | 0 |
| Methods | 3 · 166 lines of bytecode |
| Minecraft hooks | `class_1268`, `class_1802`, `class_1819`, `class_2246`, `class_3965`, `class_4969`, `class_9334` |

Methods: `charge`, `detonate`, `interact`


### Auto Crystal

| | |
|---|---|
| Class | `dev/sober/combat/AutoCrystalModule` |
| Extends | `SoberModule` |
| Description | Place or break crystals under the crosshair |
| Settings | 0 |
| Methods | 6 · 224 lines of bytecode |
| Minecraft hooks | `class_1268`, `class_1511`, `class_1621`, `class_1802`, `class_2246`, `class_238`, `class_239`, `class_3965`, `class_3966` |

Methods: `breakCrystal`, `crystalBase`, `nearbyPlayerDied`, `placeCrystal`, `placeable`, `resetCooldowns`


### Auto Double Hand

| | |
|---|---|
| Class | `dev/sober/combat/AutoDoubleHandModule` |
| Extends | `SoberModule` |
| Description | Select a hotbar totem when a chosen condition triggers |
| Settings | 0 |
| Methods | 0 · 104 lines of bytecode |
| Minecraft hooks | `class_1802` |


### Auto Hit Crystal

| | |
|---|---|
| Class | `dev/sober/combat/AutoHitCrystalModule` |
| Extends | `SoberModule` |
| Description | Switch from a weapon to obsidian and crystals |
| Settings | 0 |
| Methods | 2 · 223 lines of bytecode |
| Minecraft hooks | `class_1268`, `class_1542`, `class_1802`, `class_2246`, `class_238`, `class_239`, `class_3489`, `class_3965`, `class_4969` |

Methods: `clearAbove`, `reset`


### Auto Inventory Totem

| | |
|---|---|
| Class | `dev/sober/combat/AutoInvTotemModule` |
| Extends | `SoberModule` |
| Description | Refill offhand and hotbar from the inventory screen |
| Settings | 0 |
| Methods | 1 · 229 lines of bytecode |
| Minecraft hooks | `class_1713`, `class_1723`, `class_1802`, `class_490` |

Methods: `randomTotemSlot`


### Auto Jump Reset

| | |
|---|---|
| Class | `dev/sober/combat/AutoJumpResetModule` |
| Extends | `SoberModule` |
| Description | Time jumps after combat hits |
| Settings | 0 |
| Methods | 0 · 75 lines of bytecode |
| Minecraft hooks | `class_1657`, `class_465` |


### Auto Totem

| | |
|---|---|
| Class | `dev/sober/combat/AutoTotemModule` |
| Extends | `SoberModule` |
| Description | Move an inventory totem to the offhand |
| Settings | 0 |
| Methods | 1 · 143 lines of bytecode |
| Minecraft hooks | `class_1713`, `class_1802` |

Methods: `equipTotem`


### Crystal Optimizer

| | |
|---|---|
| Class | `dev/sober/combat/CrystalOptimizerModule` |
| Extends | `SoberModule` |
| Description | Remove struck crystals locally |
| Settings | 0 |
| Methods | 0 · 64 lines of bytecode |
| Minecraft hooks | `class_1297`, `class_1511`, `class_3966` |


### Double Anchor

| | |
|---|---|
| Class | `dev/sober/combat/DoubleAnchorModule` |
| Extends | `SoberModule` |
| Description | Run a two-anchor placement sequence |
| Settings | 0 |
| Methods | 2 · 154 lines of bytecode |
| Minecraft hooks | `class_1268`, `class_1802`, `class_2246`, `class_3965` |

Methods: `hasMaterials`, `interact`


### Elytra Swap (Combat)

| | |
|---|---|
| Class | `dev/sober/combat/ElytraSwapModule` |
| Extends | `SoberModule` |
| Description | Switch between wings and chest armor |
| Settings | 0 |
| Methods | 2 · 184 lines of bytecode |
| Minecraft hooks | `class_1268`, `class_1304`, `class_1713`, `class_1802` |

Methods: `chestArmor`, `reset`


### Hit Box

| | |
|---|---|
| Class | `dev/sober/combat/HitBoxModule` |
| Extends | `SoberModule` |
| Description | Adjust player targeting margins |
| Settings | 0 |
| Methods | 0 · 73 lines of bytecode |
| Minecraft hooks | `class_1657` |


### Hover Totem

| | |
|---|---|
| Class | `dev/sober/combat/HoverTotemModule` |
| Extends | `SoberModule` |
| Description | Equip a hovered inventory totem |
| Settings | 0 |
| Methods | 1 · 122 lines of bytecode |
| Minecraft hooks | `class_1713`, `class_1723`, `class_1802`, `class_490` |

Methods: `resetDelay`


### Mace Bomber

| | |
|---|---|
| Class | `dev/sober/combat/MaceBomberModule` |
| Extends | `SoberModule` |
| Description | Track a target in flight and switch for a mace strike |
| Settings | 0 |
| Methods | 12 · 369 lines of bytecode |
| Minecraft hooks | `class_1268`, `class_1304`, `class_1657`, `class_1802`, `class_243`, `class_304`, `class_3532`, `class_3675` |

Methods: `aim`, `circle`, `eligible`, `findTarget`, `horizontalDistance`, `idle`, `reset`, `selectMace`, `strike`, `swapToChestArmor`, `trackTarget`, `transition`


### Mace Swap

| | |
|---|---|
| Class | `dev/sober/combat/MaceSwapModule` |
| Extends | `SoberModule` |
| Description | Equip a mace during a falling attack |
| Settings | 0 |
| Methods | 1 · 151 lines of bytecode |
| Minecraft hooks | `class_1802`, `class_1893`, `class_3489` |

Methods: `reset`


### No Hit Delay

| | |
|---|---|
| Class | `dev/sober/combat/NoHitDelayModule` |
| Extends | `SoberModule` |
| Description | Filter missed attacks and block swings |
| Settings | 0 |
| Methods | 2 · 118 lines of bytecode |
| Minecraft hooks | `class_1802`, `class_239`, `class_3965` |

Methods: `cancelBlockAction`, `matchesItem`


### Shield Breaker

| | |
|---|---|
| Class | `dev/sober/combat/ShieldBreakerModule` |
| Extends | `SoberModule` |
| Description | Switch to an axe against a blocking player |
| Settings | 0 |
| Methods | 2 · 157 lines of bytecode |
| Minecraft hooks | `class_1268`, `class_1657`, `class_1743`, `class_243` |

Methods: `behindShield`, `reset`


### Spear Swap

| | |
|---|---|
| Class | `dev/sober/combat/SpearSwapModule` |
| Extends | `SoberModule` |
| Description | Switch to a spear for an attack |
| Settings | 0 |
| Methods | 3 · 214 lines of bytecode |
| Minecraft hooks | `class_1792`, `class_1802`, `class_1893`, `class_3489` |

Methods: `holdingSpear`, `reset`, `selectEnchanted`


### Static Hit Boxes

| | |
|---|---|
| Class | `dev/sober/combat/StaticHitBoxesModule` |
| Extends | `SoberModule` |
| Description | Keep other players at standing dimensions |
| Settings | 0 |
| Methods | 0 · 57 lines of bytecode |


### Totem Offhand

| | |
|---|---|
| Class | `dev/sober/combat/TotemOffhandModule` |
| Extends | `SoberModule` |
| Description | Switch to a hotbar totem and equip it offhand |
| Settings | 0 |
| Methods | 1 · 140 lines of bytecode |
| Minecraft hooks | `class_1802`, `class_2338`, `class_2350`, `class_2846` |

Methods: `reset`


### Trigger Bot

| | |
|---|---|
| Class | `dev/sober/combat/TriggerBotModule` |
| Extends | `SoberModule` |
| Description | Attack a valid target under the crosshair |
| Settings | 0 |
| Methods | 3 · 187 lines of bytecode |
| Minecraft hooks | `class_1268`, `class_1642`, `class_1657`, `class_1802`, `class_1819`, `class_2246`, `class_243`, `class_3966`, `class_9334` |

Methods: `behindShield`, `foodOrShield`, `mousePressed`


### Fast Use

| | |
|---|---|
| Class | `dev/sober/modules/FastUse` |
| Extends | `Module` |
| Description | Removes the delay between placing blocks and throwing items while you hold right click. |
| Settings | 1 |
| Methods | 0 · 31 lines of bytecode |
| Minecraft hooks | `class_1802` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Mode | enum |  | All places and throws every item as fast as possible. Xp Bottles only speeds up throwing experience bottles. |


---

## Category: `MOVEMENT`  (24 modules)


### Auto Jump

| | |
|---|---|
| Class | `dev/sober/modules/AutoJump` |
| Module id | `auto-jump` |
| Extends | `BusModule` |
| Description | Automatically jumps. |
| Settings | 3 |
| Methods | 2 · 79 lines of bytecode |
| Events | `TickEvent` |
| Minecraft hooks | `class_310` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Jump | mode | 1  ·  LowHop |  |
| Walking | mode | 2  ·  Always |  |
| velocity-height | float | 0.25  ·  Velocity Height |  |

Methods: `onPreTick`, `shouldJump`


### Auto Walk

| | |
|---|---|
| Class | `dev/sober/modules/AutoWalk` |
| Module id | `auto-walk` |
| Extends | `BusModule` |
| Description | Automatically walks forward. |
| Settings | 4 |
| Methods | 10 · 226 lines of bytecode |
| Events | `KeyInputEvent`, `MouseInputEvent`, `PlayerMoveEvent`, `TickEvent` |
| Minecraft hooks | `class_11908`, `class_11909`, `class_11910`, `class_310`, `class_3675`, `class_4076` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Left | mode | 3  ·  Right |  |
| Disable On Input | bool | **off** |  |
| Disable On Y Change | bool | **off** |  |
| No Unloaded Chunks | bool | **on** |  |

Methods: `isFreecamActive`, `isPhysicallyHeld`, `keyFor`, `onKey`, `onMouseButton`, `onMovementInput`, `onPlayerMove`, `onPreTick`, `releaseKeys`, `restore`


### Boat Noclip

| | |
|---|---|
| Class | `dev/sober/modules/BoatNoclip` |
| Module id | `boat-noclip` |
| Extends | `BusModule` |
| Description | Fly your boat through blocks and entities. |
| Settings | 4 |
| Methods | 3 · 143 lines of bytecode |
| Events | `TickEvent` |
| Minecraft hooks | `class_1297`, `class_2338`, `class_243`, `class_310`, `class_3532`, `class_3726` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Speed | float | 10  (max 50) |  |
| Speed Inside Blocks | float | 5  (max 50) |  |
| Vertical Speed | float | 6  (max 20) |  |
| fall-speed | float | 10  ·  Fall Speed |  |

Methods: `isInsideBlock`, `onPreTick`, `releaseBoat`


### Boatfly

| | |
|---|---|
| Class | `dev/sober/modules/Boatfly` |
| Extends | `Module` |
| Description | Fly with a boat. WASD moves, hold the sprint key (Ctrl) and look up or down to change height, jump (Space) gets you out. All keys can be changed in the settings. Servers that do not allow flying can kick you after a few seconds in the air. |
| Settings | 13 |
| Methods | 7 · 263 lines of bytecode |
| Minecraft hooks | `class_10255`, `class_1313`, `class_243` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Speed | int | 20  (1–100) | Horizontal flying speed, in blocks per second. |
| Vertical Speed | int | 10  (1–60) | How fast you rise or sink with the height key, the up key or the down key, in blocks per second. |
| Phase | bool | **off** | Flies through blocks with the boat. Only works on servers that do not check vehicle movement, otherwise the boat gets pulled back. |
| Face Look Direction | bool | **on** | Turns the boat to where you are looking. |
| All Vehicles | bool | **off** | Also flies with horses, pigs, striders and other rideable mobs, not only boats. |
| Forward Key | keybind |  | Flies forward. Click and press a key. Right click resets it to your Minecraft key. |
| Back Key | keybind |  | Flies backwards. Click and press a key. Right click resets it to your Minecraft key. |
| Left Key | keybind |  | Flies to the left. Click and press a key. Right click resets it to your Minecraft key. |
| Right Key | keybind |  | Flies to the right. Click and press a key. Right click resets it to your Minecraft key. |
| Height Key | keybind |  | Hold it and look up to rise or look down to sink. Default is your sprint key (Ctrl). |
| Up Key | keybind |  | Optional key that always rises while held. Right click removes it. |
| Down Key | keybind |  | Optional key that always sinks while held. Right click removes it. |
| Exit Key | keybind |  | Gets you out of the boat. Default is your jump key (Space). |

Methods: `controlling`, `exitPressed`, `horizontal`, `instance`, `move`, `phasing`, `release`


### Click TP

| | |
|---|---|
| Class | `dev/sober/modules/ClickTp` |
| Module id | `click-tp` |
| Extends | `BusModule` |
| Description | Teleports you to the block you click on. |
| Settings | 0 |
| Methods | 2 · 127 lines of bytecode |
| Events | `TickEvent` |
| Minecraft hooks | `class_1268`, `class_1269`, `class_1301`, `class_1675`, `class_1747`, `class_1839`, `class_2350`, `class_238`, `class_239`, `class_243` |

Methods: `onPostTick`, `pickFromCamera`


### Criticals

| | |
|---|---|
| Class | `dev/sober/modules/Criticals` |
| Extends | `Module` |
| Description | Every hit on the ground lands as a critical hit. |
| Settings | 0 |
| Methods | 1 · 35 lines of bytecode |
| Minecraft hooks | `class_1309`, `class_2828` |

Methods: `beforeAttack`


### Elytra Fly

| | |
|---|---|
| Class | `dev/sober/modules/ElytraFly` |
| Module id | `elytra-fly` |
| Extends | `BusModule` |
| Description | Gives you more control over your elytra. |
| Settings | 35 |
| Methods | 13 · 716 lines of bytecode |
| Events | `PacketReceiveNettyEvent`, `PacketSendEvent`, `PlayerMoveEvent`, `TickEvent` |
| Minecraft hooks | `class_1304`, `class_1802`, `class_239`, `class_243`, `class_2708`, `class_2848`, `class_310`, `class_3532`, `class_3959`, `class_9334` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Pitch40 | mode | 2  ·  Bounce |  |
| Auto Take Off | bool | **off** |  |
| fall-multiplier | float | 0.01  ·  Fall Multiplier |  |
| horizontal-speed | float | 10  ·  Horizontal Speed |  |
| vertical-speed | float | 10  ·  Vertical Speed |  |
| Acceleration | bool | **off** |  |
| Acceleration Step | float | 0.1  (max 5) |  |
| acceleration-start | float | 10  ·  Acceleration Start |  |
| Stop In Water | bool | **on** |  |
| No Unloaded Chunks | bool | **on** |  |
| Auto Hover | bool | **off** |  |
| No Crash | bool | **off** |  |
| Crash Look Ahead | float | 5  (max 15) |  |
| Pitch40 Lower Bounds | float | 180  (-128–360) |  |
| Pitch40 Upper Bounds | float | 220  (-128–360) |  |
| Pitch40 Rotate Speed Up | float | 5.45  (max 20) |  |
| Pitch40 Rotate Speed Down | float | 0.9  (max 0.5) |  |
| Auto Jump | bool | **on** |  |
| Simple | mode | 2  ·  None |  |
| yaw | float | 360  ·  Yaw |  |
| Pitch Lock | bool | **on** |  |
| Pitch | float | 85  (max 90) |  |
| Restart | bool | **on** |  |
| Restart Delay | float | 7  (max 20) |  |
| Sprint Constantly | bool | **on** |  |
| Manual Takeoff | bool | **off** |  |
| Elytra Replace | bool | **off** |  |
| replace-durability | float | 431  ·  Replace Durability |  |
| Never | mode | 2  ·  WaitForGround |  |
| Replenish Fireworks | bool | **off** |  |
| Replenish Slot | float | 9  (max 9) |  |
| Auto Pilot | bool | **off** |  |
| Use Fireworks | bool | **off** |  |
| Firework Delay | float | 8  (max 20) |  |
| Minimum Height | float | 120  (-128–260) |  |

Methods: `cancelGroundListener`, `captureMoveAliasing`, `createMode`, `enableGroundListener`, `isFreecamActive`, `onModeChanged`, `onPacketReceive`, `onPacketSend`, `onPlayerMove`, `onPostTick`, `onPreTick`, `setMovement`, `steerableMode`


### Elytra Swap

| | |
|---|---|
| Class | `dev/sober/modules/ElytraSwap` |
| Module id | `elytra-swap` |
| Extends | `BusModule` |
| Description | Swaps between your chestplate and elytra with one key. |
| Settings | 3 |
| Methods | 20 · 423 lines of bytecode |
| Events | `KeyInputEvent`, `MouseInputEvent`, `TickEvent` |
| Minecraft hooks | `class_10192`, `class_1304`, `class_1309`, `class_1661`, `class_1713`, `class_1890`, `class_2815`, `class_310`, `class_5134`, `class_9285` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Key | keybind | 1 |  |
| Swap Back on Landing | bool | **on** |  |
| Landing Delay | float | 4  (max 20) |  |

Methods: `armorScore`, `busyReason`, `chestplateToEquip`, `clickSafe`, `disarm`, `durabilityLeft`, `equip`, `findBestChestplate`, `findElytra`, `followFlight`, `inventoryReady`, `isBound`, `isChestplate`, `onKey`, `onMouse`, `onPress`, `onTick`, `reset`, `sourceIndices`, `swap`


### Entity Control

| | |
|---|---|
| Class | `dev/sober/modules/EntityControl` |
| Module id | `entity-control` |
| Extends | `BusModule` |
| Description | Lets you control rideable entities without a saddle. |
| Settings | 11 |
| Methods | 4 · 135 lines of bytecode |
| Events | `PacketReceiveNettyEvent` |
| Minecraft hooks | `class_10255`, `class_1299`, `class_2692` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Boats | bool | **on** |  |
| Horses | bool | **on** |  |
| Camels | bool | **on** |  |
| Pigs | bool | **on** |  |
| Striders | bool | **on** |  |
| Nautiluses | bool | **on** |  |
| Happy Ghasts | bool | **on** |  |
| Spoof Saddle | bool | **off** |  |
| Max Jump | bool | **on** |  |
| Lock Yaw | bool | **on** |  |
| Cancel Server Packets | bool | **off** |  |

Methods: `isTarget`, `maxJump`, `onPacketReceive`, `spoofSaddle`


### Entity Speed

| | |
|---|---|
| Class | `dev/sober/modules/EntitySpeed` |
| Module id | `entity-speed` |
| Extends | `BusModule` |
| Description | Makes you go faster horizontally when riding entities. |
| Settings | 3 |
| Methods | 0 · 53 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Horizontal Speed | float | 10  (max 50) |  |
| Only On Ground | bool | **off** |  |
| In Water | bool | **on** |  |


### Fly

| | |
|---|---|
| Class | `dev/sober/modules/Fly` |
| Module id | `fly` |
| Extends | `BusModule` |
| Description | Lets you fly. |
| Settings | 4 |
| Methods | 4 · 196 lines of bytecode |
| Events | `PacketReceiveNettyEvent`, `TickEvent` |
| Minecraft hooks | `class_243`, `class_2696`, `class_310` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Abilities | mode | 1  ·  Velocity |  |
| Speed | float | 0.1  (max 10) |  |
| Vertical Speed Match | bool | **off** |  |
| No Sneak | bool | **off** |  |

Methods: `abilitiesOff`, `isFreecamActive`, `onPacketReceiveNetty`, `onPostTick`


### Fly Speed

| | |
|---|---|
| Class | `dev/sober/modules/FlySpeed` |
| Extends | `Module` |
| Description | Fly faster with an elytra and in creative mode. |
| Settings | 6 |
| Methods | 1 · 98 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Elytra Boost | bool | **on** | Pushes you forward while gliding with an elytra. |
| Elytra Speed | int | 45  (15–150) | Top speed while gliding, in blocks per second. |
| Acceleration | int | 6  (1–30) | How fast you reach the top speed. |
| Hold Forward | bool | **on** | Only boosts while you hold the forward key. |
| Creative Flight | bool | **on** | Faster flying in creative and spectator mode. |
| Creative Speed | int | 250  (100–1000) | Creative flying speed in percent. |

Methods: `restoreFlySpeed`


### Jesus

| | |
|---|---|
| Class | `dev/sober/modules/Jesus` |
| Module id | `jesus` |
| Extends | `BusModule` |
| Description | Walk on liquids and powder snow like Jesus. |
| Settings | 10 |
| Methods | 5 · 327 lines of bytecode |
| Events | `TickEvent` |
| Minecraft hooks | `class_10255`, `class_1294`, `class_2246`, `class_259`, `class_2741`, `class_310`, `class_3612`, `class_4985`, `class_5134` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Powder Snow | bool | **on** |  |
| Solid | mode | 1  ·  Ignore |  |
| Dip If Burning | bool | **on** |  |
| Water Dip On Sneak | bool | **on** |  |
| Water Dip On Fall | bool | **on** |  |
| Water Dip Fall Height | float | 4  (max 255) |  |
| Dip If Resistant | bool | **on** |  |
| Lava Dip On Sneak | bool | **on** |  |
| Lava Dip On Fall | bool | **on** |  |
| Lava Dip Fall Height | float | 4  (max 255) |  |

Methods: `isLavaDangerous`, `lavaShouldBeSolid`, `onPostTick`, `setVelocityY`, `waterShouldBeSolid`


### Kill Aura

| | |
|---|---|
| Class | `dev/sober/modules/KillAura` |
| Extends | `Module` |
| Description | Hits the closest player or mob around you on its own. |
| Settings | 9 |
| Methods | 4 · 158 lines of bytecode |
| Minecraft hooks | `class_1268`, `class_1297`, `class_1309`, `class_1531`, `class_1569`, `class_1657`, `class_243`, `class_2828`, `class_3532` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Range | int | 4  (2–6) | Players and mobs within this many blocks get hit. |
| Charge | int | 100  (10–100) | Hits once your attack is charged this many percent. 100 gives full damage. |
| Players | bool | **on**  ·  Hits players. |  |
| Ignore Friends | bool | **on** | Never hits players on your friend list. |
| Mobs | bool | **on**  ·  Hits hostile mobs. |  |
| Animals | bool | **off** | Hits animals and other peaceful mobs. |
| Through Walls | bool | **off** | Also hits what you cannot see. |
| Rotate | bool | **on** | Turns your view to the target before every hit. |
| Weapons Only | bool | **off** | Only hits while you hold a sword, axe, mace or trident. |

Methods: `closest`, `face`, `find`, `wanted`


### No Fall

| | |
|---|---|
| Class | `dev/sober/modules/NoFall` |
| Extends | `Module` |
| Description | You take no fall damage. |
| Settings | 0 |
| Methods | 0 · 25 lines of bytecode |
| Minecraft hooks | `class_2828` |


### No Jump Delay

| | |
|---|---|
| Class | `dev/sober/modules/NoJumpDelay` |
| Module id | `no-jump-delay` |
| Extends | `BusModule` |
| Description | Removes the delay between jumps. |
| Settings | 2 |
| Methods | 0 · 38 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| cooldown | float | 9  ·  Cooldown |  |
| variance | float | 4  ·  Variance |  |


### Reach

| | |
|---|---|
| Class | `dev/sober/modules/Reach` |
| Extends | `Module` |
| Description | Lets you hit players and reach blocks from further away. |
| Settings | 2 |
| Methods | 3 · 56 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Entity Reach | int | 5  (0–30) | Extra reach for hitting players and mobs, in tenths of a block. |
| Block Reach | int | 5  (0–30) | Extra reach for breaking and placing blocks, in tenths of a block. |

Methods: `active`, `blockExtra`, `entityExtra`


### Sneak

| | |
|---|---|
| Class | `dev/sober/modules/Sneak` |
| Module id | `sneak` |
| Extends | `BusModule` |
| Description | Sneaks for you. |
| Settings | 1 |
| Methods | 1 · 62 lines of bytecode |
| Minecraft hooks | `class_310` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Packet | mode | 1  ·  Vanilla |  |

Methods: `isFlying`


### Speed

| | |
|---|---|
| Class | `dev/sober/modules/Speed` |
| Module id | `speed` |
| Extends | `BusModule` |
| Description | Modifies your movement speed when moving on the ground. |
| Settings | 8 |
| Methods | 5 · 221 lines of bytecode |
| Events | `PacketReceiveNettyEvent`, `TickEvent` |
| Minecraft hooks | `class_2596`, `class_2708`, `class_310`, `class_8042` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Strafe | mode | 1  ·  Vanilla |  |
| Vanilla Speed | float | 5.6  (max 20) |  |
| Strafe Speed | float | 1.6  (max 3) |  |
| Speed Limit | bool | **off** |  |
| Timer | float | 0.01  (max 10) |  |
| In Liquids | bool | **off** |  |
| When Sneaking | bool | **off** |  |
| Only On Ground | bool | **off** |  |

Methods: `createMode`, `isMoving`, `onPacketReceive`, `onPreTick`, `stopSpeed`


### Speed Mine

| | |
|---|---|
| Class | `dev/sober/modules/SpeedMine` |
| Extends | `Module` |
| Description | Mines blocks faster. Servers with an anticheat can flag it, so keep the speed low there. |
| Settings | 5 |
| Methods | 1 · 137 lines of bytecode |
| Minecraft hooks | `class_1293`, `class_1294` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Mode | enum |  | Damage mines every block faster by the speed below. Early Finish breaks the block as soon as it reaches the progress below. Haste gives you a Haste effect that only you can see. |
| Speed | int | 140  (100–300) | How much faster you mine in percent. 100 is normal speed. |
| Finish At | int | 75  (40–100) | Progress in percent at which the block breaks. |
| Haste Level | int | 2  (1–4) | Level of the Haste effect. |
| No Break Delay | bool | **on** | Removes the short pause before you can start on the next block. |

Methods: `removeHaste`


### Spider

| | |
|---|---|
| Class | `dev/sober/modules/Spider` |
| Module id | `spider` |
| Extends | `BusModule` |
| Description | Allows you to climb walls like a spider. |
| Settings | 1 |
| Methods | 1 · 31 lines of bytecode |
| Events | `TickEvent` |
| Minecraft hooks | `class_310` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Climb Speed | float | 0.2  (max 10) |  |

Methods: `onPostTick`


### Sprint

| | |
|---|---|
| Class | `dev/sober/modules/Sprint` |
| Module id | `sprint` |
| Extends | `BusModule` |
| Description | Keeps you sprinting while you move forward, like vanilla Toggle Sprint. |
| Settings | 0 |
| Methods | 1 · 31 lines of bytecode |

Methods: `holding`


### Trident Boost

| | |
|---|---|
| Class | `dev/sober/modules/TridentBoost` |
| Module id | `trident-boost` |
| Extends | `BusModule` |
| Description | Boosts you when using riptide with a trident. |
| Settings | 2 |
| Methods | 2 · 49 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Boost | float | 0.1  (max 10) |  |
| Out Of Water | bool | **on** |  |

Methods: `allowOutOfWater`, `riptideMultiplier`


### Velocity

| | |
|---|---|
| Class | `dev/sober/modules/Velocity` |
| Extends | `Module` |
| Description | Takes away the knockback you get from hits and explosions. |
| Settings | 3 |
| Methods | 3 · 62 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Horizontal | int | 0  (0–100) | How much of the sideways knockback you still take, in percent. |
| Vertical | int | 0  (0–100) | How much of the upward knockback you still take, in percent. |
| Explosions | bool | **on** | Also takes away the push of explosions. |

Methods: `active`, `onExplosion`, `onKnockback`


---

## Category: `BASE_FINDING`  (8 modules)


### Auto Tool

| | |
|---|---|
| Class | `dev/sober/modules/AutoTool` |
| Extends | `Module` |
| Description | Switches to the best tool in your hotbar while mining. |
| Settings | 4 |
| Methods | 2 · 121 lines of bytecode |
| Minecraft hooks | `class_1890`, `class_1893`, `class_239`, `class_3965`, `class_7924` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Switch Back | bool | **on** | Goes back to your old slot when you stop mining. |
| Anti Break | bool | **on** | Never uses tools that are about to break. |
| Min Durability | int | 10  (1–100) | Durability a tool needs to still be used. |
| Prefer Silk Touch | bool | **off** | Takes silk touch tools when they mine just as fast. |

Methods: `restore`, `score`


### Freecam

| | |
|---|---|
| Class | `dev/sober/modules/Freecam` |
| Extends | `Module` |
| Description | Fly the camera freely while your player stays where it is. |
| Settings | 7 |
| Methods | 1 · 226 lines of bytecode |
| Minecraft hooks | `class_10185`, `class_243`, `class_3532`, `class_5498` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Speed | int | 20  (1–200) | Flying speed in blocks per second. Use the mouse wheel to change it while active. |
| Scroll Speed | bool | **on** | Change the speed with the mouse wheel while flying. |
| Fly Where You Look | bool | **off** | Moving forward also goes up or down with your view. |
| Smoothness | int | 0  (0–10) | 0 stops instantly, higher values glide a little. |
| Show All Chunks | bool | **on** | Renders every loaded chunk, also behind walls, so nothing pops in while flying. |
| Sneak | bool | **on** | Your player sneaks while the camera flies around. |
| Show Hands | bool | **on** | Keeps your hands and what you hold, like totems, on screen while the camera flies. |

Methods: `axis`


### Freelook

| | |
|---|---|
| Class | `dev/sober/modules/Freelook` |
| Extends | `Module` |
| Description | Look around your player without turning. The camera goes through walls and zooms with the mouse wheel. |
| Settings | 4 |
| Methods | 4 · 245 lines of bytecode |
| Minecraft hooks | `class_3532`, `class_5498` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Distance | int | 4  (1–50) | Camera distance in blocks. Use the mouse wheel to change it while active. |
| Through Walls | bool | **on** | The camera goes through blocks instead of getting pushed in front of them. |
| Smoothness | int | 6  (0–10) | How smooth the zoom with the mouse wheel feels. |
| Animation | bool | **on** | The camera glides smoothly out of your head when Freelook turns on, and back when it turns off. |

Methods: `easeInOut`, `easeOut`, `exitProgress`, `finishExit`


### Light Finder

| | |
|---|---|
| Class | `dev/sober/modules/LightFinder` |
| Extends | `Module` |
| Description | Finds torches, lanterns and other placed lights underground, through walls, for base finding. |
| Settings | 9 |
| Methods | 3 · 321 lines of bytecode |
| Minecraft hooks | `class_1944`, `class_2338`, `class_2804`, `class_3558`, `class_4076` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Max Y | int | 0  (-64–320) | Only show light below this Y level. |
| Min Light | int | 1  (1–15) | Minimum block light level to show. |
| Range | int | 8  (1–32) | Horizontal range in chunks. |
| Max Blocks | int | 20000  (100–100000) | Limit of rendered blocks to keep the framerate up. |
| Update Interval | int | 20  (1–200) | Ticks between light scans. |
| Show | enum |  | Sources marks each light (torch, lantern, glowstone). Lit Area outlines the space they light up. |
| Shape Mode | enum |  | How the lit area is drawn. |
| Dim Color | color |  | Color for light level 1. |
| Bright Color | color |  | Color for light level 15. |

Methods: `arrays`, `collectStep`, `finish`


### Player ESP

| | |
|---|---|
| Class | `dev/sober/modules/PlayerESP` |
| Extends | `Module` |
| Description | Highlights other players and notifies you when someone shows up. |
| Settings | 9 |
| Methods | 0 · 162 lines of bytecode |
| Minecraft hooks | `class_1657` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Shape Mode | enum |  | How players are drawn. |
| Color | color |  | Color of the player boxes. |
| Distance Color | bool | **on** | Close players turn red, far ones stay in your color. |
| Tracers | bool | **off** | Line from your crosshair to every player. |
| Through Walls | bool | **on** | Boxes are visible through blocks. |
| Invisible Players | bool | **on** | Also shows players with an invisibility effect or potion. |
| Notify | bool | **on** | Notification when a player comes into render distance. |
| Notify Leave | bool | **off** | Notification when a player leaves render distance. |
| Cooldown | int | 30  (0–300) | Seconds before the same player can notify again. |


### Spawner Beam

| | |
|---|---|
| Class | `dev/sober/modules/SpawnerBeam` |
| Extends | `Module` |
| Description | Shoots a beacon like beam into the sky above every mob spawner. |
| Settings | 9 |
| Methods | 3 · 259 lines of bytecode |
| Minecraft hooks | `class_1923`, `class_2246`, `class_2338`, `class_2586`, `class_2636`, `class_2818` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Beam Color | color |  | Color of the beam above spawners. |
| Rainbow | bool | **off** | Rainbow colored beams. |
| Beam Height | int | 120  (10–320) | Height of the beam in blocks. |
| Beam Width | int | 4  (1–10) | Thickness of the beam in tenths of a block. |
| Pulse | bool | **on** | The beam slowly breathes. |
| Outline | bool | **on** | Box around the spawner itself. |
| Through Walls | bool | **on** | Beams are visible through blocks. |
| Tracers | bool | **off** | Line from your crosshair to every spawner. |
| Notify | bool | **on** | Notification when a new spawner is found. |

Methods: `flushAlerts`, `found`, `scan`


### Sus Chunks

| | |
|---|---|
| Class | `dev/sober/modules/SusChunks` |
| Extends | `Module` |
| Description | Finds where players spent hours from how far the amethyst geodes round them grew since the seed made them. |
| Settings | 10 |
| Methods | 14 · 1353 lines of bytecode |
| Minecraft hooks | `class_1923`, `class_2338`, `class_243`, `class_2902`, `class_4076`, `class_5742` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Seed | text | 6608149111735331168 | World seed of the server. |
| Sensitivity | int | 6  (1–10) | Higher marks spots where people spent less time. Amethyst is fully grown after about 3 to 6 hours, so 1 marks only geodes that are surely full; 10 marks half an hour. |
| Mined Geodes | bool | **on** | Also count geodes someone broke amethyst out of (they were right there). |
| Fill Opacity | int | 22  (0–100) | How strong the marked ground is filled in, in percent. |
| Edge Opacity | int | 85  (0–100) | How strong the glowing edge is, in percent. |
| Color | color |  | Color of sus chunks. |
| Show Geodes | bool | **off** | Show every geode in range with how long players have been near it. |
| Marker Y | int | 64  (-64–320) | The height the flat chunk markers sit at. |
| Labels | bool | **off** | Floating text over the markers. Off: just the flat chunk markers. |
| Notifications | bool | **on** | Say in chat when a new sus area is found. |

Methods: `addLights`, `biome`, `build`, `flag`, `hours`, `needed`, `place`, `readSection`, `renderHud`, `seed`, `silentGeodes`, `sim`, `tag`, `top`


### Cord Finder

| | |
|---|---|
| Class | `dusk/cord/CordFinder` |
| Extends | `Module` |
| Description | Enter X Y Z for each dimension. Blank disables a target. |
| Settings | 10 |
| Methods | 17 · 716 lines of bytecode |
| Minecraft hooks | `class_1268`, `class_1713`, `class_1802`, `class_1937`, `class_243`, `class_2561`, `class_310`, `class_490` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Color | color |  | Beam and guide color |
| Beam | enum | Destination marker |  |
| Path | enum |  | Direct line through terrain |
| Auto Fly | bool | **off** | Cruise at target Y and climb over water. Enable Block Dodge for terrain. |
| Block Dodge | bool | **off** | Steer around terrain during Auto Fly. Water checks stay on. |
| Auto Rockets | bool | **off** | Paced boosts at checkpoints and on slow detours. |
| Boost gap | int | 3  (2–8) | Minimum seconds between rockets |
| Auto Refill | bool | **off** | Swap inventory rockets into the chosen slot when the hotbar runs out |
| Rocket slot | int | 9  (1–9) | Hotbar position, counted from the left |
| Block coordinates, e.g. -120 64 350. Clear to remove. | text |  |  |

Methods: `anchor`, `client`, `destination`, `draw`, `findRocket`, `height`, `line`, `mayRefill`, `parse`, `refillTick`, `resetRoute`, `resetSteering`, `ring`, `save`, `tick`, `tint`, `vertex`


---

## Category: `DONUT`  (16 modules)


### Auction Sniper

| | |
|---|---|
| Class | `dev/sober/modules/AuctionSniper` |
| Extends | `Module` |
| Description | Snipes cheap items from the auction house. |
| Settings | 14 |
| Methods | 13 · 565 lines of bytecode |
| Minecraft hooks | `class_1707`, `class_1713`, `class_1792`, `class_1802`, `class_2960`, `class_7923`, `class_9304`, `class_9334` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Item | item |  | Item to snipe (item id, e.g. elytra). |
| Enchantments | text |  | Enchantments the item must have, comma separated (e.g. mending, unbreaking). |
| Blacklist | text |  | Enchantments the item must not have, comma separated (e.g. binding_curse). |
| Max Price | text | 1k | Maximum price per item, e.g. 500, 1.5k, 2m. |
| Mode | enum |  | Manual keeps refreshing the /ah GUI. Api polls the DonutSMP API and only opens /ah on a hit. |
| Quick Buy | bool | **off** | Shift-click to skip the confirm screen (Donut+ rank). Risky. |
| Refresh Delay | int | 2  (0–100) | Ticks between /ah refreshes. |
| Buy Delay | int | 2  (0–100) | Ticks to wait before clicking a found item. |
| Api Key | text | 1  ·   | Get it with /api in game. |
| Api Refresh Rate | int | 250  (10–5000) | Milliseconds between API requests. |
| Api Notifications | bool | **on** | Show API hits and errors as notifications. |
| Auto Resell | bool | **off** | Puts sniped items back on the auction house. |
| Resell Price | text | 1k | Resell price per item. |
| Webhook Url | text | 1  ·   | Discord webhook that gets a message for every sniped item (empty = off). |

Methods: `enchantmentIds`, `field`, `handleApiResponse`, `handleAuctionList`, `handleConfirm`, `handleResell`, `hasEnchantment`, `matches`, `sendWebhook`, `startPurchase`, `tickApi`, `tickManual`, `trackPurchase`


### Auto Log

| | |
|---|---|
| Class | `dev/sober/modules/AutoLog` |
| Extends | `Module` |
| Description | Leaves the server when a player comes near you or your health gets low. |
| Settings | 1 |
| Methods | 1 · 77 lines of bytecode |
| Minecraft hooks | `class_1657`, `class_2561` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Auto Off | bool | **on** | Turns Auto Log off after it logged you out, so you can join again. |

Methods: `nearest`


### Auto Mine

| | |
|---|---|
| Class | `dev/sober/modules/AutoMine` |
| Extends | `Module` |
| Description | Keeps mining the block you look at, like holding left click, until you turn the module off. Pauses while a menu is open. |
| Settings | 0 |
| Methods | 0 · 29 lines of bytecode |


### Auto Reconnect

| | |
|---|---|
| Class | `dev/sober/modules/AutoReconnect` |
| Extends | `Module` |
| Description | Joins the server again a few seconds after you were kicked or lost the connection. |
| Settings | 1 |
| Methods | 2 · 87 lines of bytecode |
| Minecraft hooks | `class_412`, `class_419`, `class_442`, `class_500`, `class_639` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Delay | int | 5  (1–60) | Seconds to wait before joining again. |

Methods: `skipNext`, `tickAlways`


### Auto Sell

| | |
|---|---|
| Class | `dev/sober/modules/AutoSell` |
| Extends | `Module` |
| Description | Automatically sells the chosen item via /sell or /order. |
| Settings | 5 |
| Methods | 3 · 169 lines of bytecode |
| Minecraft hooks | `class_1707`, `class_1713`, `class_1792`, `class_1799`, `class_1802` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Mode | enum |  | Sell: /sell GUI. Order: deliver to the best paying /order. |
| Item | item |  | Item to sell (item id, e.g. sea_pickle). |
| Order Player | text |  | Only deliver to orders of this player (empty = anyone). |
| Delay | int | 2  (0–20) | Delay in ticks between moving stacks. |
| Quick Deliver | bool | **on** | Move all matching stacks in a single tick. |

Methods: `depositItems`, `openGui`, `pickOrder`


### Auto Shop

| | |
|---|---|
| Class | `dev/sober/modules/AutoShop` |
| Extends | `Module` |
| Description | Automatically buys the chosen item from /shop. |
| Settings | 5 |
| Methods | 3 · 355 lines of bytecode |
| Minecraft hooks | `class_1707`, `class_1713`, `class_1792`, `class_1802`, `class_490` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Item | item |  | Item to buy from /shop (item id, e.g. ender_pearl). |
| Mode | enum |  | Drop: throw the bought items. Order: deliver them to the best paying /order. |
| Amount | int | 36  (1–36) | Stacks of 64 to buy before emptying the inventory. |
| Delay | int | 2  (0–20) | Ticks between actions. |
| Drop Delay | int | 1  (0–20) | Ticks between dropped stacks. |

Methods: `deliverItems`, `dropItems`, `pickOrder`


### Fake Pay

| | |
|---|---|
| Class | `dev/sober/modules/FakePay` |
| Extends | `Module` |
| Description | While it is on, /pay <player> <amount> is not sent to the server and only shows the pay message in your own chat and action bar. /fakepay send and /fakepay receive show a message without paying. Nothing is sent and nobody else sees it. |
| Settings | 6 |
| Methods | 13 · 273 lines of bytecode |
| Minecraft hooks | `class_124`, `class_2172`, `class_2561`, `class_2583`, `class_5251` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Icon | text |  | Text put in front of the player name where %icon% is used, for example a rank. |
| Chat Paid | text | &fYou paid %icon%%player% &a$ %amount% | Chat line after /pay. Use %player%, %amount%, %amount_grouped% and %icon%, & color codes and &#RRGGBB. Empty shows nothing. |
| Action Bar Paid | text | &fYou paid %player% &a$ %amount% | Action bar text after /pay. Empty shows nothing. |
| Chat Received | text | &f%icon%%player% paid you &a$ %amount% | Chat line for /fakepay receive. Empty shows nothing. |
| Action Bar Received | text | &f%player% paid you &a$ %amount% | Action bar text for /fakepay receive. Empty shows nothing. |
| Amounts | text | 100, 1000, 10000, 100000, 1000000 | Amounts suggested when you press Tab in /fakepay, separated by commas. |

Methods: `allowCommand`, `amountList`, `fill`, `flush`, `grouped`, `intercept`, `parse`, `register`, `run`, `show`, `showPaid`, `showReceived`, `status`


### Fake Stats

| | |
|---|---|
| Class | `dev/sober/modules/FakeStats` |
| Extends | `Module` |
| Description | Changes your money, shards, kills, deaths and playtime on the scoreboard. Only you see it. |
| Settings | 6 |
| Methods | 11 · 353 lines of bytecode |
| Minecraft hooks | `class_124`, `class_2561`, `class_2583` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Money | text |  | Money shown on the scoreboard, for example 25.4B. Empty keeps your real money. |
| Shards | text |  | Shards shown on the scoreboard. Empty keeps your real shards. |
| Kills | text |  | Kills shown on the scoreboard. Empty keeps your real kills. |
| Deaths | text |  | Deaths shown on the scoreboard. Empty keeps your real deaths. |
| Playtime | text |  | Playtime shown on the scoreboard, for example 30d 4h. Empty keeps your real playtime. |
| Show Line Numbers | bool | **off** | Writes the line number in front of every scoreboard line, so you know which number to pick below. Turn it off again afterwards. |

Methods: `applyLine`, `applyScore`, `beginSidebar`, `changed`, `firstStyle`, `indexOfWord`, `labelEnd`, `line`, `normalize`, `replace`, `valueStart`


### Gamble

| | |
|---|---|
| Class | `dev/sober/modules/Gamble` |
| Extends | `Module` |
| Description | Ask to open DonutGlint in your browser. |
| Settings | 0 |
| Methods | 0 · 21 lines of bytecode |
| Minecraft hooks | `class_407` |


### Home Reset

| | |
|---|---|
| Class | `dev/sober/modules/HomeReset` |
| Extends | `Module` |
| Description | Deletes a home and sets it again where you stand, with one key press. |
| Settings | 2 |
| Methods | 1 · 60 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Home | text | 1 | Name or number of the home that gets reset. |
| Delay | int | 10  (0–60) | Ticks between /delhome and /sethome. |

Methods: `name`


### Key Homesetter

| | |
|---|---|
| Class | `dev/sober/modules/KeyHomesetter` |
| Extends | `Module` |
| Description | Sets a home where you stand each time you press the key. |
| Settings | 3 |
| Methods | 1 · 62 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Cycle Homes | bool | **off** | Each press sets the next home number, from 1 up to Homes, then starts at 1 again. |
| Homes | int | 3  (1–10) | How many home numbers Cycle Homes goes through. |
| Home | text | 1 | Name or number of the home that gets set. |

Methods: `name`


### Netherite Finder

| | |
|---|---|
| Class | `dev/sober/modules/NetheriteFinder` |
| Module id | `netherite-finder` |
| Extends | `BusModule` |
| Description | Boxes Nether chunk sections hiding ancient debris. |
| Settings | 10 |
| Methods | 5 · 245 lines of bytecode |
| Minecraft hooks | `class_2338`, `class_238`, `class_310` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Near Color | color | -34304 |  |
| Far Color | color | -11688961 |  |
| Fade Distance | float | 192  (32–512) |  |
| Range | float | 512  (64–1024) |  |
| Chunk Tracers | bool | **on** |  |
| Tracer Count | float | 3  (max 8) |  |
| Advanced Finder | bool | **off** |  |
| Show Probes | bool | **on** |  |
| Cubes | mode | 2  ·  Pulses |  |
| Mark Missing From % | float | 60  (30–100) |  |

Methods: `clearPending`, `distanceSq`, `flushNotifications`, `onCandidate`, `onRevealed`


### Relog Method

| | |
|---|---|
| Class | `dev/sober/modules/RelogMethod` |
| Extends | `Module` |
| Description | Logs out when you reach a set height or press your relog key, and joins again right away. |
| Settings | 7 |
| Methods | 3 · 228 lines of bytecode |
| Minecraft hooks | `class_2561`, `class_412`, `class_442`, `class_500`, `class_639` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Mode | enum |  | Height relogs when you pass a Y level. Keybind relogs when you press your relog key. |
| Relog Key | keybind |  | Relogs when you press it. Click and press a key. Right click removes it. |
| Height | int | 0  (-64–320) | Y level that triggers the relog. |
| Trigger | enum |  | Relog when you go below or above the height. |
| Rejoin | bool | **on** | Joins the server again right after the logout. |
| Rejoin Delay | int | 1000  (0–10000) | Milliseconds to wait before joining again. |
| Auto Off | bool | **off** | Turns Relog Method off after one relog. Off keeps it running for the next relog. |

Methods: `past`, `relog`, `tickAlways`


### RTP Method

| | |
|---|---|
| Class | `dev/sober/modules/RtpMethod` |
| Extends | `Module` |
| Description | Runs a random teleport command again and again until you land as close to 0 0 as it gets. |
| Settings | 11 |
| Methods | 10 · 417 lines of bytecode |
| Minecraft hooks | `class_1109`, `class_3417`, `class_3486`, `class_6908` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Command | text | rtp east | Command that gets sent, without the slash. For example rtp east, rtp west or rtp nether. |
| Delay | int | 12  (3–120) | Seconds between two tries. Set it to the rtp cooldown of the server, a cooldown message in chat is detected automatically. |
| Teleport Timeout | int | 20  (5–60) | Seconds to wait for the teleport before trying again. |
| Max Tries | int | 50  (0–500) | Stops after this many tries. 0 means no limit. |
| Mode | enum |  | Smart looks at a few test spots first and then stops at the first spot that is closer to 0 0 than all spots before. It does not have to be perfect, just as close as it gets. Max Distance only stops inside the max distance. |
| Test Tries | int | 5  (1–30) | Spots Smart only looks at to learn how close the rtp usually gets. |
| Square Distance | bool | **off** | Measures the distance like a square (the bigger one of X and Z) instead of a circle around 0 0. |
| No Ocean | bool | **off** | Skips spots in oceans, rivers or water. |
| Notify Tries | bool | **on** | Shows every spot that gets skipped, its distance to 0 0 and the closest spot so far. |
| Sound | bool | **on** | Plays a sound when good coordinates are found. |
| Copy Coords | bool | **off** | Copies the good coordinates to your clipboard. |

Methods: `check`, `distance`, `found`, `limit`, `onMessage`, `reject`, `retry`, `send`, `waitTeleport`, `wet`


### Staff Live

| | |
|---|---|
| Class | `dev/sober/modules/StaffLive` |
| Extends | `Module` |
| Description | Notifies you when Pastagamer08, W1zox_ or Munkerlich goes live on TikTok or YouTube. |
| Settings | 6 |
| Methods | 7 · 326 lines of bytecode |
| Minecraft hooks | `class_124`, `class_2558`, `class_2561`, `class_2568` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Pastagamer08 | bool | **on** | Notifies when Pastagamer08 goes live on TikTok or YouTube. |
| W1zox_ | bool | **on** | Notifies when W1zox_ goes live on YouTube. |
| Munkerlich | bool | **on** | Notifies when Munkerlich goes live on YouTube. |
| Interval | int | 2  (1–15) | Minutes between two checks. |
| Chat Link | bool | **on** | Also writes a clickable link to the stream into your chat. |
| HUD | bool | **on** | Shows who is live as a card in your HUD. Move and resize it in the HUD editor while the chat is open. |

Methods: `announce`, `check`, `poll`, `tiktok`, `tiktokApi`, `tiktokPage`, `youtube`


### Fake Roles

| | |
|---|---|
| Class | `dusk/PlayerTools$Roles` |
| Extends | `Module` |
| Description | Preview a local role beside your name in Tab. |
| Settings | 1 |
| Methods | 0 · 13 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Role | enum |  | Only your own Tab entry changes. |


---

## Category: `DONUT_MACROS`  (1 modules)


### Panic Order/Pay

| | |
|---|---|
| Class | `dev/sober/modules/PanicPay` |
| Module id | `panic-pay` |
| Extends | `BusModule` |
| Description | Sells your whole inventory and armor with /sell, then pays all your money to one player. |
| Settings | 3 |
| Methods | 12 · 545 lines of bytecode |
| Minecraft hooks | `class_1661`, `class_1713`, `class_1735`, `class_1792`, `class_1799`, `class_1935`, `class_310`, `class_465`, `class_7439` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Pay To | text |  |  |
| Sell Armor | bool | **on** |  |
| Sell Offhand | bool | **on** |  |

Methods: `command`, `finish`, `inventoryCounts`, `openSell`, `pay`, `payBalance`, `readBalance`, `run`, `say`, `sellMenuOpen`, `sellRounds`, `takeOff`


---

## Category: `VISUALS`  (12 modules)


### Spotify

| | |
|---|---|
| Class | `dev/sober/modules/sc/ScSpotify` |
| Extends | `ScWidget` |
| Description | Spotify player card. Links to the Spotify app on Windows by itself, no sign in. Open chat to use the buttons. |
| Settings | 12 |
| Methods | 0 · 59 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Album Art | bool | **on** | Shows the cover of the song. |
| Equalizer | bool | **on** | Little moving bars in the corner while music plays. |
| Progress Bar | bool | **on** | Shows the time and a bar you can click to jump in the song. |
| Buttons | bool | **on** | Shuffle, back, play and pause, next and repeat. |
| Volume Bar | bool | **on** | Shows Spotify's own volume next to the buttons. |
| Minecraft Font | bool | **on** | Uses Minecraft's pixel font on the card. |
| Volume Step | int | 5  (1–20) | How much one scroll on the volume bar changes the volume, in percent. |
| Title Color | color |  | Color of the song title. |
| Artist Color | color |  | Color of the artist name and times. |
| Accent Color | color |  | Play button, progress bar, equalizer and active shuffle or repeat. |
| Button Color | color |  | Color of the other buttons and the volume bar. |
| Card Tint | color |  | Color laid over the glass. Turn the alpha up for a solid card. |


### Atmosphere

| | |
|---|---|
| Class | `dusk/Atmosphere` |
| Extends | `Module` |
| Description | Local rain or snowfall with wind and ground effects. |
| Settings | 4 |
| Methods | 6 · 232 lines of bytecode |
| Minecraft hooks | `class_2960` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| ? | int |  |  |
| ? | bool | — |  |
| Precipitation | enum | Select a preset. |  |
| Range | int | 24  (8–40) | Distance in blocks. |

Methods: `flag`, `id`, `load`, `pct`, `register`, `save`


### Fullbright

| | |
|---|---|
| Class | `dusk/Fullbright` |
| Extends | `Module` |
| Description | Brighten dark areas without changing video settings. |
| Settings | 1 |
| Methods | 4 · 88 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Brightness | int | 100  (0–100) | Minimum light level in dark areas. |

Methods: `lift`, `load`, `register`, `save`


### Item Glow

| | |
|---|---|
| Class | `dusk/ItemGlow` |
| Extends | `Module` |
| Description | Light up held items, hands, dropped items and creatures. |
| Settings | 3 |
| Methods | 6 · 188 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Colour | color |  | Base colour for custom glow. |
| ? | enum |  |  |
| ? | bool | — |  |

Methods: `amount`, `choose`, `load`, `option`, `register`, `save`


### Custom Name Tags

| | |
|---|---|
| Class | `dusk/Plates` |
| Extends | `Module` |
| Description | Style names, health and nearby item labels. |
| Settings | 16 |
| Methods | 8 · 536 lines of bytecode |
| Minecraft hooks | `class_11719`, `class_1297`, `class_1309`, `class_1542`, `class_239`, `class_2561`, `class_2583`, `class_2960`, `class_310`, `class_3959` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Style | enum |  | Frosted glass, a solid pill or only the name |
| Faces | bool | **on** | Their face next to the name (mobs get an icon) |
| Health | enum |  | A line along the tag, or hearts as a number |
| Below name | bool | **on** | The line a server shows under names, like a score |
| Your own tag | bool | **on** | See your own tag in third person |
| Named mobs | bool | **on** | Pets and every other mob with a name |
| Dropped items | enum |  | Name and amount above items on the ground |
| Item range | int | 12  (4–128) | How far away loaded item tags show, including through walls |
| Group piles | bool | **on** | Items lying together share one card |
| Size (%) | int | 100  (50–200)  ·   |  |
| Shrink with distance (%) | int | 60  (0–100) | At 0% every tag keeps the same size |
| Background opacity (%) | int | 80  (0–100)  ·   |  |
| Font | enum |  | Sober or Minecraft lettering |
| Team colours | bool | **on** | Names in the colours the server gives them |
| Through walls | enum |  | Players, mobs and dropped items behind blocks; sneaking tags stay hidden |
| Player & mob range | int | 128  (4–512) | Maximum distance for player and mob tags |

Methods: `active`, `add`, `handles`, `load`, `pill`, `preview`, `render`, `save`


### Low Fire

| | |
|---|---|
| Class | `dusk/PlayerTools$Fire` |
| Extends | `Module` |
| Description | Lower the fire overlay without changing fire in the world. |
| Settings | 1 |
| Methods | 0 · 13 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Fire height (%) | int | 30  (0–100) | Height of the first-person flames. 100 is vanilla. |


### Spotify

| | |
|---|---|
| Class | `dusk/StreamHud$Player` |
| Extends | `Module` |
| Description | Now playing from the Spotify desktop app on Windows. |
| Settings | 6 |
| Methods | 0 · 55 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Sky Lyrics | bool | **off** | Send track title and artist to LRCLIB for synced lyrics in the sky. |
| Recent tracks | bool | **on** | Show up to three previous tracks from this session. |
| Horizontal (%) | int | 50  (0–100) | Position across the screen. |
| Vertical (%) | int | 2  (0–100) | Position down the screen. |
| Sky angle | int | 20  (5–65) | Height of the lyric line above the horizon. |
| Lyrics offset (ms) | int | 0  (-3000–3000) | Positive values show lines earlier. |


### Cosmetics

| | |
|---|---|
| Class | `dusk/Wardrobe` |
| Extends | `Module` |
| Description | Wear animated wings and festive hats on your player. |
| Settings | 12 |
| Methods | 5 · 220 lines of bytecode |
| Minecraft hooks | `class_2960`, `class_310` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Wings | bool | **on** | Animated wings on your back. |
| Wing design | enum |  | Choose the shape of your wings. |
| Wing colour | color | Tint your wings. |  |
| Size (%) | int | 100  (50–160)  ·  Wingspan. |  |
| Glow (%) | int | 70  (0–100) | Wing brightness in the dark. |
| At rest | enum |  | How your wings rest. |
| Beat on jump | bool | **on** | Beat your wings twice when jumping. |
| Replace elytra | bool | **on** | Show wings in place of the elytra. |
| Christmas Hat | bool | **on** | Wear a festive hat. |
| Hat design | enum |  | Choose your festive hat. |
| Hat colour | color |  | Tint Frost or Beanie. |
| Floppy | bool | **on** | Let the tip and pompom swing. |

Methods: `id`, `key`, `load`, `register`, `save`


### Creamy Keys

| | |
|---|---|
| Class | `dusk/Wardrobe$Keys` |
| Extends | `Module` |
| Description | Keyboard press and release sounds. |
| Settings | 5 |
| Methods | 0 · 174 lines of bytecode |
| Minecraft hooks | `class_1109`, `class_2960`, `class_310`, `class_3414` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Sound style | enum | Keyboard sound. |  |
| Keyboard volume (%) | int | 70  (0–100)  ·  Key press volume. |  |
| Release volume (%) | int | 85  (0–100) | Relative to the press. |
| Pitch (%) | int | 100  (88–112) | Lower or brighten the sound. |
| Variation (%) | int | 2  (0–8) | Small changes in pitch. |


### Shockwave

| | |
|---|---|
| Class | `dusk/Wave` |
| Extends | `Module` |
| Description | Send a ripple of light across the ground when you land. |
| Settings | 4 |
| Methods | 6 · 165 lines of bytecode |
| Minecraft hooks | `class_2960` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Palette | enum |  | Choose the wave colours. |
| Colour | color |  | Base colour for custom waves. |
| ? | int |  |  |
| ? | bool | — |  |

Methods: `amount`, `id`, `load`, `option`, `register`, `save`


### Clear View

| | |
|---|---|
| Class | `dusk/cord/ClearView` |
| Extends | `Module` |
| Description | Choose which weather and fluid effects to clear. |
| Settings | 1 |
| Methods | 6 · 204 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| ? | bool | — |  |

Methods: `choice`, `flames`, `lava`, `on`, `rain`, `weather`


### Shaders

| | |
|---|---|
| Class | `dusk/cord/Shaders` |
| Extends | `Module` |
| Description | Lumen lighting, contact shadows and block detail. |
| Settings | 1 |
| Methods | 4 · 211 lines of bytecode |
| Minecraft hooks | `class_10789`, `class_2561`, `class_290`, `class_2960`, `class_310`, `class_5636`, `class_6367` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Look | enum |  | Natural daylight, warm Amber or cool Alpine |

Methods: `pipeline`, `release`, `render`, `save`


---

## Category: `CLIENT`  (11 modules)


### Click GUI

| | |
|---|---|
| Class | `dev/sober/gui/MenuOptions` |
| Extends | `Module` |
| Description | Opens the module menu. |
| Settings | 39 |
| Methods | 1 · 436 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Module Settings | enum |  | How a module's settings open: a panel beside the menu, a small popover at the module, their own page, or in the list. |
| Theme | enum |  | Colors of the menu and the launcher. Frost is milky white glass, Noir is pure black and white, Custom uses your own color. |
| Theme Color | color |  | Accent color of the Custom theme. |
| Launcher | bool | **on** | Opens the menu on the petal launcher with your categories around your head. Off goes straight to the module window. |
| Menu Style | enum |  | Panel is one window with tabs and the modules as cards. Dropdown shows the floating category panels. |
| Panel Width | int | 68  (35–100) | Width of the Panel window in percent of your screen. You can also drag its bottom right corner. |
| Panel Height | int | 74  (35–100) | Height of the Panel window in percent of your screen. You can also drag its bottom right corner. |
| Panel Scale | int | 46  (35–160) | Size of the text and everything inside the Panel, in percent. Ctrl and the mouse wheel change it too. |
| Favorites | text | 1  ·   /  |  |
| Format | enum |  | Look of the dropdown menu, the HUD and the start menu. Liquid Glass draws clear see-through glass panels with a light rim and a soft shine. |
| Glass Tint | int | 45  (0–100) | How strongly the Liquid Glass is tinted in your accent color, in percent. 0 is clear glass. |
| Shimmer | bool | **on** | Now and then a soft light runs over the glass panels. |
| GUI Scale | int | 100  (50–100) | Size of the panel relative to your screen in percent. It always fits every resolution and Minecraft GUI scale. |
| Glass Opacity | int | 88  (55–100) | Opacity of the panel in percent. |
| Background Dim | int | 45  (0–90) | Darkness behind the panel in percent. |
| Accent Mode | enum |  | Static color, flowing rainbow or a galaxy shimmer. |
| Accent | color |  | Accent color of the GUI, HUD and notifications. |
| Accent Speed | int | 5  (1–20) | Speed of the rainbow and galaxy accent. |
| Panel Color | color |  | Background color of panels and notifications. |
| Panel Opacity | int | 88  (10–100) | How solid the panel backgrounds are, in percent. Module rows stay the same. 100 makes the background fully opaque. |
| Text Color | color | Main text color. |  |
| Style Version | int | 0  (0–100)  ·   |  |
| Look Version | int | 0  (0–100)  ·   |  |
| Uppercase | bool | **off** | Writes module and panel names in capitals. |
| Background Blur | bool | **on** | Blurs the game behind the menu for a frosted glass look. Uses the blur strength from the video settings. |
| Menu Font | enum |  | Font of the Click GUI menus, notifications and the region map. Ubuntu is the default. The HUD always uses Ubuntu. |
| Menu Weight | enum |  | Thickness of the GUI font. |
| Game Font | enum |  | Font for the whole game: chat, menus, tooltips and signs. |
| Game Weight | enum |  | Thickness of the game font. |
| Master Volume | int | 70  (0–100) | Volume of all GUI sounds in percent. |
| Sound Pack | enum |  | Glass is the iOS style pack: soft glassy ticks, switch clicks, airy open and close chimes and a chime for the Dynamic Island. Glide plays a soft rising tone when the menu opens, a falling one when it closes, a small click when modules turn on or off and calm, soft tones for clicks, switches and typing. Pulse plays a tick with a soft tone when modules turn on or off, a light swish for clicks and a short tock when the menu opens. Silk plays soft, clean tones. Minecraft uses the game sounds. |
| Open/Close | bool | **on** | Sound when the GUI opens or closes. |
| Hover | bool | **on** | Soft tick when hovering modules. |
| Hover Sound | enum |  | Which sound plays when you hover a module. Changing it plays a preview. Classic is the old sound. |
| Clicks & Toggles | bool | **on** | Sound when clicking and toggling. |
| Module On/Off | bool | **off** | Sound when you turn a module on or off in the menu. With Glide and Pulse it only plays in the menu, not on keybinds. |
| Animation Speed | int | 100  (25–300) | Speed of all GUI animations in percent. |
| Override Keys | bool | **on** | Keys you bind to modules only toggle the module and no longer trigger Minecraft or server actions, for example G for the DonutSMP quick actions menu. |
| Reset All | bool | **off** | Resets SoberClient completely, like the very first start: every module, every setting, every keybind, the HUD and menu layout, your saved configs, friends and areas. Press it twice within 5 seconds. Your old files are moved to config/sober-backups, nothing is deleted. |

Methods: `pressReset`


### Name Protect

| | |
|---|---|
| Class | `dev/sober/modules/sc/NameProtect` |
| Extends | `Module` |
| Description | Hides your Minecraft username and shows the name you type below everywhere instead. Only changes what you see. |
| Settings | 1 |
| Methods | 3 · 88 lines of bytecode |
| Minecraft hooks | `class_310` |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Fake Name | text | Player | The name shown instead of your username. |

Methods: `indexOfIgnoreCase`, `realName`, `replace`


### Clock

| | |
|---|---|
| Class | `dev/sober/modules/sc/ScClock` |
| Extends | `ScWidget` |
| Description | The time on its own glass card. |
| Settings | 1 |
| Methods | 0 · 14 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| 12 Hour | bool | **off** | Shows the time as 12 hour with AM and PM. |


### Coordinates

| | |
|---|---|
| Class | `dev/sober/modules/sc/ScCoords` |
| Extends | `ScWidget` |
| Description | Your block coordinates on a glass card. |
| Settings | 1 |
| Methods | 0 · 14 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Facing | bool | **on** | Adds the direction you face. |


### Effects

| | |
|---|---|
| Class | `dev/sober/modules/sc/ScEffects` |
| Extends | `ScWidget` |
| Description | Active potion effects with time left on a glass card. |
| Settings | 0 |
| Methods | 0 · 10 lines of bytecode |


### FPS

| | |
|---|---|
| Class | `dev/sober/modules/sc/ScFps` |
| Extends | `ScWidget` |
| Description | Frame rate on its own glass card. |
| Settings | 0 |
| Methods | 0 · 10 lines of bytecode |


### Module List

| | |
|---|---|
| Class | `dev/sober/modules/sc/ScModuleList` |
| Extends | `ScWidget` |
| Description | Active modules on a glass card. |
| Settings | 2 |
| Methods | 0 · 17 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Sort | enum |  | How the list is ordered. |
| Module Info | bool | **on** | Shows each module's extra info next to its name. |


### Ping

| | |
|---|---|
| Class | `dev/sober/modules/sc/ScPing` |
| Extends | `ScWidget` |
| Description | Your ping on its own glass card. |
| Settings | 0 |
| Methods | 0 · 10 lines of bytecode |


### Speed

| | |
|---|---|
| Class | `dev/sober/modules/sc/ScSpeed` |
| Extends | `ScWidget` |
| Description | Horizontal blocks per second on its own glass card. |
| Settings | 0 |
| Methods | 0 · 10 lines of bytecode |


### TPS

| | |
|---|---|
| Class | `dev/sober/modules/sc/ScTps` |
| Extends | `ScWidget` |
| Description | Server tick rate on its own glass card, when the server sends it. |
| Settings | 0 |
| Methods | 0 · 10 lines of bytecode |


### Watermark

| | |
|---|---|
| Class | `dev/sober/modules/sc/ScWatermark` |
| Extends | `ScWidget` |
| Description | SC logo and the client name on a glass card. |
| Settings | 1 |
| Methods | 0 · 14 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Player Name | bool | **on** | Shows your name under the client name. |


---

## Category: `CONFIG`  (1 modules)


### Configs

| | |
|---|---|
| Class | `dev/sober/gui/ConfigPanel` |
| Extends | `Module` |
| Description | Saved module switches |
| Settings | 0 |
| Methods | 19 · 703 lines of bytecode |
| Minecraft hooks | `class_310` |

Methods: `active`, `alias`, `apply`, `button`, `catalog`, `click`, `commit`, `draw`, `include`, `key`, `label`, `ready`, `replace`, `reset`, `snapshot`, `storeImport`, `title`, `typed`, `typing`


---

## Category: `EMODES`  (1 modules)


### Emote Music

| | |
|---|---|
| Class | `dusk/StreamHud$Songs` |
| Extends | `Module` |
| Description | Loop a local track while dancing. |
| Settings | 1 |
| Methods | 0 · 30 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Volume (%) | int | 45  (0–100) | Also follows the Jukebox volume. |


---

## Category: `None`  (10 modules)


### CPS

| | |
|---|---|
| Class | `dusk/cord/ClientWidgets$Clicks` |
| Extends | `Module` |
| Description | Left and right clicks in the last second. |
| Settings | 0 |
| Methods | 0 · 9 lines of bytecode |


### Input Sounds

| | |
|---|---|
| Class | `dusk/cord/ClientWidgets$Creamy` |
| Extends | `Module` |
| Description | Honey keys and mouse clicks. Creamy Keys takes priority for keyboard sounds. |
| Settings | 4 |
| Methods | 0 · 59 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| Key sound | enum |  | Choose a key sound or Off |
| Key volume | int | 35  (0–100)  ·  Keyboard volume |  |
| Mouse sound | enum |  | Left, right and middle clicks or Off |
| Mouse volume | int | 35  (0–100) |  |


### FPS

| | |
|---|---|
| Class | `dusk/cord/ClientWidgets$Frames` |
| Extends | `Module` |
| Description | Show frames per second. |
| Settings | 0 |
| Methods | 0 · 9 lines of bytecode |


### HUD

| | |
|---|---|
| Class | `dusk/cord/ClientWidgets$Hud` |
| Extends | `Module` |
| Description | Choose Clean, Combat or Explore. Open chat to drag or scroll over widgets to resize. |
| Settings | 12 |
| Methods | 0 · 258 lines of bytecode |

| Setting | Type | Default / range | Notes |
|---|---|---|---|
| ? | bool | — |  |
| Layout | enum |  | Choose a starting layout. Open chat to drag and scroll. |
| Target linger | int | 3  (0–10) | Seconds after looking away |
| Range | int | 64  (16–192)  ·  Radius in blocks |  |
| Staff names | text |  | Comma separated names in the player list |
| Rows | int | 4  (1–10)  ·  Maximum names |  |
| Seconds | int | 3  (1–10)  ·  Notice duration |  |
| Chime | enum | Notification sound |  |
| Volume | int | 30  (0–100)  ·  Chime volume |  |
| Liquid Glass | bool | **on** | Refract the world through all widget backgrounds |
| Glass | enum |  | Style for all widgets |
| All glass | int | 55  (0–100) | Background opacity for all widgets |


### Keyboard

| | |
|---|---|
| Class | `dusk/cord/ClientWidgets$Keyboard` |
| Extends | `Module` |
| Description | Movement binds and keys held in gameplay only. |
| Settings | 0 |
| Methods | 0 · 9 lines of bytecode |


### Coordinates

| | |
|---|---|
| Class | `dusk/cord/ClientWidgets$Position` |
| Extends | `Module` |
| Description | Show your current block X Y Z. |
| Settings | 0 |
| Methods | 0 · 9 lines of bytecode |


### Activity Inspector

| | |
|---|---|
| Class | `dusk/cord/FieldKit$Activity` |
| Extends | `Module` |
| Description | Flag nearby grass and kelp changes. Flagged chunks show as sus chunks on the surface. Signals may be natural. |
| Settings | 0 |
| Methods | 0 · 37 lines of bytecode |


### Block ESP

| | |
|---|---|
| Class | `dusk/cord/FieldKit$Blocks` |
| Extends | `Module` |
| Description | Select ores, building blocks or custom IDs. |
| Settings | 0 |
| Methods | 0 · 10 lines of bytecode |


### Block Entity Debug

| | |
|---|---|
| Class | `dusk/cord/FieldKit$Debug` |
| Extends | `Module` |
| Description | Highlight loaded block entities and inspect updates locally. |
| Settings | 0 |
| Methods | 0 · 17 lines of bytecode |


### Storage ESP

| | |
|---|---|
| Class | `dusk/cord/FieldKit$Storage` |
| Extends | `Module` |
| Description | Highlight selected containers in loaded chunks. |
| Settings | 0 |
| Methods | 0 · 10 lines of bytecode |

