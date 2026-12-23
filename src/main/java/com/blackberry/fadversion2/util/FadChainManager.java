package com.blackberry.fadversion2.util;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 鏈條系統：把 target 拴在 anchor 上，超過 maxDist 就拉回來。
 * 支援 entity-to-entity（anchor 會移動）和 entity-to-position。
 */
@EventBusSubscriber(modid = com.blackberry.fadversion2.BlackberryFadversion2.MOD_ID)
public class FadChainManager {

    private static final Map<Entity, ChainData> CHAINS = new ConcurrentHashMap<>();

    // ── 公開 API ──────────────────────────────────────────────────

    /** 把 target 鏈在 anchor entity 上 */
    public static void chain(Entity target, Entity anchor, float maxDist, int durationTicks, float pullStrength) {
        CHAINS.put(target, new ChainData(anchor, null, maxDist, durationTicks, pullStrength));
    }

    /** 把 target 鏈在固定座標上 */
    public static void chainToPos(Entity target, Vec3 anchorPos, float maxDist, int durationTicks, float pullStrength) {
        CHAINS.put(target, new ChainData(null, anchorPos, maxDist, durationTicks, pullStrength));
    }

    /** 解除鏈條 */
    public static void release(Entity target) {
        CHAINS.remove(target);
    }

    /** 解除以某 entity 為 anchor 的所有鏈條 */
    public static void releaseByAnchor(Entity anchor) {
        CHAINS.entrySet().removeIf(e -> e.getValue().anchorEntity == anchor);
    }

    public static boolean isChained(Entity target) {
        return CHAINS.containsKey(target);
    }

    // ── Server Tick ───────────────────────────────────────────────

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        Iterator<Map.Entry<Entity, ChainData>> iter = CHAINS.entrySet().iterator();

        while (iter.hasNext()) {
            Map.Entry<Entity, ChainData> entry = iter.next();
            Entity target  = entry.getKey();
            ChainData data = entry.getValue();

            // 實體死亡或移除
            if (!target.isAlive()) {
                iter.remove();
                continue;
            }

            // anchor entity 死亡
            if (data.anchorEntity != null && !data.anchorEntity.isAlive()) {
                iter.remove();
                continue;
            }

            // 取得 anchor 位置
            Vec3 anchorPos = data.anchorEntity != null
                    ? data.anchorEntity.position()
                    : data.anchorPos;

            // 計算距離
            Vec3 targetPos = target.position();
            double dist = targetPos.distanceTo(anchorPos);

            if (dist > data.maxDist) {
                // 超出範圍 → 拉回來
                Vec3 dir = anchorPos.subtract(targetPos).normalize();
                double overshoot = dist - data.maxDist;

                // 拉力跟超出距離成正比，但有上限
                double force = Math.min(overshoot * 0.3, 2.0) * data.pullStrength;

                target.setDeltaMovement(
                        dir.x * force,
                        dir.y * force + 0.05, // 微微抬起，防止卡地板
                        dir.z * force
                );
                target.hurtMarked = true;

                // Mob 的導航也要打斷，不然 AI 會繼續往外走
                if (target instanceof Mob mob) {
                    mob.getNavigation().stop();
                }
            }

            // 倒計時
            data.ticksRemaining--;
            if (data.ticksRemaining <= 0) {
                iter.remove();
            }
        }
    }

    // ── 內部資料 ──────────────────────────────────────────────────

    private static class ChainData {
        final Entity anchorEntity;   // null = 固定座標模式
        final Vec3   anchorPos;      // null = entity 模式
        final float  maxDist;
        final float  pullStrength;
        int ticksRemaining;

        ChainData(Entity anchorEntity, Vec3 anchorPos, float maxDist, int ticks, float pullStrength) {
            this.anchorEntity   = anchorEntity;
            this.anchorPos      = anchorPos;
            this.maxDist        = maxDist;
            this.ticksRemaining = ticks;
            this.pullStrength   = pullStrength;
        }
    }
}
