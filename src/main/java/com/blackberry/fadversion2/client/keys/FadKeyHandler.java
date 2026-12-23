package com.blackberry.fadversion2.client.keys;

import com.blackberry.fadversion2.BlackberryFadversion2;
import com.blackberry.fadversion2.client.gui.FadKeyScreen;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = BlackberryFadversion2.MOD_ID, value = Dist.CLIENT)
public class FadKeyHandler {

    public static KeyMapping openPanelKey;

    public static void registerKeys(RegisterKeyMappingsEvent event) {
        openPanelKey = new KeyMapping(
                "key.blackberry_fadversion2.open_panel",
                GLFW.GLFW_KEY_K,
                "key.categories.blackberry_fadversion2"
        );
        event.register(openPanelKey);
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        var mc = Minecraft.getInstance();
        if (mc.player == null) return;

        while (openPanelKey != null && openPanelKey.consumeClick()) {
            mc.setScreen(new FadKeyScreen());
        }

        if (mc.screen != null) return;

        for (FadKeySlot slot : FadKeyConfig.slots) {
            if (slot.keyCode < 0) continue;

            // 主鍵 OR 替代鍵，任一按下就算 isDown
            boolean isDown = isKeyDown(mc, slot.keyCode, slot.isMouse)
                    || (slot.altKeyCode >= 0 && isKeyDown(mc, slot.altKeyCode, slot.altIsMouse));

            if (isDown) {
                slot.holdTicks++;

                if (slot.holdTicks == slot.holdThreshold
                        && slot.longCommand != null
                        && !slot.longCommand.isBlank()) {
                    executeCommand(mc, slot.longCommand);
                }
            } else if (slot.wasDown) {
                if (slot.holdTicks < slot.holdThreshold
                        && slot.shortCommand != null
                        && !slot.shortCommand.isBlank()) {
                    executeCommand(mc, slot.shortCommand);
                }
                slot.holdTicks = 0;
            }

            slot.wasDown = isDown;
        }
    }

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        var mc = Minecraft.getInstance();
        if (mc.player == null || mc.screen != null) return;

        FadKeySlot charging = null;
        for (FadKeySlot slot : FadKeyConfig.slots) {
            if (slot.holdTicks > 5
                    && slot.holdTicks < slot.holdThreshold
                    && slot.longCommand != null
                    && !slot.longCommand.isBlank()
                    && slot.holdThreshold > 0) {
                charging = slot;
                break;
            }
        }
        if (charging == null) return;

        float progress = Mth.clamp(charging.holdTicks / (float) charging.holdThreshold, 0f, 1f);

        int screenW = mc.getWindow().getGuiScaledWidth();
        int screenH = mc.getWindow().getGuiScaledHeight();
        int cx = screenW / 2;
        int cy = screenH / 2;

        drawArc(event.getGuiGraphics(), cx, cy, 14, progress, 0xFF00DDFF);
    }

    private static void drawArc(
            net.minecraft.client.gui.GuiGraphics graphics,
            int cx, int cy, int radius, float progress, int color) {
        int totalSegments = 64;
        int drawn = Mth.clamp((int)(totalSegments * progress), 0, totalSegments);
        for (int i = 0; i < drawn; i++) {
            float angle = (float)(Math.PI * 2 * i / totalSegments) - (float)(Math.PI / 2);
            int px = (int)(cx + Math.cos(angle) * radius);
            int py = (int)(cy + Math.sin(angle) * radius);
            graphics.fill(px - 1, py - 1, px + 1, py + 1, color);
        }
    }

    // 統一判斷：鍵盤用 glfwGetKey，滑鼠用 glfwGetMouseButton
    public static boolean isKeyDown(Minecraft mc, int code, boolean isMouse) {
        long window = mc.getWindow().getWindow();
        if (isMouse) {
            return GLFW.glfwGetMouseButton(window, code) == GLFW.GLFW_PRESS;
        } else {
            return GLFW.glfwGetKey(window, code) == GLFW.GLFW_PRESS;
        }
    }

    // 把 GLFW mouse button code 轉成顯示名稱
    public static String getMouseButtonName(int code) {
        return switch (code) {
            case GLFW.GLFW_MOUSE_BUTTON_LEFT   -> "滑鼠左鍵";
            case GLFW.GLFW_MOUSE_BUTTON_RIGHT  -> "滑鼠右鍵";
            case GLFW.GLFW_MOUSE_BUTTON_MIDDLE -> "滑鼠中鍵";
            case GLFW.GLFW_MOUSE_BUTTON_4      -> "滑鼠側鍵4";
            case GLFW.GLFW_MOUSE_BUTTON_5      -> "滑鼠側鍵5";
            case GLFW.GLFW_MOUSE_BUTTON_6      -> "滑鼠側鍵6";
            case GLFW.GLFW_MOUSE_BUTTON_7      -> "滑鼠側鍵7";
            case GLFW.GLFW_MOUSE_BUTTON_8      -> "滑鼠側鍵8";
            default -> "MOUSE_" + code;
        };
    }

    private static void executeCommand(Minecraft mc, String command) {
        String cmd = command.startsWith("/") ? command.substring(1) : command;
        mc.player.connection.sendCommand(cmd);
    }
}
