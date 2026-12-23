package com.blackberry.fadversion2.entity.allies;

import com.blackberry.fadversion2.entity.base.BaseAnimatedEntity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

import java.util.EnumSet;
import java.util.List;

public abstract class BaseAllyEntity extends BaseAnimatedEntity {

    protected BaseAllyEntity(EntityType<? extends BaseAllyEntity> type, Level level) {
        super(type, level);
    }

    /**
     * 玩家的攻擊完全無效，其他來源正常受傷。
     */
    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.getEntity() instanceof Player) {
            return false;
        }
        return super.hurt(source, amount);
    }

    // ── 自訂目標 Goal ─────────────────────────────────────────────

    /**
     * 尋找附近有 "enemy" scoreboard tag 的最近 LivingEntity 並設為攻擊目標。
     */
    protected static class TargetEnemyTagGoal extends Goal {

        private final Mob mob;
        private LivingEntity target;
        private final double range;

        public TargetEnemyTagGoal(Mob mob, double range) {
            this.mob   = mob;
            this.range = range;
            this.setFlags(EnumSet.of(Goal.Flag.TARGET));
        }

        @Override
        public boolean canUse() {
            // 已有目標且目標還活著就繼續
            if (mob.getTarget() != null && mob.getTarget().isAlive()) return false;

            List<LivingEntity> candidates = mob.level().getEntitiesOfClass(
                    LivingEntity.class,
                    mob.getBoundingBox().inflate(range),
                    e -> e.isAlive()
                      && e != mob
                      && e.getTags().contains("enemy")
            );

            if (candidates.isEmpty()) return false;

            // 取最近的
            target = candidates.stream()
                    .min((a, b) -> Double.compare(
                            a.distanceToSqr(mob),
                            b.distanceToSqr(mob)))
                    .orElse(null);

            return target != null;
        }

        @Override
        public boolean canContinueToUse() {
            return mob.getTarget() != null && mob.getTarget().isAlive();
        }

        @Override
        public void start() {
            mob.setTarget(target);
        }

        @Override
        public void stop() {
            target = null;
        }
    }
}
