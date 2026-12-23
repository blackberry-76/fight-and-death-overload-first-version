package com.blackberry.fadversion2.client.hud;

import com.blackberry.fadversion2.network.FadHudPayload;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.*;

public class FadHudManager {

    // ── 貼圖路徑 ──────────────────────────────────────────────────
    private static final ResourceLocation TEX_BG =
            ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/hud/loading_bg.png");
    private static final ResourceLocation TEX_FILL =
            ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/hud/loading_fill.png");

    // ── Loading bar 狀態 ──────────────────────────────────────────
    private static int loadingTotalTicks = 0;
    private static int loadingRemaining  = 0;
    private static final int BAR_TEX_W = 128;
    private static final int BAR_TEX_H = 8;

    // ── Image 狀態 ────────────────────────────────────────────────
    private static ResourceLocation imageTex     = null;
    private static float            imageWRatio  = 0f;
    private static float            imageHRatio  = 0f;
    private static float            imageOffsetX = 0f;
    private static float            imageOffsetY = 0f;
    private static int              imageRemaining = 0;

    // ── Team HUD 資料（server 推送過來的）────────────────────────
    // key = playerName, value = [hpRatio, manaRatio, isDead(0/1)]
    private static final Map<String, float[]> teamData    = new LinkedHashMap<>();
    private static final String               TEAM_NAME   = "player";

    // ── Team HUD 常數 ─────────────────────────────────────────────
    private static final int ENTRY_H   = 16;
    private static final int FACE_SIZE = 12;
    private static final int BAR_W     = 60;
    private static final int BAR_H     = 5;
    private static final int START_X   = 4;
    private static final int START_Y   = 4;

