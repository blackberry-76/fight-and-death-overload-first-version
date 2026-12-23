package com.blackberry.fadversion2.client.vfx;

import com.blackberry.fadversion2.network.FadVfxPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.Random;

/**
 * Client-side VFX manager：畫面震動 / 暈映 / 閃白。
 * 從 FadClientGameEvents 呼叫 tick() 和 render()。
 */
public class FadVfxManager {

    private static final Random RAND = new Random();

    // ── Shake ────────────────────────────────────────────────────
    private static int   shakeTimer     = 0;
    private static float shakeIntensity = 0f;
    private static float shakeOffsetX   = 0f;
    private static float shakeOffsetY   = 0f;

    // ── Vignette ─────────────────────────────────────────────────
    private static int   vignetteTimer     = 0;
    private static float vignetteIntensity = 0f;
    private static int   vignetteColor     = 0;  // RGB (no alpha)

    // ── Flash ────────────────────────────────────────────────────
    private static int flashTimer = 0;

    // ── Packet Handler ───────────────────────────────────────────
    public static void handleVfxPacket(FadVfxPayload payload, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            switch (payload.vfxType()) {
                case FadVfxPayload.SHAKE -> {
                    shakeIntensity = payload.intensity();
                    shakeTimer     = payload.durationTicks();
                }
                case FadVfxPayload.VIGNETTE -> {
                    vignetteIntensity = payload.intensity();
                    vignetteTimer     = payload.durationTicks();
                    vignetteColor     = payload.color() & 0x00FFFFFF; // 只取 RGB
                }
                case FadVfxPayload.FLASH -> {
                    flashTimer = payload.durationTicks();
                }
            }
        });
    }

    // ── Tick ──────────────────────────────────────────────────────
    public static void tick() {
        if (shakeTimer > 0) {
            shakeTimer--;
            // 震動幅度隨時間衰減
            float t = (float) shakeTimer / Math.max(shakeTimer + 1, 1);
            shakeOffsetX = (RAND.nextFloat() - 0.5f) * 2f * shakeIntensity * t;
            shakeOffsetY = (RAND.nextFloat() - 0.5f) * 2f * shakeIntensity * t;
        } else {
            shakeOffsetX = 0f;
            shakeOffsetY = 0f;
        }

        if (vignetteTimer > 0) vignetteTimer--;
        if (flashTimer > 0)    flashTimer--;
    }

    // ── Camera Shake（從 ViewportEvent.ComputeCameraAngles 呼叫）──
    public static float getShakeYaw()   { return shakeOffsetX; }
    public static float getShakePitch() { return shakeOffsetY; }
    public static boolean isShaking()   { return shakeTimer > 0; }

    // ── Overlay Render（從 RenderGuiLayerEvent 呼叫）──────────────
    public static void render(GuiGraphics gui) {
        int w = gui.guiWidth();
        int h = gui.guiHeight();

        // ── Vignette ─────────────────────────────────────────
        if (vignetteTimer > 0) {
            // alpha 隨時間衰減
            float alpha = Math.min(1f, vignetteTimer / 10f) * vignetteIntensity;
            int a = (int)(alpha * 200); // 最高 200/255 透明度
            if (a > 0) {
                int argb = (a << 24) | vignetteColor;

                // 四邊暈映條
                int edgeW = w / 4;
                int edgeH = h / 4;
                // 左
                gui.fill(0, 0, edgeW, h, argb);
                // 右
                gui.fill(w - edgeW, 0, w, h, argb);
                // 上（不重疊角落）
                gui.fill(edgeW, 0, w - edgeW, edgeH, argb);
                // 下
                gui.fill(edgeW, h - edgeH, w - edgeW, h, argb);
            }
        }

        // ── Flash ────────────────────────────────────────────
        if (flashTimer > 0) {
            float alpha = (float) flashTimer / 5f; // 快速衰減
            if (alpha > 1f) alpha = 1f;
            int a = (int)(alpha * 255);
            gui.fill(0, 0, w, h, (a << 24) | 0xFFFFFF);
        }
    }
}
