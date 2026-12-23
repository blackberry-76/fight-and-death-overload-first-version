package com.blackberry.fadversion2.client.gui;

import com.blackberry.fadversion2.client.keys.FadKeyConfig;
import com.blackberry.fadversion2.client.keys.FadKeyHandler;
import com.blackberry.fadversion2.client.keys.FadKeySlot;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

public class FadKeyScreen extends Screen {

    // 欄位寬度定義
    private static final int COL_KEY     = 60;  // 主鍵
    private static final int COL_ALT     = 60;  // 替代鍵
    private static final int COL_SHORT   = 110; // 短按指令
    private static final int COL_LONG    = 110; // 長按指令
    private static final int COL_TICK    = 32;  // Tick
    private static final int COL_DEL     = 16;  // ✕
    private static final int GAP         = 4;   // 欄間距
    private static final int ROW_H       = 24;
    private static final int TABLE_Y     = 54;
    private static final int FOOTER_H    = 40;
    private static final int PANEL_PAD   = 8;

    // 總寬 = 所有欄 + 間距
    private static final int TABLE_W =
            COL_KEY + GAP + COL_ALT + GAP + COL_SHORT + GAP + COL_LONG + GAP + COL_TICK + GAP + COL_DEL;

    private final List<FadKeySlot> editSlots;
    private int rebindingIndex    = -1;
    private int altRebindingIndex = -1;
    private int scrollOffset      = 0;

    public FadKeyScreen() {
        super(Component.literal("FAD 按鍵設定"));
        this.editSlots = deepCopy(FadKeyConfig.slots);
    }

    private FadKeyScreen(List<FadKeySlot> slots, int scroll) {
        super(Component.literal("FAD 按鍵設定"));
        this.editSlots    = slots;
        this.scrollOffset = scroll;
    }

    private static List<FadKeySlot> deepCopy(List<FadKeySlot> src) {
        List<FadKeySlot> out = new ArrayList<>();
        for (FadKeySlot s : src) {
            FadKeySlot c = new FadKeySlot();
            c.keyCode       = s.keyCode;
            c.keyName       = s.keyName;
            c.isMouse       = s.isMouse;
            c.altKeyCode    = s.altKeyCode;
            c.altKeyName    = s.altKeyName;
            c.altIsMouse    = s.altIsMouse;
            c.shortCommand  = s.shortCommand;
            c.longCommand   = s.longCommand;
            c.holdThreshold = s.holdThreshold;
            out.add(c);
        }
        return out;
    }

    private void refresh() {
        minecraft.setScreen(new FadKeyScreen(editSlots, scrollOffset));
    }

    // 計算 table 左邊起點（置中）
    private int tableX() {
        return (width - TABLE_W) / 2;
    }

    @Override
    protected void init() {
        int tx = tableX();

        // 各欄 x 起點
        int xKey   = tx;
        int xAlt   = xKey   + COL_KEY   + GAP;
        int xShort = xAlt   + COL_ALT   + GAP;
        int xLong  = xShort + COL_SHORT  + GAP;
        int xTick  = xLong  + COL_LONG   + GAP;
        int xDel   = xTick  + COL_TICK   + GAP;

        for (int i = 0; i < editSlots.size(); i++) {
            FadKeySlot slot = editSlots.get(i);
            int y = TABLE_Y + i * ROW_H - scrollOffset;
            if (y < TABLE_Y - ROW_H || y > height - FOOTER_H) continue;

            final int fi = i;

            // ── 主鍵 ──────────────────────────────────────────────
            addRenderableWidget(Button.builder(
                    Component.literal(slot.keyName),
                    btn -> {
                        rebindingIndex    = fi;
                        altRebindingIndex = -1;
                        btn.setMessage(Component.literal("..."));
                    }
            ).bounds(xKey, y, COL_KEY, 18).build());

            // ── 替代鍵 ────────────────────────────────────────────
            addRenderableWidget(Button.builder(
                    Component.literal(slot.altKeyCode < 0 ? "-" : slot.altKeyName),
                    btn -> {
                        altRebindingIndex = fi;
                        rebindingIndex    = -1;
                        btn.setMessage(Component.literal("..."));
                    }
            ).bounds(xAlt, y, COL_ALT, 18).build());

            // ── 短按指令 ──────────────────────────────────────────
            EditBox shortBox = new EditBox(font, xShort, y, COL_SHORT, 18, Component.empty());
            shortBox.setMaxLength(200);
            shortBox.setValue(slot.shortCommand);
            shortBox.setResponder(text -> slot.shortCommand = text);
            shortBox.setHint(Component.literal("短按"));
            addRenderableWidget(shortBox);

            // ── 長按指令 ──────────────────────────────────────────
            EditBox longBox = new EditBox(font, xLong, y, COL_LONG, 18, Component.empty());
            longBox.setMaxLength(200);
            longBox.setValue(slot.longCommand);
            longBox.setResponder(text -> slot.longCommand = text);
            longBox.setHint(Component.literal("長按"));
            addRenderableWidget(longBox);

            // ── Tick 閾值 ─────────────────────────────────────────
            EditBox threshBox = new EditBox(font, xTick, y, COL_TICK, 18, Component.empty());
            threshBox.setMaxLength(4);
            threshBox.setValue(String.valueOf(slot.holdThreshold));
            threshBox.setFilter(s -> s.matches("\\d*"));
            threshBox.setResponder(text -> {
                try { slot.holdThreshold = Integer.parseInt(text); }
                catch (NumberFormatException ignored) {}
            });
            addRenderableWidget(threshBox);

            // ── 刪除 ──────────────────────────────────────────────
            addRenderableWidget(Button.builder(
                    Component.literal("✕"),
                    btn -> { editSlots.remove(fi); refresh(); }
            ).bounds(xDel, y, COL_DEL, 18).build());
        }

        // ── 底部按鈕 ──────────────────────────────────────────────
        int footerY = height - 26;
        addRenderableWidget(Button.builder(
                Component.literal("+ 新增"),
                btn -> { editSlots.add(new FadKeySlot()); refresh(); }
        ).bounds(width / 2 - 100, footerY, 60, 20).build());

        addRenderableWidget(Button.builder(
                Component.literal("取消"),
                btn -> onClose()
        ).bounds(width / 2 - 32, footerY, 60, 20).build());

        addRenderableWidget(Button.builder(
                Component.literal("儲存"),
                btn -> {
                    FadKeyConfig.slots = new ArrayList<>(editSlots);
                    FadKeyConfig.save();
                    onClose();
                }
        ).bounds(width / 2 + 36, footerY, 60, 20).build());
    }

