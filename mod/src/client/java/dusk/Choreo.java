package dusk;

import io.eradicate.client.module.ModuleManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

/**
 * The ten Choreo dances plus the Emote Music loop that accompanies dancing.
 * Each move has a BPM; {@link #perform} poses the model from beat-phase wave
 * combinations chosen per move. {@link #tick} keeps the music loop synced to
 * the live dance (restarting it when the dance or song changes), reading the
 * player's own track via the {@code soberbeats} sound namespace — the audio
 * files ship with the original client, so playback here is silent until they
 * are present.
 */
public final class Choreo {

    public static final Dance[] moves = {
            new Dance("Citrus Rush", "Quick knee drops, wide arm sweeps and a high double punch."),
            new Dance("Ribbon Swing", "Swing both hands past the hips and switch the leading shoulder."),
            new Dance("Neon Shuffle", "Heel switches with a double cross-step."),
            new Dance("Clockwork", "Sharp mechanical stops and alternating arm locks."),
            new Dance("Comet Hop", "Spring up with a star jump and alternate knee lifts."),
            new Dance("Velvet Roll", "Slow shoulder rolls over a shifting two-step."),
            new Dance("Laser Point", "Diagonal overhead points with a toe tap."),
            new Dance("Wave Rider", "Lean into a surf stance and carve to the rhythm."),
            new Dance("Box Beat", "Quick alternating jabs and a low duck."),
            new Dance("Windmill Pop", "Opposing arm circles and skipping feet."),
    };

    public static final int[] bpm = {132, 116, 124, 108, 140, 98, 126, 120, 112, 134};

    public static int wait;
    public static long start;

    private Choreo() {
    }

    public static int index(Dance dance) {
        for (int i = 0; i < moves.length; i++) {
            if (moves[i] == dance) {
                return i;
            }
        }
        return -1;
    }

    public static String song(Dance dance) {
        int i = index(dance);
        return i >= 0 ? "track_" + i : "duo_dance";
    }

    static float s(double v) {
        return (float) Math.sin(v);
    }

    static float lock(double v) {
        return (float) Math.tanh(5.0 * Math.sin(v));
    }

    static float pow4(float v) {
        return v * v * v * v;
    }

    public static void animate(HumanoidModel<?> model, boolean kick, double t) {
        int i = index(Dance.live);
        if (i < 0) {
            Dance.animate(model, kick, t);
            return;
        }
        perform(model, i, t);
    }

