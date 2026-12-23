package com.blackberry.fadversion2.entity.base;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.ScoreHolder;
import net.minecraft.world.scores.Scoreboard;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.util.GeckoLibUtil;

public abstract class BaseAnimatedEntity extends Monster implements GeoEntity {

    private static final EntityDataAccessor<Integer> ANIM_STATE =
            SynchedEntityData.defineId(BaseAnimatedEntity.class, EntityDataSerializers.INT);

    private static final EntityDataAccessor<Boolean> IS_DEAD =
            SynchedEntityData.defineId(BaseAnimatedEntity.class, EntityDataSerializers.BOOLEAN);

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    protected BaseAnimatedEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ANIM_STATE, 0);
        builder.define(IS_DEAD, false);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide()) {
            Scoreboard sb = this.level().getScoreboard();
            Objective obj = sb.getObjective("anim_state");
            if (obj != null) {
                int score = sb.getOrCreatePlayerScore(
                        ScoreHolder.forNameOnly(this.getStringUUID()), obj
                ).get();
                this.entityData.set(ANIM_STATE, score);
            }
        }
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        this.entityData.set(IS_DEAD, true);
    }

    @Override
    protected void tickDeath() {
        ++this.deathTime;
        if (this.deathTime >= 60) {
            this.remove(RemovalReason.KILLED);
        }
    }
    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return true;
    }
    public int getAnimState() {
        return this.entityData.get(ANIM_STATE);
    }

    public boolean getIsDead() {
        return this.entityData.get(IS_DEAD);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}