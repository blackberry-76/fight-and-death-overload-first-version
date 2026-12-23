package com.blackberry.fadversion2.client.keys;

public class FadKeySlot {
    public int    keyCode       = -1;     // GLFW key/mouse code，-1 = 未綁定
    public String keyName       = "NONE"; // 顯示用名稱
    public int    altKeyCode    = -1;     // 替代按鍵，-1 = 無
    public String altKeyName    = "NONE"; // 替代按鍵顯示名稱
    public boolean isMouse      = false;  // keyCode 是否是滑鼠按鍵
    public boolean altIsMouse   = false;  // altKeyCode 是否是滑鼠按鍵
    public String shortCommand  = "";
    public String longCommand   = "";
    public int    holdThreshold = 20;

    // ── runtime（不存檔）──────────────────────────────────────────
    public transient int     holdTicks = 0;
    public transient boolean wasDown   = false;
}
