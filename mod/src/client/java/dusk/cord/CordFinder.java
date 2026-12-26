package dusk.cord;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Color;
import dev.sober.render.Render3D;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ColorSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import dev.sober.setting.lite.StringSetting;
import dev.sober.util.DonutUtils;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;


/**
 * Cord Finder: enter X Y Z coordinates per dimension and it marks the
 * point with a beam (Beacon/Post/Lightning), draws the route (Arrows,
 * Tunnel rings, both or off), and — with Auto Fly — steers your elytra
 * along it: cruising at target height, climbing over water, dodging
 * blocks, pacing firework boosts at 25-block checkpoints and refilling
 * rockets from your inventory. Hold sneak to pause steering.
 *
 * <p>Ported from the original, including its route maths (25-block
 * arrow spacing, cylinder arrival test), FlightPlan easing constants
 * and BoostPace gating; the original's custom quad-strip rendering is
 * redrawn with {@link Render3D} lines.</p>
 */
public final class CordFinder extends Module {

    private static final double STEP = 25.0;

    private final StringSetting overworld;
    private final StringSetting nether;
    private final StringSetting end;
    private final ColorSetting color;
    private final ModeSetting beam;
    private final ModeSetting pathStyle;
    private final BooleanSetting steer;
    private final BooleanSetting dodgeEnabled;
    private final BooleanSetting boost;
    private final NumberSetting interval;
    private final BooleanSetting refill;
    private final NumberSetting slotNumber;

    // route state
    private Vec3 target;
    private Vec3 start;
    private Vec3 previous;
    private Vec3 forward = new Vec3(1, 0, 0);
    private Vec3 side = new Vec3(0, 0, 1);
    private Vec3 up = new Vec3(0, 1, 0);
    private double length;
    private boolean levelGuide;
    private Level world;
    private Object rider;
    private int retry;

    // steering state
    private double yawRate;
    private double pitchRate;
    private Heading lastHeading;
    private int dodgeTimer;
    private boolean dodgeBlocked;
    private int climbTicks;
    private int checkpointsPassed;

    // boost pacing
    private long paceLast;
    private boolean pacePending;

    // refill automation
    private InventoryScreen refillScreen;

    public CordFinder() {
        super("Cord Finder", "Enter X Y Z for each dimension. Blank disables a target.",
                Category.BASE_FINDING);
        group("Destinations (X Y Z)");
        overworld = addSetting(destination("Overworld"));
        nether = addSetting(destination("Nether"));
        end = addSetting(destination("End"));
        group("Appearance");
        color = addSetting(new ColorSetting("Color", 0xFF35E6FF));
        beam = addSetting(new ModeSetting("Beam", "Beacon", "Beacon", "Post", "Lightning"));
        pathStyle = addSetting(new ModeSetting("Path", "Arrows", "Arrows", "Tunnel", "Both", "Off"));
        group("Elytra - hold sneak to pause");
        steer = addSetting(new BooleanSetting("Auto Fly", false));
        dodgeEnabled = addSetting(new BooleanSetting("Block Dodge", false));
        boost = addSetting(new BooleanSetting("Auto Rockets", false));
        interval = addSetting(new NumberSetting("Boost gap", 3.0f, 2.0f, 8.0f));
        refill = addSetting(new BooleanSetting("Auto Refill", false));
        slotNumber = addSetting(new NumberSetting("Rocket slot", 9.0f, 1.0f, 9.0f));
    }

    private StringSetting destination(String name) {
        StringSetting setting = new StringSetting(name, "");
        setting.hint("Block coordinates, e.g. -120 64 350. Clear to remove.");
        return setting;
    }

    @Override
    public void onDisable() {
        resetRoute();
    }

    // ------------------------------------------------------------------ parsing