    /**
     * Poses one Choreo move. The per-move parameter blocks below are in the
     * order they appear in the original switch (the switch's case labels were
     * unparsed), then a shared application to head/body/arms/legs.
     */
    public static void perform(HumanoidModel<?> model, int move, double t) {
        double d4 = Math.PI * t * bpm[move] / 60.0;
        float fade = Dance.smooth(t * 6.0);
        float f7 = s(d4);
        float f8 = s(d4 + Math.PI / 2);
        float f9 = s(2.0 * d4);
        float f10 = 0.5f + 0.5f * s(2.0 * d4 - Math.PI / 2);
        float f11 = s(0.5 * d4);
        float f12 = Math.max(0.0f, f7);
        float f13 = Math.max(0.0f, -f7);
        float f14 = pow4(Math.max(0.0f, s(d4 * 0.5 - Math.PI / 4)));
        float f15 = f7 * 0.52f;
        float f16 = 0.0f;
        float f17 = 0.07f;
        float f18 = 0.2f * f8;
        float f19 = -0.075f * f7;
        float f20 = 0.1f * f9;
        float f21 = -0.3f;
        float f22 = -0.3f;
        float f23 = 0.2f;
        float f24 = -0.2f;
        float f25 = 0.0f;
        float f26 = 0.0f;
        float f27 = -0.28f * f12;
        float f28 = -0.28f * f13;
        float f29 = 0.1f;
        float f30 = -0.1f;

        switch (move) {
            case 0 -> {
                float f31 = lock(d4 + 0.28);
                f15 = 1.04f * f7;
                f17 = 0.04f + 0.29f * f10;
                f18 = 0.34f * f31;
                f21 = -0.66f - 0.73f * f8 - 1.55f * f14;
                f22 = -0.66f + 0.73f * f8 - 1.55f * f14;
                f23 = 0.69f + 0.78f * f9;
                f24 = -f23;
                f29 = 0.22f + 0.27f * f10;
                f30 = -f29;
                f27 -= 0.31f * f10;
                f28 -= 0.31f * f10;
            }
            case 1 -> {
                float f31 = s(d4 * 2.0 + 0.3);
                f15 = -1.18f * f31;
                f18 = 0.42f * f8;
                f19 = 0.14f * f31;
                f23 = 0.18f + 0.94f * f31;
                f24 = -0.18f + 0.94f * f31;
                f21 = -0.29f - 0.63f * f8;
                f22 = -0.29f + 0.63f * f8;
                f27 = -0.22f * f10;
                f28 = -0.22f * 1.0f - f10;
                f29 = 0.21f;
                f30 = -f29;
            }
            case 2 -> {
                f15 = 1.25f * f11;
                f18 = 0.36f * f9;
                f21 = -0.65f + 0.54f * f7;
                f22 = -0.65f - 0.54f * f7;
                f25 = 0.67f * f12;
                f26 = -0.67f * f13;
                f27 = -0.88f * f12 + 0.26f * f13;
                f28 = -0.88f * f13 + 0.26f * f12;
                f29 = 0.06f + 0.33f * f8;
                f30 = -0.06f + 0.33f * f8;
                f16 = -0.65f * Math.abs(f9);
            }
            case 3 -> {
                float f31 = lock(d4);
                float f32 = lock(d4 * 2.0);
                f15 = 0.72f * f31;
                f18 = 0.35f * f32;
                f19 = 0.16f * f31;
                f20 = 0.18f * lock(0.5 * d4);
                f21 = -1.38f - 0.85f * f31;
                f22 = -1.38f + 0.85f * f31;
                f23 = 0.68f + 0.53f * f32;
                f24 = -0.68f + 0.53f * f32;
                f27 = -0.42f * Math.max(0.0f, f31);
                f28 = -0.42f * Math.max(0.0f, -f31);
            }
            case 4 -> {
                float f31 = Math.max(0.0f, f10 - 0.18f / 0.82f);
                f16 = -3.6f * f31;
                f15 = 0.38f * f7;
                f17 = 0.22f * 1.0f - f31;
                f23 = 0.34f + 2.08f * f31;
                f24 = -f23;
                f29 = 0.1f + 0.58f * f31;
                f30 = -f29;
                f27 = -0.64f * f12;
                f28 = -0.64f * f13;
                f20 = -0.22f * f31;
            }
            case 5 -> {
                f15 = 1.2f * f11;
                f19 = 0.26f * f7;
                f18 = 0.48f * f8;
                f17 = 0.14f + 0.16f * s(d4 + 0.8);
                f21 = -0.94f - 0.86f * s(d4 - 0.4);
                f22 = -0.94f - 0.86f * s(d4 + 1.65);
                f23 = 0.83f + 0.6f * f8;
                f24 = -0.83f - 0.6f * f7;
                f25 = 0.4f * f11;
                f26 = -f25;
            }
            case 6 -> {
                float f31 = lock(d4 * 0.5);
                float f32 = 0.5f + 0.5f * f31;
                f15 = 0.86f * f31;
                f19 = 0.21f * f31;
                f18 = 0.27f * f8;
                f21 = -0.48f - 1.98f * f32;
                f22 = -0.48f - 1.98f * 1.0f - f32;
                f23 = 0.38f + 0.48f * f32;
                f24 = -0.86f + 0.48f * f32;
                f29 += 0.42f * f13;
                f30 -= 0.42f * f12;
                f20 = -0.24f * f10;
            }
            case 7 -> {
                f15 = 1.46f * f11;
                f17 = 0.28f + 0.14f * f9;
                f18 = 0.55f + 0.23f * f7;
                f19 = 0.26f * f11;
                f23 = 1.35f + 0.41f * f11;
                f24 = -1.35f + 0.41f * f11;
                f21 = -0.33f - 0.29f * f8;
                f22 = 0.23f + 0.27f * f7;
                f29 = 0.41f;
                f30 = -0.41f;
                f27 = -0.23f - 0.24f * f10;
                f28 = 0.22f;
                f20 = 0.1f * f8;
            }
            case 8 -> {
                float f31 = pow4(f12);
                float f32 = pow4(f13);
                f15 = 0.87f * f8;
                f17 = 0.1f + 0.42f * f14;
                f18 = 0.59f * f31 - f32;
                f21 = -1.05f - 0.64f * f31;
                f22 = -1.05f - 0.64f * f32;
                f25 = -0.42f + 0.33f * f31;
                f26 = 0.42f - 0.33f * f32;
                f23 = 0.12f;
                f24 = -0.12f;
                f27 = -0.35f;
                f28 = 0.25f;
                f19 = 0.17f * f8;
            }
            case 9 -> {
                float f31 = s(d4 + 0.4);
                f23 = 1.5f + 1.29f * f31;
                f24 = -1.5f + 1.29f * f31;
                f21 = -0.6f - 0.9f * f8;
                f22 = -0.6f + 0.9f * f8;
                f18 = 0.35f * f7;
                f19 = 0.17f * f8;
                f16 = -1.48f * f10;
                f27 = -0.8f * f13;
                f28 = -0.8f * f12;
                f29 += f12 * 0.32f;
                f30 -= f13 * 0.32f;
            }
            default -> {
            }
        }

        ModelPart head = model.head;
        ModelPart body = model.body;
        ModelPart rightArm = model.rightArm;
        ModelPart leftArm = model.leftArm;
        ModelPart rightLeg = model.rightLeg;
        ModelPart leftLeg = model.leftLeg;
        Dance.turn(head, f20, -f18 * 0.55f, f19 * 0.6f, fade);
        Dance.turn(body, f17, f18, f19, fade);
        Dance.turn(rightArm, f21, f25 + f18, f23, fade);
        Dance.turn(leftArm, f22, f26 + f18, f24, fade);
        Dance.turn(rightLeg, f27, f18 * 0.26f, f29, fade);
        Dance.turn(leftLeg, f28, f18 * 0.26f, f30, fade);
        float f37 = f16 - 0.54f * f10;
        head.x += f15 * fade;
        head.y += f37 * fade;
        body.x += f15 * fade;
        body.y += f37 * fade;
        float f38 = 5.0f - (float) Math.cos(f18);
        float f39 = 5.0f * s(f18);
        rightArm.x += f15 + f38 * fade;
        leftArm.x += f15 - f38 * fade;
        rightArm.z += f39 * fade;
        leftArm.z -= f39 * fade;
        rightArm.y += f37 - 5.0f * f19 * fade;
        leftArm.y += f37 + 5.0f * f19 * fade;
        rightLeg.x += f15 * fade;
        leftLeg.x += f15 * fade;
        rightLeg.y += f16 * fade;
        leftLeg.y += f16 * fade;
    }

