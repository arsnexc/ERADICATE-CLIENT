package dusk;

import dev.sober.module.Category;
import dev.sober.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.player.Player;

/**
 * An emote dance. Exactly one dance is live at a time: enabling one disables
 * the previous. The pose is applied from a mixin at the tail of
 * {@code HumanoidModel.setupAnim} (see {@code DancePoseMixin}) — only for the
 * local player, on the ground, not fall-flying and not riding. Four dances
 * live here (L-Step, Billy Bounce Remix, Sky Wave, Side Glide); the other
 * ten are {@link Choreo#moves}.
 *
 * <p>ModelPart field mapping from the original (intermediary): head 3398,
 * body 3391, rightArm 3401, leftArm 27433, rightLeg 3392, leftLeg 3397;
 * rotations xRot 3654 / yRot 3675 / zRot 3674, positions x 3657 / y 3656 /
 * z 3655.
 */
public class Dance extends Module {

    public static final Dance kick = new Dance("L-Step", "Side kicks with a raised arm and a shoulder swing.");
    public static final Dance bounce = new Dance("Billy Bounce Remix", "Double bounce with heel lifts and swinging arms.");
    public static final Dance wave = new Dance("Sky Wave", "Reach overhead with alternating arm waves.");
    public static final Dance slide = new Dance("Side Glide", "Glide sideways with a heel sweep.");

    public static Dance live;
    public long start;

    public Dance(String name, String description) {
        super(name, description, Category.EMODES);
    }

    @Override
    public void onEnable() {
        if (live != null && live != this) {
            live.setEnabled(false);
        }
        live = this;
        start = System.nanoTime();
    }

    @Override
    public void onDisable() {
        if (live == this) {
            live = null;
        }
    }

    @Override
    public void onGameLeft() {
        setEnabled(false);
    }

