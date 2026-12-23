package com.blackberry.fadversion2.util;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@EventBusSubscriber(modid = com.blackberry.fadversion2.BlackberryFadversion2.MOD_ID)
public class FadDashManager {

    /** 每位玩家上一 tick 的位置 */
    private static final Map<UUID, Vec3> PREV_POS = new HashMap<>();

    /** 每位玩家最近一次有效的移動方向（世界座標，水平正規化） */
    private static final Map<UUID, Vec3> LAST_MOVE_DIR = new HashMap<>();

    // ── Server Tick ───────────────────────────────────────────────

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        for (var level : event.getServer().getAllLevels()) {
            for (ServerPlayer player : level.players()) {
                UUID id = player.getUUID();
                Vec3 cur = player.position();
                Vec3 prev = PREV_POS.get(id);

                if (prev != null) {
                    double dx = cur.x - prev.x;
                    double dz = cur.z - prev.z;
                    double lenSq = dx * dx + dz * dz;

                    // 只有實際移動才更新方向（避免靜止時覆蓋掉上次結果）
                    if (lenSq > 1e-6) {
                        double len = Math.sqrt(lenSq);
                        LAST_MOVE_DIR.put(id, new Vec3(dx / len, 0, dz / len));
                    }
                }

                PREV_POS.put(id, cur);
            }
        }

        // 清除已離線玩家的資料
        PREV_POS.keySet().removeIf(id ->
                event.getServer().getPlayerList().getPlayer(id) == null);
        LAST_MOVE_DIR.keySet().removeIf(id ->
                event.getServer().getPlayerList().getPlayer(id) == null);
    }

    // ── 公開 API ──────────────────────────────────────────────────

    /**
     * 取得玩家最近的移動方向。
     * 如果玩家靜止（或剛上線沒有記錄），fallback 到視角朝向水平分量。
     */
    public static Vec3 getMoveDirection(ServerPlayer player) {
        Vec3 dir = LAST_MOVE_DIR.get(player.getUUID());
        if (dir != null) return dir;

        // fallback：視角朝向
        Vec3 look = player.getLookAngle();
        return new Vec3(look.x, 0, look.z).normalize();
    }
}