    /**
     * Keeps the music loop in sync with the live dance: leaves the Emote
     * Music module off (or no dance) stops playback; a new dance starts its
     * track; a finished loop restarts after a short wait.
     */
    public static void tick() {
        Dance current = Dance.live;
        Minecraft mc = Minecraft.getInstance();
        if (current != null && mc.player == null) {
            current.setEnabled(false);
            current = null;
        }
        if (current != null && !current.isEnabled()) {
            current = null;
        }
        boolean songsOn = ModuleManager.byId("emote-music") != null && ModuleManager.byId("emote-music").isEnabled();
        SoundManager sounds = mc.getSoundManager();
        if (!songsOn) {
            if (StreamHud.sound != null) {
                sounds.stop(StreamHud.sound);
                StreamHud.sound = null;
            }
            StreamHud.last = null;
            return;
        }
        if (current == null && StreamHud.last == null && StreamHud.sound == null) {
            return;
        }
        if (current == StreamHud.last && current != null && start == current.start && StreamHud.sound != null) {
            wait--;
            if (wait > 0) {
                return;
            }
            // The original asks whether the loop finished and restarts it;
            // 26.2's SoundManager has no isPlaying query, so restart here.
            wait = 60;
            sounds.stop(StreamHud.sound);
            startLoop(current, sounds);
            return;
        }
        if (StreamHud.sound != null) {
            sounds.stop(StreamHud.sound);
        }
        StreamHud.sound = null;
        StreamHud.last = current;
        if (current == null) {
            return;
        }
        start = current.start;
        wait = 60;
        startLoop(current, sounds);
    }

    private static void startLoop(Dance dance, SoundManager sounds) {
        SoundEvent event = BuiltInRegistries.SOUND_EVENT.get(
                Identifier.fromNamespaceAndPath("soberbeats", song(dance)))
                .map(ref -> ref.value())
                .orElseGet(() -> SoundEvent.createVariableRangeEvent(
                        Identifier.fromNamespaceAndPath("soberbeats", song(dance))));
        StreamHud.sound = SimpleSoundInstance.forUI(event, 1.0f);
        sounds.play(StreamHud.sound);
    }
}
