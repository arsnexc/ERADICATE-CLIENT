package io.eradicate.client.module;

import java.util.ArrayList;
import java.util.List;

/**
 * Registry of the ported module classes, in the original client's
 * registration order (catalogue order). Each entry is a real module class
 * reconstructed from the client — settings, defaults and behaviour come
 * from the class itself. {@code tools/modgen.py} reports parity between
 * this registry and {@code ui/src/data/modules.json}.
 */
public final class Modules {

    private Modules() {
    }

    public static List<ClientModule> all() {
        List<ClientModule> out = new ArrayList<>();
        out.add(new dev.sober.modules.AutoTool());
        out.add(new dev.sober.gui.MenuOptions());
        out.add(new dev.sober.modules.sc.NameProtect());
        out.add(new dev.sober.modules.sc.ScClock());
        out.add(new dev.sober.modules.sc.ScCoords());
        out.add(new dev.sober.modules.sc.ScEffects());
        out.add(new dev.sober.modules.sc.ScFps());
        out.add(new dev.sober.modules.sc.ScModuleList());
        out.add(new dev.sober.modules.sc.ScPing());
        out.add(new dev.sober.modules.sc.ScSpeed());
        out.add(new dev.sober.modules.sc.ScTps());
        out.add(new dev.sober.modules.sc.ScWatermark());
        dusk.cord.ClientWidgets widgets = new dusk.cord.ClientWidgets();
        out.add(widgets.hud);
        out.add(widgets.fps);
        out.add(widgets.coords);
        out.add(widgets.cps);
        out.add(widgets.keyboard);
        out.add(widgets.creamy);
        out.add(dusk.Dance.kick);
        out.add(dusk.Dance.bounce);
        out.add(dusk.Dance.wave);
        out.add(dusk.Dance.slide);
        for (dusk.Dance move : dusk.Choreo.moves) {
            out.add(move);
        }
        out.add(new dusk.StreamHud.Songs());
        out.add(new dev.sober.modules.AutoJump());
        out.add(new dev.sober.modules.Criticals());
        out.add(new dev.sober.modules.EntitySpeed());
        out.add(new dev.sober.modules.FlySpeed());
        out.add(new dev.sober.modules.NoFall());
        out.add(new dev.sober.modules.NoJumpDelay());
        out.add(new dev.sober.modules.Reach());
        out.add(new dev.sober.modules.Sneak());
        out.add(new dev.sober.modules.Spider());
        out.add(new dev.sober.modules.Sprint());
        out.add(new dev.sober.modules.TridentBoost());
        out.add(new dev.sober.modules.Velocity());
        out.add(new dev.sober.modules.ClickTp());
        out.add(new dev.sober.modules.Fly());
        out.add(new dev.sober.modules.Speed());
        out.add(new dev.sober.modules.AutoWalk());
        out.add(new dev.sober.modules.BoatNoclip());
        out.add(new dev.sober.modules.SpeedMine());
        out.add(new dev.sober.modules.Jesus());
        out.add(new dev.sober.modules.KillAura());
        out.add(new dev.sober.modules.Boatfly());
        out.add(new dev.sober.modules.EntityControl());
        out.add(new dev.sober.modules.ElytraFly());
        out.add(new dev.sober.modules.ElytraSwap());
        out.add(new dev.sober.combat.TotemOffhandModule());
        out.add(new dev.sober.combat.StaticHitBoxesModule());
        out.add(new dev.sober.combat.HitBoxModule());
        out.add(new dev.sober.combat.NoHitDelayModule());
        out.add(new dev.sober.combat.AutoInvTotemModule());
        out.add(new dev.sober.combat.HoverTotemModule());
        out.add(new dev.sober.combat.CrystalOptimizerModule());
        out.add(new dev.sober.combat.AutoTotemModule());
        out.add(new dev.sober.combat.AimAssistModule());
        out.add(new dev.sober.combat.TriggerBotModule());
        out.add(new dev.sober.combat.AutoCrystalModule());
        out.add(new dev.sober.combat.AutoHitCrystalModule());
        out.add(new dev.sober.combat.AutoDoubleHandModule());
        out.add(new dev.sober.combat.AutoJumpResetModule());
        out.add(new dev.sober.combat.AnchorMacroModule());
        out.add(new dev.sober.combat.DoubleAnchorModule());
        out.add(new dev.sober.combat.MaceSwapModule());
        out.add(new dev.sober.combat.SpearSwapModule());
        out.add(new dev.sober.combat.ShieldBreakerModule());
        out.add(new dev.sober.combat.ElytraSwapModule());
        out.add(new dev.sober.combat.MaceBomberModule());
        out.add(new dev.sober.modules.FastUse());
        out.add(new dev.sober.modules.PlayerESP());
        out.add(new dev.sober.modules.SpawnerBeam());
        out.add(dusk.Cameras.fly());
        out.add(dusk.Cameras.look());
        out.add(new dev.sober.modules.AutoMine());
        out.add(new dev.sober.modules.Gamble());
        out.add(new dev.sober.modules.HomeReset());
        out.add(new dev.sober.modules.AutoLog());
        out.add(new dev.sober.modules.AutoReconnect());
        out.add(new dev.sober.modules.KeyHomesetter());
        out.add(new dev.sober.modules.AutoSell());
        out.add(new dev.sober.modules.RelogMethod());
        out.add(new dev.sober.modules.RtpMethod());
        out.add(new dev.sober.modules.StaffLive());
        out.add(new dev.sober.modules.FakePay());
        out.add(new dev.sober.modules.FakeStats());
        out.add(new dev.sober.modules.PanicPay());
        out.add(new dev.sober.modules.AuctionSniper());
        out.add(new dev.sober.modules.AutoShop());
        out.add(new dusk.Fullbright());
        out.add(new dusk.Wave());
        out.add(new dusk.Atmosphere());
        out.add(new dev.sober.modules.LightFinder());
        out.add(new dusk.PlayerTools.Roles());
        out.add(new dusk.PlayerTools.Fire());
        out.add(new dusk.CreamyKeys());
        out.add(new dusk.Wardrobe());
        out.add(new dusk.cord.ClearView());
        dusk.cord.FieldKit kit = new dusk.cord.FieldKit();
        out.add(kit.storage);
        out.add(kit.blocks);
        out.add(kit.debug);
        out.add(kit.activity);
        out.add(new dusk.ItemGlow());
        out.add(new dusk.Plates());
        out.add(new dusk.optics.VisualTrio.Tiny());
        out.add(new dusk.optics.VisualTrio.Fire());
        out.add(new dusk.optics.VisualTrio.Aspect());
        out.add(new dusk.optics.VisualTrio.Particles());
        dusk.Dusk.registerAll(out);
        out.add(new dusk.cord.CordFinder());
        out.add(new dev.sober.gui.ConfigPanel());
        out.add(new dev.sober.modules.NetheriteFinder());
        out.add(new dev.sober.modules.SusChunks());
        return out;
    }
}