    // 完全取消 Minecraft 的背景模糊，自己畫純色底
    @Override
    public void renderBackground(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        g.fill(0, 0, width, height, 0xFF0D0D0D);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        // renderBackground 已 override，這裡直接畫 panel 和文字

        int tx = tableX();

        // ── 背景 panel ────────────────────────────────────────────
        int panelTop = TABLE_Y - 18 - PANEL_PAD;
        int panelBot = height - FOOTER_H + PANEL_PAD;
        g.fill(tx - PANEL_PAD, panelTop, tx + TABLE_W + PANEL_PAD, panelBot, 0xFF1A1A1A);
        g.renderOutline(tx - PANEL_PAD, panelTop, TABLE_W + PANEL_PAD * 2, panelBot - panelTop, 0xFF666666);

        // ── widgets（按鈕、EditBox）────────────────────────────────
        super.render(g, mouseX, mouseY, partialTick);

        // ── 標題 + 欄位標頭（在 super.render 後蓋回來）────────────────
        g.drawCenteredString(font, title, width / 2, 10, 0xFFFFFF);

        int xKey   = tx;
        int xAlt   = xKey   + COL_KEY   + GAP;
        int xShort = xAlt   + COL_ALT   + GAP;
        int xLong  = xShort + COL_SHORT  + GAP;
        int xTick  = xLong  + COL_LONG   + GAP;
        int headerY = TABLE_Y - 14;

        // 標頭底色（蓋住 widget 可能的殘影）
        g.fill(tx - PANEL_PAD, TABLE_Y - 20, tx + TABLE_W + PANEL_PAD, TABLE_Y - 3, 0xFF1A1A1A);
        g.drawString(font, "主鍵",   xKey,   headerY, 0xFFCCCCCC, false);
        g.drawString(font, "替代鍵", xAlt,   headerY, 0xFFCCCCCC, false);
        g.drawString(font, "短按",   xShort, headerY, 0xFFCCCCCC, false);
        g.drawString(font, "長按",   xLong,  headerY, 0xFFCCCCCC, false);
        g.drawString(font, "Tick",   xTick,  headerY, 0xFFCCCCCC, false);

        if (editSlots.isEmpty()) {
            g.drawCenteredString(font, "按「+ 新增」開始設定",
                    width / 2, TABLE_Y + 20, 0x888888);
        }

        // ── Rebinding 提示覆蓋層（最上層）────────────────────────────
        if (rebindingIndex >= 0 || altRebindingIndex >= 0) {
            g.fill(0, 0, width, height, 0xAA000000);
            String label = rebindingIndex >= 0 ? "主鍵" : "替代鍵";
            g.drawCenteredString(font,
                    "請按鍵或滑鼠鍵（" + label + "）",
                    width / 2, height / 2 - 10, 0xFFDD00);
            g.drawCenteredString(font,
                    "ESC 取消",
                    width / 2, height / 2 + 6, 0xAAAAAA);
        }
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (rebindingIndex >= 0) {
            if (keyCode != GLFW.GLFW_KEY_ESCAPE) {
                FadKeySlot slot = editSlots.get(rebindingIndex);
                slot.keyCode = keyCode;
                slot.isMouse = false;
                String name = GLFW.glfwGetKeyName(keyCode, scanCode);
                slot.keyName = name != null ? name.toUpperCase() : "KEY_" + keyCode;
            }
            rebindingIndex = -1;
            refresh();
            return true;
        }
        if (altRebindingIndex >= 0) {
            if (keyCode != GLFW.GLFW_KEY_ESCAPE) {
                FadKeySlot slot = editSlots.get(altRebindingIndex);
                slot.altKeyCode = keyCode;
                slot.altIsMouse = false;
                String name = GLFW.glfwGetKeyName(keyCode, scanCode);
                slot.altKeyName = name != null ? name.toUpperCase() : "KEY_" + keyCode;
            }
            altRebindingIndex = -1;
            refresh();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (rebindingIndex >= 0) {
            FadKeySlot slot = editSlots.get(rebindingIndex);
            slot.keyCode = button;
            slot.isMouse = true;
            slot.keyName = FadKeyHandler.getMouseButtonName(button);
            rebindingIndex = -1;
            refresh();
            return true;
        }
        if (altRebindingIndex >= 0) {
            FadKeySlot slot = editSlots.get(altRebindingIndex);
            slot.altKeyCode = button;
            slot.altIsMouse = true;
            slot.altKeyName = FadKeyHandler.getMouseButtonName(button);
            altRebindingIndex = -1;
            refresh();
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        int maxScroll = Math.max(0, editSlots.size() * ROW_H - (height - TABLE_Y - FOOTER_H));
        scrollOffset = (int) Math.max(0, Math.min(maxScroll, scrollOffset - scrollY * ROW_H));
        refresh();
        return true;
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
