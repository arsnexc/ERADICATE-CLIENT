package dev.sober.combat;

/**
 * Keep other players at standing dimensions. The effect itself lives in
 * the original's entity-dimension hooks; this module's presence is what
 * {@code Combat.standing()} queries.
 */
public final class StaticHitBoxesModule extends SoberModule {

    public StaticHitBoxesModule() {
        super("Static Hit Boxes", "Keep other players at standing dimensions");
    }
}