    /**
     * Applies the live dance to the model being posed, when the render state
     * is the local player. The original compares the state's UUID to the
     * local player's; the render state carries no UUID here, so position +
     * yaw proximity is used instead (dances are performed standing still).
     */
    public static void pose(HumanoidModel<?> model, LivingEntityRenderState state) {
        Dance current = live;
        if (current == null || !current.isEnabled()) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null) {
            return;
        }
        if (!isLocalPlayer(state, player)) {
            return;
        }
        if (player.isFallFlying() || player.getVehicle() != null || !player.onGround()) {
            return;
        }
        double t = (System.nanoTime() - current.start) * 1e-9;
        Choreo.animate(model, current == kick, t);
    }

    private static boolean isLocalPlayer(LivingEntityRenderState state, Player player) {
        double dx = state.x - player.getX();
        double dy = state.y - player.getY();
        double dz = state.z - player.getZ();
        if (dx * dx + dy * dy + dz * dz > 0.25) {
            return false;
        }
        float yawDiff = Math.abs(wrapDegrees(state.bodyRot - player.getYRot()));
        return yawDiff < 10.0f;
    }

    private static float wrapDegrees(float degrees) {
        float wrapped = degrees % 360.0f;
        if (wrapped > 180.0f) {
            wrapped -= 360.0f;
        } else if (wrapped < -180.0f) {
            wrapped += 360.0f;
        }
        return wrapped;
    }

    /** Smoothstep envelope 3x²−2x³ clamped to [0,1]. */
    static float smooth(double v) {
        float x = (float) Math.max(0.0, Math.min(1.0, v));
        return x * x * (3.0f - 2.0f * x);
    }

    /** Eases a part's rotations toward targets by factor k. */
    static void turn(ModelPart part, float x, float y, float z, float k) {
        part.xRot += x - part.xRot * k;
        part.yRot += y - part.yRot * k;
        part.zRot += z - part.zRot * k;
    }

    /** L-Step: side kicks with a raised arm and a shoulder swing. */
    static void lStep(HumanoidModel<?> model, double t) {
        double d3 = t * 2.35;
        double d5 = d3 - Math.floor(d3);
        float f8 = smooth(t / 0.19);
        float f9 = smooth(d5 - 0.09 / 0.34) - smooth(d5 - 0.53 / 0.41);
        float f10 = (float) Math.max(0.0, 1.0 - Math.pow(d5 - 0.48 / 0.42, 2.0));
        float f11 = (float) Math.sin(d3 * Math.PI);
        float f12 = (float) Math.cos(6.283185307179586 * d5);
        float f13 = 1.36f * f11;
        float f14 = -1.52f * f10;
        ModelPart[] parts = {model.head, model.body, model.rightArm, model.leftArm, model.rightLeg, model.leftLeg};
        for (ModelPart part : parts) {
            part.x += f13 * f8;
            part.y += f14 * f8;
        }
        turn(model.head, 0.05f + 0.085f * f12, 0.09f * f11, -0.082f * f11, f8);
        turn(model.body, -0.055f * f10, 0.16f * f11, 0.052f * f11, f8);
        model.rightArm.x -= 1.1f * f8;
        model.rightArm.z -= 1.7f * f8;
        turn(model.rightArm, -2.39f + 0.045f * f12, -0.13f + 0.065f * f11, 0.56f - 0.052f * f11, f8);
        turn(model.leftArm, -0.21f + 0.26f * f11, 0.12f, -0.27f - 0.24f * f10 + 0.09f * f11, f8);
        // Alternating leg bounce (the original leg loop is only partly legible).
        boolean leadRight = ((long) d3 & 1L) == 0;
        ModelPart lead = leadRight ? model.rightLeg : model.leftLeg;
        ModelPart other = leadRight ? model.leftLeg : model.rightLeg;
        turn(lead, 0.11f * f10, 0.0f, -0.07f + 0.085f * f11, f8);
        turn(other, 0.11f * f10, 0.0f, 0.07f - 0.085f * f11, f8);
    }

    /** Generic bounce/wave/slide animation for the four built-in dances. */
    static void animate(HumanoidModel<?> model, boolean kick, double t) {
        if (kick) {
            lStep(model, t);
            return;
        }
        double d4 = t * Math.PI * 2.08;
        float sin = (float) Math.sin(d4);
        float cos = (float) Math.cos(d4);
        float sinSq = sin * sin;
        boolean isWave = live == wave;
        boolean isSlide = live == slide;
        float fade = Math.min(1.0f, (float) t * 6.0f);
        float bob = 1.55f - sinSq - 0.26f * sinSq;
        if (isSlide) {
            bob = 0.7f * sinSq;
        }
        ModelPart[] parts = {model.head, model.body, model.rightArm, model.leftArm, model.rightLeg, model.leftLeg};
        for (ModelPart part : parts) {
            part.y += bob * fade;
        }
        model.head.xRot += fade * 0.23f - sinSq;
        model.head.zRot += fade * 0.15f * sin;
        model.body.yRot += fade * sin * 0.23f;
        for (int side : new int[]{1, -1}) {
            ModelPart arm = side > 0 ? model.rightArm : model.leftArm;
            ModelPart other = side > 0 ? model.leftArm : model.rightArm;
            float f19 = Math.max(0.0f, side * sin);
            f19 *= f19;
            arm.xRot += fade * 0.46f * f19 - 0.31f * side * cos - arm.xRot;
            arm.zRot += fade * (-side) * 0.06f + 0.24f * f19 - arm.zRot;
            arm.y -= fade * 1.35f * f19;
            float f20 = -0.45f + 0.83f * cos * side;
            float f21 = -side * 0.22f + 0.45f * sinSq;
            if (isWave) {
                f20 = -2.77f + 0.32f * side * cos;
                f21 = 0.69f * sin - side * 0.34f;
            }
            if (isSlide) {
                f21 = -side * 1.16f + 0.23f * sin;
                f20 = -0.21f;
                arm.zRot = fade * sin * 0.46f - side * 0.13f;
                arm.xRot = fade * side * 0.17f * cos;
            }
            other.xRot += fade * f20 - other.xRot;
            other.zRot += fade * f21 - other.zRot;
            other.yRot += fade * 0.38f * sin;
        }
    }
}
