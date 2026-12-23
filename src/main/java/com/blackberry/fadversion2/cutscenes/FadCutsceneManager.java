package com.blackberry.fadversion2.cutscenes;

import com.finderfeed.fdlib.FDLibCalls;
import com.finderfeed.fdlib.systems.cutscenes.CutsceneData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityInvulnerabilityCheckEvent;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 管理過場期間的玩家保護狀態。
 * FDLib 預設已處理：鎖輸入、隱藏 HUD、隱藏手部、鎖滑鼠。
 * 這裡補上：無敵 + 敵人不 target。
 */
@EventBusSubscriber(modid = com.blackberry.fadversion2.BlackberryFadversion2.MOD_ID)
public class FadCutsceneManager {

    private static final Map<ServerPlayer, Integer> INVULNERABLE_PLAYERS = new HashMap<>();

    // ── 公開 API ──────────────────────────────────────────────────

    /** 對範圍內所有玩家啟動過場並給予無敵保護 */
    public static List<ServerPlayer> startCutsceneForNearbyPlayers(
            ServerLevel level, Vec3 center, double radius,
            int invulnDuration, CutsceneData data) {

        FDLibCalls.startCutsceneForPlayers(level, center, radius, data);

        List<ServerPlayer> affected = level.getEntitiesOfClass(
                ServerPlayer.class,
                new AABB(center.subtract(radius, radius, radius),
                         center.add(radius, radius, radius))
        );

        for (ServerPlayer player : affected) {
            grantInvulnerability(player, invulnDuration);
        }

        return affected;
    }

    /** 對單一玩家啟動過場並給予無敵保護 */
    public static void startCutsceneForPlayer(
            ServerPlayer player, int invulnDuration, CutsceneData data) {

        FDLibCalls.startCutsceneForPlayer(player, data);
        grantInvulnerability(player, invulnDuration);
    }

    // ── 內部邏輯 ──────────────────────────────────────────────────

    private static void grantInvulnerability(ServerPlayer player, int duration) {
        INVULNERABLE_PLAYERS.put(player, duration);

        // 清除附近所有 Mob 對該玩家的 target
        player.level().getEntitiesOfClass(
                Mob.class,
                new AABB(player.position().subtract(64, 64, 64),
                         player.position().add(64, 64, 64)),
                mob -> mob.getTarget() == player
        ).forEach(mob -> mob.setTarget(null));
    }

    public static boolean isInvulnerable(ServerPlayer player) {
        return INVULNERABLE_PLAYERS.containsKey(player);
    }

    // ── Events ────────────────────────────────────────────────────

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        var iter = INVULNERABLE_PLAYERS.entrySet().iterator();
        while (iter.hasNext()) {
            var entry = iter.next();
            int remaining = entry.getValue() - 1;
            if (remaining <= 0) {
                iter.remove();
            } else {
                entry.setValue(remaining);
            }
        }
    }

    @SubscribeEvent
    public static void onInvulnerabilityCheck(EntityInvulnerabilityCheckEvent event) {
        if (event.getEntity() instanceof ServerPlayer player && isInvulnerable(player)) {
            event.setInvulnerable(true);
        }
    }

    @SubscribeEvent
    public static void onChangeTarget(LivingChangeTargetEvent event) {
        if (event.getNewAboutToBeSetTarget() instanceof ServerPlayer player
                && isInvulnerable(player)) {
            event.setCanceled(true);
        }
    }
}