    static Vec3 parse(String text) {
        if (text == null) {
            return null;
        }
        String[] parts = text.trim().split("(?:\\s*,\\s*|\\s+)");
        if (parts.length != 3) {
            return null;
        }
        try {
            int x = Integer.parseInt(parts[0]);
            int y = Integer.parseInt(parts[1]);
            int z = Integer.parseInt(parts[2]);
            if (Math.abs((long) x) > 30_000_000 || Math.abs((long) z) > 30_000_000
                    || y < -2048 || y > 2047) {
                return null;
            }
            return new Vec3(x + 0.5, y, z + 0.5);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private StringSetting settingFor(Level level) {
        if (level.dimension() == Level.NETHER) {
            return nether;
        }
        if (level.dimension() == Level.END) {
            return end;
        }
        return overworld;
    }

    // ------------------------------------------------------------------ route

    private double beamHeight() {
        return switch (beam.get()) {
            case "Post" -> 96.0;
            case "Lightning" -> 20.0;
            default -> 48.0;
        };
    }

    private void anchor(Vec3 pos) {
        checkpointsPassed = 0;
        levelGuide = steer.get() && mc.player != null && mc.player.isFallFlying();
        start = levelGuide ? new Vec3(pos.x, target.y, pos.z) : pos;
        Vec3 delta = target.subtract(start);
        length = delta.length();
        forward = length > 1.0e-9 ? delta.normalize() : new Vec3(1, 0, 0);
        side = forward.cross(new Vec3(0, 1, 0));
        side = side.lengthSqr() >= 0.01 ? side.normalize() : new Vec3(1, 0, 0);
        up = side.cross(forward);
    }

    private void resetSteering() {
        lastHeading = null;
        dodgeTimer = 0;
        dodgeBlocked = false;
        climbTicks = 0;
        pitchRate = 0.0;
        yawRate = 0.0;
    }

    private void resetRoute() {
        resetSteering();
        pacePending = false;
        start = null;
        previous = null;
        target = null;
        world = null;
        rider = null;
    }

    /** Arrival cylinder: within 1 block horizontally, Y in [-1, height+0.5]. */
    private static boolean touches(double x1, double y1, double z1,
                                   double x2, double y2, double z2, double height) {
        double tMin = 0.0;
        double tMax = 1.0;
        if (Math.abs(y2) >= 1.0e-9) {
            double t1 = -1.0 - y1 / y2;
            double t2 = height + 0.5 - y1 / y2;
            tMin = Math.max(tMin, Math.min(t1, t2));
            tMax = Math.min(tMax, Math.max(t1, t2));
            if (tMin > tMax) {
                return false;
            }
        } else if (y1 < -1.0 || y1 > height + 0.5) {
            return false;
        }
        double denom = x2 * x2 + z2 * z2;
        double t = denom >= 1.0e-12 ? clamp((-x1 * x2 - z1 * z2) / denom, tMin, tMax) : tMin;
        double px = x1 + x2 * t;
        double pz = z1 + z2 * t;
        return px * px + pz * pz <= 1.0;
    }

    private static double clamp(double v, double lo, double hi) {
        return Math.max(lo, Math.min(hi, v));
    }

    private static double fade(double d) {
        double t = clamp((d - 1.0) / 6.0, 0.0, 1.0);
        return t * t * 3.0 - 2.0 * t * t * t;
    }

    private static double firstStep(double d) {
        return STEP * Math.floor(Math.max(0.0, d) / STEP) + 1.0;
    }

    private boolean crossCheckpoint(double along, double routeLength) {
        int last = (int) Math.ceil((routeLength - 3.0) / STEP) - 1;
        int idx = Math.min(last, (int) Math.floor(along / STEP));
        if (idx <= checkpointsPassed) {
            return false;
        }
        checkpointsPassed = idx;
        return true;
    }

    // ------------------------------------------------------------------ tick

    @Override
    public void onTick() {
        if (refillScreen != null) {
            refillTick();
            return;
        }
        if (retry > 0) {
            retry--;
        }
        if (mc.player == null || mc.level == null) {
            resetRoute();
            return;
        }
        if (!mc.player.isAlive() || mc.player.isSpectator() || mc.gui.screen() != null) {
            resetRoute();
            return;
        }
        StringSetting setting = settingFor(mc.level);
        Vec3 goal = parse(setting.get());
        if (goal == null) {
            resetRoute();
            return;
        }
        Vec3 pos = mc.player.position();
        if (world != mc.level || rider != mc.player || !goal.equals(target)
                || previous == null || previous.distanceToSqr(pos) > 4096.0) {
            resetRoute();
            world = mc.level;
            rider = mc.player;
            target = goal;
            previous = pos;
            anchor(pos);
        }

        Vec3 segFrom = previous.subtract(target);
        Vec3 segTo = goal.subtract(previous);
        previous = pos;
        if (touches(segFrom.x, segFrom.y, segFrom.z, segTo.x, segTo.y, segTo.z, beamHeight())) {
            resetRoute();
            setting.set("");
            mc.player.sendOverlayMessage(Component.literal("Point reached"));
            return;
        }

        Vec3 rel = pos.subtract(start);
        if (levelGuide) {
            rel = new Vec3(rel.x, 0.0, rel.z);
        }
        double along = rel.dot(forward);
        double lateralSq = rel.subtract(forward.scale(along)).lengthSqr();
        if (along < -12.0 || along >= length || lateralSq > 144.0) {
            anchor(pos);
            along = 0.0;
        }

        boolean crossing = crossCheckpoint(along, length);
        boolean flying = mc.player.isFallFlying();
        boolean paused = mc.player.isShiftKeyDown() || mc.player.isPassenger();
        if (!steer.get() || !flying || paused) {
            resetSteering();
            pacePending = false;
            return;
        }

        Vec3 toTarget = goal.subtract(pos);
        Vec3 velocity = mc.player.getDeltaMovement();
        double distToTarget = toTarget.length();
        boolean climbing = false;
        Heading heading = null;
        if (distToTarget > 0.1) {
            double yaw = Math.toDegrees(Math.atan2(-toTarget.x, toTarget.z));
            double pitch = cruisePitch(toTarget.y, velocity.y);
            heading = new Heading(yaw, pitch);
            climbing = waterAhead(heading);
            if (climbing) {
                heading = new Heading(yaw, Math.min(-23.0, pitch));
            }
            if (dodgeEnabled.get() || climbing) {
                heading = chooseHeading(heading, Math.max(12.0, distToTarget));
                if (heading == null) {
                    yawRate = 0.0;
                    pitchRate = 0.0;
                    return;
                }
            } else {
                resetDodge();
            }
            yawRate = ease(wrapAngle(heading.yaw() - mc.player.getYRot()), yawRate, 6.0);
            pitchRate = ease(heading.pitch() - mc.player.getXRot(), pitchRate, 5.0);
            mc.player.setYRot(mc.player.getYRot() + (float) yawRate);
            mc.player.setXRot(mc.player.getXRot() + (float) pitchRate);
        }

        // ---- boosts
        if (!boost.get() || mc.gameMode == null || !flying) {
            pacePending = false;
            return;
        }
        boolean diverting = dodgeBlocked || lastHeading != null || climbing;
        if (retry == 0 && mayRefill() && findRocket(9, 36) >= 0) {
            retry = 40;
            refillScreen = new InventoryScreen(mc.player);
            mc.gui.setScreen(refillScreen);
            return;
        }
        long now = System.nanoTime();
        if (!paceReady(now, crossing, diverting, velocity.length(), distToTarget)) {
            return;
        }
        if (!climbing && mc.player.getXRot() > -12.0f) {
            return;
        }
        if (!diverting && distToTarget > 0.1
                && mc.player.getLookAngle().dot(toTarget.normalize()) < 0.85) {
            return;
        }
        if (!clearForBoost()) {
            return;
        }
        useRocket();
    }

    // ------------------------------------------------------------------ flight maths

    private record Heading(double yaw, double pitch) {
    }

    private static double wrapAngle(double deg) {
        return deg - 360.0 * Math.floor((deg + 180.0) / 360.0);
    }

    private static double cruisePitch(double dy, double velY) {
        return clamp(-2.0 - dy * 1.55 + velY * 13.0, -26.0, 17.0);
    }

    private static double ease(double error, double rate, double maxRate) {
        double wanted = clamp(error * 0.24, -maxRate, maxRate);
        double next = rate + clamp(wanted - rate, -maxRate * 0.22, maxRate * 0.22);
        double capped = Math.min(Math.abs(error), Math.max(0.0, next * Math.signum(error)));
        return Math.copySign(capped, error);
    }

    private Vec3 dirFromHeading(Heading h) {
        return Vec3.directionFromRotation((float) h.pitch(), (float) h.yaw());
    }

    private boolean chunkLoadedAt(Vec3 p) {
        return mc.level != null && mc.level.hasChunkAt(BlockPos.containing(p.x, p.y, p.z));
    }

    /** Steps along a direction in 2-block hops; true if water is found. */
    private boolean wet(Vec3 dir, double distance) {
        AABB box = mc.player.getBoundingBox().inflate(0.45, 0.1, 0.45).move(0.0, -4.0, 0.0);
        Vec3 step = dir.scale(2.0);
        for (double d = 0.0; d < distance; d += 2.0) {
            Vec3 center = box.getCenter().add(step.scale(d / 2.0));
            if (!chunkLoadedAt(center)) {
                return false;
            }
            FluidState fluid = mc.level.getFluidState(BlockPos.containing(center));
            if (fluid.is(FluidTags.WATER)) {
                return true;
            }
        }
        return false;
    }

    private boolean waterAhead(Heading heading) {
        Vec3 velocity = mc.player.getDeltaMovement();
        double dist = clamp(velocity.length() * 21.0, 18.0, 54.0);
        Vec3 velDir = velocity.lengthSqr() < 1.0e-4 ? dirFromHeading(heading) : velocity.normalize();
        boolean wetNow = wet(velDir, dist) || wet(dirFromHeading(heading), dist);
        if (wetNow) {
            climbTicks = 10;
        } else if (climbTicks > 0) {
            climbTicks--;
        }
        return climbTicks > 0;
    }

    /** Clear distance along a heading, blending velocity into the turn. */
    private double scan(Heading heading, Vec3 velocity, double maxDist) {
        AABB box = mc.player.getBoundingBox().inflate(0.35, 0.12, 0.35);
        Vec3 targetDir = dirFromHeading(heading);
        double turnRate = clamp(velocity.length() * 6.0, 2.0, 24.0);
        Vec3 velDir = velocity.lengthSqr() < 1.0e-4 ? targetDir : velocity.normalize();
        double d = 0.0;
        while (d < maxDist) {
            Vec3 dir = velDir.lerp(targetDir, Math.min(1.0, (d + 1.0) / turnRate));
            if (dir.lengthSqr() < 0.25) {
                return d;
            }
            dir = dir.normalize();
            double stepLen = Math.min(2.0, maxDist - d);
            AABB probe = box.move(dir.scale(stepLen));
            Vec3 center = probe.getCenter();
            if (!chunkLoadedAt(center)) {
                return d;
            }
            FluidState fluid = mc.level.getFluidState(BlockPos.containing(center));
            if (!fluid.isEmpty()) {
                return d;
            }
            if (!mc.level.noCollision(mc.player, probe)) {
                return d;
            }
            box = probe;
            d += stepLen;
        }
        return maxDist;
    }

    private void resetDodge() {
        lastHeading = null;
        dodgeTimer = 0;
        dodgeBlocked = false;
    }

    private boolean diverting() {
        return dodgeBlocked || lastHeading != null;
    }

    private Heading chooseHeading(Heading desired, double distToTarget) {
        dodgeTimer--;
        Vec3 velocity = mc.player.getDeltaMovement();
        if (dodgeTimer > 0 && lastHeading != null && climbTicks == 0
                && scan(lastHeading, velocity, 24.0) >= 24.0) {
            return lastHeading;
        }
        double want = Math.min(distToTarget, clamp(velocity.length() * 32.0, 36.0, 88.0));
        Heading chosen = selectHeading(desired, want, velocity);
        if (chosen == null && climbTicks > 0) {
            Heading climb = new Heading(mc.player.getYRot(), -38.0);
            if (scan(climb, Vec3.ZERO, 8.0) >= 8.0) {
                chosen = climb;
            }
        }
        if (chosen == null) {
            if (!dodgeBlocked || mc.player.tickCount % 30 == 0) {
                mc.player.sendOverlayMessage(
                        Component.literal("Block Dodge: no clear route - steer manually"));
            }
            dodgeBlocked = true;
            lastHeading = null;
            return null;
        }
        boolean changed = !chosen.equals(desired);
        dodgeBlocked = false;
        lastHeading = chosen;
        dodgeTimer = changed ? 2 : dodgeTimer;
        return chosen;
    }

    private Heading selectHeading(Heading desired, double want, Vec3 velocity) {
        double directClear = scan(desired, velocity, want);
        if (directClear >= want) {
            return desired;
        }
        double[] yawOffsets = {0, 22, -22, 45, -45, 70, -70, 95, -95, 125, -125};
        double[] pitchOffsets = {0, -17, -34, 14, 28};
        Heading best = null;
        double bestScore = Double.NEGATIVE_INFINITY;
        for (double yawOff : yawOffsets) {
            for (double pitchOff : pitchOffsets) {
                if (yawOff == 0 && pitchOff == 0) {
                    continue;
                }
                if (climbTicks > 0 && pitchOff > 0) {
                    continue;
                }
                Heading cand = new Heading(desired.yaw() + yawOff, desired.pitch() + pitchOff);
                double clear = scan(cand, velocity, want);
                if (clear < Math.min(6.0, want)) {
                    continue;
                }
                if (clear < want && clear <= directClear) {
                    continue;
                }
                double score = 15.0 + Math.min(clear, want) * 0.1;
                if (cand.pitch() < desired.pitch()) {
                    score += 2.0;
                }
                if (lastHeading != null) {
                    score -= 0.09 * Math.abs(wrapAngle(lastHeading.yaw() - cand.yaw()));
                    score += 0.06 * Math.abs(lastHeading.pitch() - cand.pitch());
                }
                if (score > bestScore) {
                    bestScore = score;
                    best = cand;
                }
            }
        }
        return best;
    }

    private boolean clearForBoost() {
        if (dodgeBlocked) {
            return false;
        }
        Vec3 look = mc.player.getLookAngle();
        if (lastHeading != null && look.dot(dirFromHeading(lastHeading)) < 0.94) {
            return false;
        }
        double range = 36.0;
        if (wet(look, range)) {
            return false;
        }
        Heading current = new Heading(mc.player.getYRot(), mc.player.getXRot());
        Vec3 velocity = mc.player.getDeltaMovement();
        if (scan(current, velocity, range) < range || scan(current, look, range) < range) {
            return false;
        }
        return velocity.lengthSqr() < 0.01 || !wet(velocity.normalize(), 10.0);
    }

    // ------------------------------------------------------------------ rockets

    private static boolean isFirework(ItemStack stack) {
        return stack.is(Items.FIREWORK_ROCKET);
    }

    private int findRocket(int from, int toExclusive) {
        for (int i = from; i < toExclusive; i++) {
            if (isFirework(mc.player.getInventory().getItem(i))) {
                return i;
            }
        }
        return -1;
    }

    private boolean mayRefill() {
        return mc.player != null && mc.player == rider && mc.level == world
                && mc.player.isAlive() && mc.player.isFallFlying()
                && !mc.player.isPassenger() && !mc.player.isShiftKeyDown()
                && mc.gui.screen() instanceof InventoryScreen
                && boost.get() && refill.get()
                && !isFirework(mc.player.getMainHandItem())
                && !isFirework(mc.player.getOffhandItem())
                && findRocket(0, 9) < 0;
    }

    private void refillTick() {
        InventoryScreen screen = refillScreen;
        refillScreen = null;
        if (mc.gui.screen() != screen) {
            return;
        }
        if (mayRefill()) {
            int found = findRocket(9, 36);
            if (found >= 0) {
                int button = (int) slotNumber.get() - 1;
                DonutUtils.click(mc.player.inventoryMenu.containerId, found, button,
                        ContainerInput.SWAP_ITEM_WITH_OFFHAND);
            }
        }
        if (mc.gui.screen() == screen) {
            mc.gui.setScreen(null);
        }
    }

    private boolean paceReady(long now, boolean checkpoint, boolean diverting,
                              double speed, double distToTarget) {
        if (distToTarget < 15.0) {
            pacePending = false;
            return false;
        }
        if (checkpoint || speed < 0.9 || (diverting && speed < 1.35)) {
            pacePending = true;
        }
        if (!pacePending) {
            return false;
        }
        return paceLast == 0 || now - paceLast >= (long) interval.get() * 1_000_000_000L;
    }

    private void useRocket() {
        InteractionHand hand = InteractionHand.MAIN_HAND;
        int previousSlot = mc.player.getInventory().getSelectedSlot();
        boolean swappedSlot = false;
        if (!isFirework(mc.player.getMainHandItem())) {
            if (isFirework(mc.player.getOffhandItem())) {
                hand = InteractionHand.OFF_HAND;
            } else if (refill.get()) {
                int wanted = (int) slotNumber.get() - 1;
                if (!isFirework(mc.player.getInventory().getItem(wanted))) {
                    int found = findRocket(0, 9);
                    if (found < 0) {
                        return;
                    }
                    mc.player.getInventory().setSelectedSlot(found);
                    swappedSlot = true;
                }
            } else {
                return;
            }
        }
        ItemStack held = mc.player.getItemInHand(hand);
        int before = held.getCount();
        mc.gameMode.useItem(mc.player, hand);
        paceLast = System.nanoTime();
        pacePending = false;
        if (swappedSlot) {
            mc.player.getInventory().setSelectedSlot(previousSlot);
        }
    }

    // ------------------------------------------------------------------ rendering

    private static int tintAlpha(int rgb, double alpha) {
        int a = (int) clamp(alpha, 0.0, 255.0);
        return (a << 24) | (rgb & 0xFFFFFF);
    }

    @Override
    public void onRender(Render3D render) {
        if (target == null || world != mc.level || rider != mc.player
                || mc.player == null || start == null) {
            return;
        }
        Color base = color.color();
        int rgb = base.packed() & 0xFFFFFF;
        int lightRgb = base.lerp(new Color(255, 255, 255, 255), 0.72).packed() & 0xFFFFFF;
        double nowSec = System.nanoTime() * 1.0e-9;
        Vec3 cameraPos = mc.player.position();
        double along = cameraPos.subtract(start).dot(forward);

        drawBeam(render, rgb, lightRgb, nowSec);
        if (!pathStyle.get().equals("Off")) {
            drawPath(render, rgb, lightRgb, along, nowSec);
        }
    }

    private void thickLine(Render3D render, Vec3 a, Vec3 b, double width, int argb) {
        render.setLineWidth((float) Math.max(1.0, width * 14.0));
        render.line(a.x, a.y, a.z, b.x, b.y, b.z, Color.fromPacked(argb));
        render.setLineWidth(2.0f);
    }

    private void ring(Render3D render, Vec3 center, Vec3 axisA, Vec3 axisB,
                      double radius, double width, int argb) {
        Vec3 prev = null;
        for (int i = 0; i <= 32; i++) {
            double a = i * Math.PI / 16.0;
            Vec3 p = center.add(axisA.scale(radius * Math.cos(a)))
                    .add(axisB.scale(radius * Math.sin(a)));
            if (prev != null) {
                thickLine(render, prev, p, width, argb);
            }
            prev = p;
        }
    }

    private Vec3 routePoint(double d) {
        return start.add(forward.scale(d));
    }

    private void drawPath(Render3D render, int rgb, int lightRgb, double along, double nowSec) {
        String style = pathStyle.get();
        double first = firstStep(along);
        double end = Math.min(length - 3.0, first + 200.0);
        for (double d = first; d < end; d += STEP) {
            double fadeIn = fade(d - along);
            double alpha = fadeIn * fade(201.0 - (d - along) * 0.3);
            if (alpha <= 0.0) {
                continue;
            }
            Vec3 o19 = routePoint(d).add(0.0, 0.8, 0.0);
            if (!style.equals("Tunnel")) {
                for (int i = 0; i < 2; i++) {
                    Vec3 tip = o19.add(up.scale(0.24 - i * 0.58))
                            .subtract(forward.scale(i * 0.55));
                    double pulse = alpha * 0.85
                            + 0.15 * Math.sin(nowSec * 3.0 - d * 0.04 - i * 0.6) - i * 0.45;
                    for (int s = -1; s <= 1; s += 2) {
                        Vec3 wing = tip.add(side.scale(0.94 * s))
                                .subtract(forward.scale(1.1)).subtract(up.scale(0.48));
                        thickLine(render, wing, tip, 0.23, tintAlpha(rgb, 38.0 * pulse));
                        thickLine(render, wing, tip, 0.105, tintAlpha(rgb, 230.0 * pulse));
                        thickLine(render, wing, tip, 0.041, tintAlpha(lightRgb, 245.0 * pulse));
                    }
                }
            }
            if (!style.equals("Arrows")) {
                ring(render, o19, side, up, 2.4, 0.045, tintAlpha(rgb, 155.0 * alpha));
            }
        }
    }

    private void drawBeam(Render3D render, int rgb, int lightRgb, double nowSec) {
        double height = beamHeight();
        Vec3 base = target;
        Vec3 top = target.add(0.0, height, 0.0);
        double pulse = 0.5 + 0.5 * Math.sin(nowSec * 3.4);
        double widthScale = clamp(target.distanceTo(mc.player.position()) * 0.002, 1.0, 3.0);
        for (int i = 6; i >= 1; i--) {
            double w = widthScale * 0.09 + (double) i * i * 0.018 * 0.91 + 0.17 * pulse;
            thickLine(render, base, top, w, tintAlpha(rgb, 12.0 + 6.0 - i * 6.0 + 30.0));
        }
        thickLine(render, base, top, widthScale * 0.107, tintAlpha(rgb, 206.0));
        thickLine(render, base, top, widthScale * 0.026 + 0.018 * pulse,
                tintAlpha(lightRgb, 193.0 + 60.0 * pulse));

        ring(render, base.add(0.0, 0.05, 0.0), new Vec3(1, 0, 0), new Vec3(0, 0, 1),
                1.05, 0.036, tintAlpha(rgb, 211.0));
        double cycle = (nowSec * 0.65) % 1.0;
        ring(render, base.add(0.0, 0.06, 0.0), new Vec3(1, 0, 0), new Vec3(0, 0, 1),
                1.05 + cycle * 1.65, 0.05, tintAlpha(rgb, 175.0 * (1.0 - cycle)));

        switch (beam.get()) {
            case "Post" -> {
                thickLine(render, top.subtract(side.scale(0.65)), top.add(side.scale(0.65)),
                        0.09, tintAlpha(lightRgb, 244.0));
                drawPulses(render, rgb, lightRgb, height, cycle, widthScale);
            }
            case "Lightning" -> drawLightning(render, rgb, lightRgb, nowSec);
            default -> drawPulses(render, rgb, lightRgb, height, cycle, widthScale);
        }
    }

    private void drawPulses(Render3D render, int rgb, int lightRgb, double height,
                            double cycle, double widthScale) {
        int count = 5;
        Color base = color.color();
        for (int i = 0; i < count; i++) {
            double frac = cycle + (double) i / count;
            if (frac >= 1.0) {
                frac -= 1.0;
            }
            double glow = Math.sin(frac * Math.PI);
            Vec3 p = target.add(0.0, height * frac, 0.0);
            double size = widthScale * 0.65 + glow * 0.6;
            render.billboardGlow(p.x, p.y, p.z, size,
                    base.withAlpha((int) (glow * base.a() * 0.68)),
                    base.withAlpha((int) (glow * base.a() * 0.2)), 20);
            thickLine(render, p.add(0.0, -height / count * 0.11, 0.0), p.add(0.0, height / count * 0.11, 0.0),
                    widthScale * 0.14, tintAlpha(lightRgb, 110.0 * glow));
        }
    }

    private void drawLightning(Render3D render, int rgb, int lightRgb, double nowSec) {
        for (int bolt = 0; bolt < 3; bolt++) {
            Vec3 prev = target;
            for (int step = 1; step <= 20; step++) {
                double angle = bolt * 2.094 + step * 0.35 + nowSec * 0.9;
                double jitter = Math.sin(step * Math.PI / 20.0) * 1.3
                        + 0.54 * Math.sin(step * 73.0 + nowSec * 8.0);
                Vec3 p = target.add(jitter * Math.cos(angle), step, jitter * Math.sin(angle));
                thickLine(render, prev, p, 0.08, tintAlpha(rgb, 91.0));
                thickLine(render, prev, p, 0.022, tintAlpha(lightRgb, 209.0));
                prev = p;
            }
        }
    }
}
