package com.blackberry.fadversion2.client.vfx;

import com.blackberry.fadversion2.network.FadMeleeSwingPayload;
import net.minecraft.client.Minecraft;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Client 端：管理每個實體目前的「近戰揮動」動畫進度。
 *
 * 用法（在你的武器 render 程式碼裡）：
 *   float progress = FadMeleeSwingManager.getSwingProgress(entityId, partialTick);
 *   // progress 是 0.0（動畫開始）→ 1.0（動畫結束）
 *   // 你可以用這個 progress 去插值武器的旋轉角度／位移，做出揮砍弧度
 *
 * 這裡只負責「狀態管理」，實際旋轉角度怎麼算（哪個 easing 曲線、擺動幅度）
 * 交給你在 render 端自己決定，之後可以隨時調整動畫手感而不用動封包邏輯。
 */
public class FadMeleeSwingManager {

    private record SwingState(int startGameTime, int durationTicks) {}

    private static final Map<Integer, SwingState> ACTIVE_SWINGS = new ConcurrentHashMap<>();

    /** 封包處理入口，BlackberryFadversion2 透過 reflection 呼叫這個方法。 */
    public static void handleMeleeSwingPacket(FadMeleeSwingPayload payload, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            int currentTick = getClientGameTime();
            ACTIVE_SWINGS.put(payload.entityId(), new SwingState(currentTick, payload.swingDurationTicks()));
        });
    }

    /**
     * 取得指定實體目前的揮動進度。
     * @return 0.0~1.0，動畫播放中的進度；若該實體目前沒有正在播放的揮動，回傳 -1
     */
    public static float getSwingProgress(int entityId, float partialTick) {
        SwingState state = ACTIVE_SWINGS.get(entityId);
        if (state == null) return -1f;

        float elapsed = (getClientGameTime() - state.startGameTime()) + partialTick;
        float progress = elapsed / state.durationTicks();

        if (progress >= 1.0f) {
            ACTIVE_SWINGS.remove(entityId);
            return -1f;
        }
        return Math.max(0f, progress);
    }

    /** 是否該實體目前正在播放揮動動畫。 */
    public static boolean isSwinging(int entityId) {
        return ACTIVE_SWINGS.containsKey(entityId);
    }

    /** 供實體移除/登出時清理，避免殘留狀態（非必要，僅防止 map 無限增長）。 */
    public static void clear(int entityId) {
        ACTIVE_SWINGS.remove(entityId);
    }

    private static int getClientGameTime() {
        return Minecraft.getInstance().level != null
                ? (int) Minecraft.getInstance().level.getGameTime()
                : 0;
    }
}
