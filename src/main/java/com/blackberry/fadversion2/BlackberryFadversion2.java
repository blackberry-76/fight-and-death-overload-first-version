package com.blackberry.fadversion2;

import com.blackberry.fadversion2.commands.FadCommands;
import com.blackberry.fadversion2.events.ModEvents;
import com.blackberry.fadversion2.network.FadHudPayload;
import com.blackberry.fadversion2.network.FadMeleeSwingPayload;
import com.blackberry.fadversion2.network.FadSkillHudPayload;
import com.blackberry.fadversion2.network.FadVfxPayload;
import com.blackberry.fadversion2.network.SpyglassPayload;
import com.blackberry.fadversion2.registry.EntityRegistry;
import com.blackberry.fadversion2.registry.ItemRegistry;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import com.blackberry.fadversion2.registry.CurioItemRegistry;

@Mod(BlackberryFadversion2.MOD_ID)
public class BlackberryFadversion2 {
    public static final String MOD_ID = "blackberry_fadversion2";

    public BlackberryFadversion2(IEventBus modEventBus) {
        EntityRegistry.register(modEventBus);
        ItemRegistry.register(modEventBus);
        CurioItemRegistry.register(modEventBus);
        modEventBus.addListener(ModEvents::registerAttributes);
        NeoForge.EVENT_BUS.register(FadCommands.class);

        modEventBus.addListener((RegisterPayloadHandlersEvent event) -> {
            var r = event.registrar("1");

            r.playToClient(SpyglassPayload.TYPE,    SpyglassPayload.STREAM_CODEC,
                    BlackberryFadversion2::handleSpyglassClient);
            r.playToClient(FadHudPayload.TYPE,      FadHudPayload.STREAM_CODEC,
                    BlackberryFadversion2::handleHudClient);
            r.playToClient(FadVfxPayload.TYPE,      FadVfxPayload.STREAM_CODEC,
                    BlackberryFadversion2::handleVfxClient);
            r.playToClient(FadMeleeSwingPayload.TYPE, FadMeleeSwingPayload.STREAM_CODEC,
                    BlackberryFadversion2::handleMeleeSwingClient);
            r.playToClient(FadSkillHudPayload.TYPE, FadSkillHudPayload.STREAM_CODEC,
                    BlackberryFadversion2::handleSkillHudClient);
        });
    }

    private static void handleSpyglassClient(SpyglassPayload payload, IPayloadContext ctx) {
        try {
            Class.forName("com.blackberry.fadversion2.events.FadClientGameEvents")
                    .getMethod("handleSpyglassPacket", SpyglassPayload.class, IPayloadContext.class)
                    .invoke(null, payload, ctx);
        } catch (Exception ignored) {}
    }

    private static void handleHudClient(FadHudPayload payload, IPayloadContext ctx) {
        try {
            Class.forName("com.blackberry.fadversion2.client.hud.FadHudManager")
                    .getMethod("handleHudPacket", FadHudPayload.class, IPayloadContext.class)
                    .invoke(null, payload, ctx);
        } catch (Exception ignored) {}
    }

    private static void handleVfxClient(FadVfxPayload payload, IPayloadContext ctx) {
        try {
            Class.forName("com.blackberry.fadversion2.client.vfx.FadVfxManager")
                    .getMethod("handleVfxPacket", FadVfxPayload.class, IPayloadContext.class)
                    .invoke(null, payload, ctx);
        } catch (Exception ignored) {}
    }

    private static void handleMeleeSwingClient(FadMeleeSwingPayload payload, IPayloadContext ctx) {
        try {
            Class.forName("com.blackberry.fadversion2.client.vfx.FadMeleeSwingManager")
                    .getMethod("handleMeleeSwingPacket", FadMeleeSwingPayload.class, IPayloadContext.class)
                    .invoke(null, payload, ctx);
        } catch (Exception ignored) {}
    }

    private static void handleSkillHudClient(FadSkillHudPayload payload, IPayloadContext ctx) {
        try {
            Class.forName("com.blackberry.fadversion2.client.hud.FadSkillHudManager")
                    .getMethod("handleSkillHudPacket", FadSkillHudPayload.class, IPayloadContext.class)
                    .invoke(null, payload, ctx);
        } catch (Exception ignored) {}
    }
}