    // ── 接收封包 ──────────────────────────────────────────────────
    public static void handleHudPacket(FadHudPayload payload, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            switch (payload.hudType()) {
                case FadHudPayload.LOADING -> {
                    loadingTotalTicks = payload.intVal();
                    loadingRemaining  = payload.intVal();
                }
                case FadHudPayload.IMAGE -> {
                    String path = payload.text1();
                    if (path.contains(":")) {
                        String[] parts = path.split(":", 2);
                        imageTex = ResourceLocation.fromNamespaceAndPath(parts[0], parts[1]);
                    } else {
                        String p = path.startsWith("textures/") ? path : "textures/hud/" + path;
                        if (!p.endsWith(".png")) p = p + ".png";
                        imageTex = ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", p);
                    }
                    imageWRatio    = payload.fVal1();
                    imageHRatio    = payload.fVal2();
                    imageOffsetX   = payload.fVal3();
                    imageOffsetY   = payload.fVal4();
                    imageRemaining = payload.intVal();
                }
                case FadHudPayload.TEAM_UPDATE -> {
                    // fVal3 = -1 代表該玩家離線，移除資料
                    if (payload.fVal3() == -1f) {
                        teamData.remove(payload.text1());
                    } else {
                        teamData.put(payload.text1(), new float[]{ payload.fVal1(), payload.fVal2(), payload.fVal3() });
                    }
                }
            }
        });
    }

    // ── Tick ──────────────────────────────────────────────────────
    public static void tick() {
        if (loadingRemaining > 0) loadingRemaining--;
        if (imageRemaining  > 0) imageRemaining--;
    }

    // ── Render ────────────────────────────────────────────────────
    public static void render(GuiGraphics gui) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        int sw = gui.guiWidth();
        int sh = gui.guiHeight();

        // ── Team HUD ──────────────────────────────────────────────
        renderTeamHud(gui, mc);

        // ── Loading bar ───────────────────────────────────────────
        if (loadingRemaining > 0 && loadingTotalTicks > 0) {
            float progress = (float) loadingRemaining / loadingTotalTicks;
            int barW  = BAR_TEX_W;
            int barH  = BAR_TEX_H;
            int barX  = (sw - barW) / 2;
            int barY  = sh / 2 + 20;
            int fillW = Math.max(1, (int)(barW * progress));

            RenderSystem.enableBlend();
            gui.enableScissor(barX, barY, barX + fillW, barY + barH);
            gui.blit(TEX_FILL, barX, barY, 0, 0.0f, 0.0f, barW, barH, BAR_TEX_W, BAR_TEX_H);
            gui.disableScissor();
            gui.blit(TEX_BG, barX, barY, 0, 0.0f, 0.0f, barW, barH, BAR_TEX_W, BAR_TEX_H);
            RenderSystem.disableBlend();

            float remainSec = loadingRemaining / 20f;
            String secText  = String.format("%.1fs", remainSec);
            int textW       = mc.font.width(secText);
            gui.drawString(mc.font, secText,
                    (sw - textW) / 2, barY + barH + 4, 0xFFFFFFFF, true);
        }

        // ── Image ─────────────────────────────────────────────────
        if (imageRemaining > 0 && imageTex != null) {
            int imgW = (int)(imageWRatio * sw);
            int imgH = (int)(imageHRatio * sh);
            int imgX = (sw - imgW) / 2 + (int)(imageOffsetX * sw);
            int imgY = (sh - imgH) / 2 + (int)(imageOffsetY * sh);

            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            gui.blit(imageTex, imgX, imgY, 0, 0.0f, 0.0f, imgW, imgH, imgW, imgH);
            RenderSystem.disableBlend();
        }
    }

    // ── Team HUD 渲染 ─────────────────────────────────────────────
    private static void renderTeamHud(GuiGraphics gui, Minecraft mc) {
        if (teamData.isEmpty()) return;

        // 本地玩家必須在 team=player
        if (mc.level == null) return;
        Scoreboard scoreboard = mc.level.getScoreboard();
        PlayerTeam myTeam     = scoreboard.getPlayersTeam(mc.player.getScoreboardName());
        if (myTeam == null || !myTeam.getName().equals(TEAM_NAME)) return;

        // 自己排第一
        String selfName = mc.player.getScoreboardName();
        List<String> order = new ArrayList<>();
        if (teamData.containsKey(selfName)) order.add(selfName);
        teamData.keySet().stream()
                .filter(n -> !n.equals(selfName))
                .sorted()
                .forEach(order::add);

        // 左中對齊：從螢幕中間往上推半個 HUD 高度
        int totalH = order.size() * ENTRY_H;
        int y = (gui.guiHeight() - totalH) / 2;
        for (String name : order) {
            float[] data      = teamData.get(name);
            float   hpRatio   = data[0];
            float   manaRatio = data[1];
            boolean isDead    = data.length > 2 && data[2] == 1f;

            // 死亡時用灰色，否則正常顏色
            int hpColor   = isDead ? 0xFF666666 : 0xFFFF3333;
            int manaColor = isDead ? 0xFF666666 : 0xFF1296C9;

            // ── 頭像 ──────────────────────────────────────────────
            PlayerInfo info = mc.getConnection() != null
                    ? mc.getConnection().getPlayerInfo(name) : null;
            if (info != null) {
                ResourceLocation skin = info.getSkin().texture();
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                // 死亡時頭像套灰色 tint
                if (isDead) {
                    RenderSystem.setShaderColor(0.4f, 0.4f, 0.4f, 1f);
                }
                gui.blit(skin, START_X, y, FACE_SIZE, FACE_SIZE, 8f, 8f, 8, 8, 64, 64);
                gui.blit(skin, START_X, y, FACE_SIZE, FACE_SIZE, 40f, 8f, 8, 8, 64, 64);
                RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
                RenderSystem.disableBlend();
            } else {
                gui.fill(START_X, y, START_X + FACE_SIZE, y + FACE_SIZE, isDead ? 0xFF444444 : 0xFF888888);
            }

            int barX  = START_X + FACE_SIZE + 3;
            int barY1 = y + 1;
            int barY2 = y + FACE_SIZE - BAR_H;

            renderBar(gui, barX, barY1, hpRatio,   hpColor);
            renderBar(gui, barX, barY2, manaRatio, manaColor);

            y += ENTRY_H;
        }
    }

    // ── 渲染一條 bar ──────────────────────────────────────────────
    private static void renderBar(GuiGraphics gui, int x, int y, float ratio, int color) {
        int fillW = Math.max(0, (int)(BAR_W * ratio));
        gui.fill(x, y, x + BAR_W, y + BAR_H, 0xFF222222);
        if (fillW > 0) {
            gui.fill(x, y, x + fillW, y + BAR_H, color);
        }
        gui.renderOutline(x, y, BAR_W, BAR_H, 0xFF444444);
    }
}
