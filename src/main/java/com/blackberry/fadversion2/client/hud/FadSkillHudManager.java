package com.blackberry.fadversion2.client.hud;

import com.blackberry.fadversion2.network.FadSkillHudPayload;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class FadSkillHudManager {

    private static final ResourceLocation TEX_CIRCLE =
            ResourceLocation.fromNamespaceAndPath(
                    "blackberry_fadversion2", "textures/hud/skill_circle.png");
    private static final int CIRCLE_PNG = 64; // skill_circle.png 確認是 64x64

    // 動態快取每個 icon value 的 PNG 實際大小
    // key = scoreValue, value = PNG 邊長（假設正方形）
    private static final Map<Integer, Integer> iconSizeCache = new HashMap<>();

    private static final int[] iconValues        = { 0, 0, 0, 0, 0 };
    private static final int[] cooldownTotal     = new int[5];
    private static final int[] cooldownRemaining = new int[5];

    private static final int HIDE_VALUE            = 10000;
    private static final int SLOT_SIZE             = 24;
    private static final int SLOT_GAP              = 4;
    private static final int PASSIVE_GAP           = 10;
    private static final int COLOR_COOLDOWN_OVERLAY = 0x99000000;
    private static final int COLOR_COOLDOWN_TEXT    = 0xFFFFFFFF;

    public static void handleSkillHudPacket(FadSkillHudPayload payload, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            int slot = payload.slot();
            if (slot < 0 || slot >= 5) return;
            if (payload.hudType() == FadSkillHudPayload.SKILL_ICON_UPDATE) {
                iconValues[slot] = payload.intVal();
            } else if (payload.hudType() == FadSkillHudPayload.SKILL_COOLDOWN) {
                cooldownTotal[slot]     = payload.totalTicks();
                cooldownRemaining[slot] = payload.remainingTicks();
            }
        });
    }

    public static void tick() {
        for (int i = 0; i < 5; i++) {
            if (cooldownRemaining[i] > 0) cooldownRemaining[i]--;
        }
    }

    public static void render(GuiGraphics gui) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        int sw = gui.guiWidth();
        int sh = gui.guiHeight();
        int x  = sw - SLOT_SIZE - 6;

        int totalH = 4 * SLOT_SIZE + 3 * SLOT_GAP + PASSIVE_GAP + SLOT_SIZE;
        int startY = (sh - totalH) / 2;

        for (int i = 0; i < 4; i++) {
            renderSlot(gui, mc, x, startY + i * (SLOT_SIZE + SLOT_GAP), i);
        }
        renderSlot(gui, mc, x, startY + 4 * (SLOT_SIZE + SLOT_GAP) + PASSIVE_GAP, 4);
    }

    private static void renderSlot(GuiGraphics gui, Minecraft mc,
                                   int x, int y, int slotIndex) {
        int scoreValue = iconValues[slotIndex];
        if (scoreValue == HIDE_VALUE) return;

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);

        // 1. 技能圖示（先畫，在下層）
        if (scoreValue > 0) {
            ResourceLocation iconLoc = ResourceLocation.fromNamespaceAndPath(
                    "minecraft", "textures/item/role_icon/" + scoreValue + ".png");

            // 取得 PNG 實際解析度（只在第一次讀，之後快取）
            int pngSize = getPngSize(mc, iconLoc, scoreValue);

            gui.blit(iconLoc,
                    x, y,              // 目標位置
                    SLOT_SIZE, SLOT_SIZE, // destW, destH → 縮放到 SLOT_SIZE
                    0f, 0f,            // u, v
                    pngSize, pngSize,  // srcW, srcH（取樣整張 PNG）
                    pngSize, pngSize); // texW, texH（PNG 實際解析度）
        }

        // 2. 外框（後畫，蓋在圖示上層）
        gui.blit(TEX_CIRCLE,
                x, y,
                SLOT_SIZE, SLOT_SIZE,
                0f, 0f,
                CIRCLE_PNG, CIRCLE_PNG,
                CIRCLE_PNG, CIRCLE_PNG);

        // 3. 冷卻遮罩 + 秒數
        if (cooldownTotal[slotIndex] > 0 && cooldownRemaining[slotIndex] > 0) {
            float ratio = (float) cooldownRemaining[slotIndex] / cooldownTotal[slotIndex];
            int   maskH = Math.round(SLOT_SIZE * ratio);
            if (maskH > 0) {
                gui.fill(x, y, x + SLOT_SIZE, y + maskH, COLOR_COOLDOWN_OVERLAY);
            }

            float  remainSec = cooldownRemaining[slotIndex] / 20f;
            String secText   = String.format("%.1f", remainSec);
            int    textW     = mc.font.width(secText);
            gui.drawString(mc.font, secText,
                    x + (SLOT_SIZE - textW) / 2,
                    y + (SLOT_SIZE - mc.font.lineHeight) / 2,
                    COLOR_COOLDOWN_TEXT, true);
        }

        RenderSystem.disableBlend();
    }

    /**
     * 讀取 PNG 的實際像素大小，結果快取起來。
     * 使用 NativeImage.read() 從 ResourceManager 讀取，
     * 失敗時 fallback 64（最常見的尺寸）。
     */
    private static int getPngSize(Minecraft mc, ResourceLocation loc, int scoreValue) {
        if (iconSizeCache.containsKey(scoreValue)) {
            return iconSizeCache.get(scoreValue);
        }

        int size = 64; // fallback
        try {
            Optional<Resource> res = mc.getResourceManager().getResource(loc);
            if (res.isPresent()) {
                try (InputStream is = res.get().open()) {
                    NativeImage img = NativeImage.read(is);
                    size = img.getWidth(); // 假設正方形
                    img.close();
                }
            }
        } catch (Exception ignored) {}

        iconSizeCache.put(scoreValue, size);
        return size;
    }
}
