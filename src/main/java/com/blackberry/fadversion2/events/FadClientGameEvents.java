package com.blackberry.fadversion2.events;

import com.blackberry.fadversion2.BlackberryFadversion2;
import com.blackberry.fadversion2.client.hud.FadHudManager;
import com.blackberry.fadversion2.client.hud.FadSkillHudManager;
import com.blackberry.fadversion2.client.vfx.FadVfxManager;
import com.blackberry.fadversion2.network.SpyglassPayload;
import com.finderfeed.fdlib.systems.cutscenes.CutsceneCameraHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;

@EventBusSubscriber(modid = BlackberryFadversion2.MOD_ID, value = Dist.CLIENT)
public class FadClientGameEvents {

    private static boolean wasCutsceneActive = false;

    // ── Spyglass ─────────────────────────────────────────────────
    private static boolean spyglassEnabled = false;
    private static float   currentZoom     = 1.0f;
    private static final float ZOOM_TARGET = 0.1f;
    private static final float ZOOM_SPEED  = 0.5f;

    // ── Packet handlers ──────────────────────────────────────────
    public static void handleSpyglassPacket(SpyglassPayload payload, IPayloadContext ctx) {
        ctx.enqueueWork(() -> spyglassEnabled = payload.enable());
    }

    // ── Client Tick ───────────────────────────────────────────────
    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        // Cutscene 結束處理
        boolean isCutsceneActive = CutsceneCameraHandler.isCutsceneActive();
        if (wasCutsceneActive && !isCutsceneActive) {
            var player = Minecraft.getInstance().player;
            if (player != null) {
                player.setForcedPose(null);
                player.setPose(Pose.STANDING);
                player.setShiftKeyDown(false);
                player.connection.send(new ServerboundPlayerCommandPacket(
                        player, ServerboundPlayerCommandPacket.Action.RELEASE_SHIFT_KEY));
            }
        }
        wasCutsceneActive = isCutsceneActive;

        // HUD tick
        FadHudManager.tick();
        FadSkillHudManager.tick();

        // VFX tick
        FadVfxManager.tick();
    }

    // ── FOV（Spyglass）───────────────────────────────────────────
    @SubscribeEvent
    public static void onComputeFov(ViewportEvent.ComputeFov event) {
        float target = spyglassEnabled ? ZOOM_TARGET : 1.0f;
        currentZoom = Mth.lerp(ZOOM_SPEED, currentZoom, target);
        if (Math.abs(currentZoom - target) < 0.001f) currentZoom = target;
        if (currentZoom < 0.999f) event.setFOV(event.getFOV() * currentZoom);
    }

    // ── VFX Shake（每幀）─────────────────────────────────────────
    @SubscribeEvent
    public static void onCameraSetup(ViewportEvent.ComputeCameraAngles event) {
        if (FadVfxManager.isShaking()) {
            event.setYaw(event.getYaw() + FadVfxManager.getShakeYaw());
            event.setPitch(event.getPitch() + FadVfxManager.getShakePitch());
        }
    }

    // ── VFX + HUD Overlay 渲染 ──────────────────────────────────
    @SubscribeEvent
    public static void onRenderGuiPost(RenderGuiLayerEvent.Post event) {
        FadVfxManager.render(event.getGuiGraphics());
        FadHudManager.render(event.getGuiGraphics());
        FadSkillHudManager.render(event.getGuiGraphics());
    }
}