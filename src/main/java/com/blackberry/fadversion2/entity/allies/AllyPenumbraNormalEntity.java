package com.blackberry.fadversion2.entity.allies;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animation.*;

public class AllyPenumbraNormalEntity extends BaseAllyEntity {

    // 皮膚 index 同步到 client（0, 1, 2）
    private static final EntityDataAccessor<Integer> SKIN =
            SynchedEntityData.defineId(AllyPenumbraNormalEntity.class, EntityDataSerializers.INT);

    public AllyPenumbraNormalEntity(EntityType<? extends AllyPenumbraNormalEntity> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SKIN, 0);
    }

    // entity 完全放入世界後才隨機決定皮膚，server 端設定後自動同步到 client
    @Override
    public void onAddedToLevel() {
        super.onAddedToLevel();
        if (!this.level().isClientSide()) {
            this.entityData.set(SKIN, this.random.nextInt(3)); // 0, 1, 2
        }
    }

    public int getSkin() {
        return this.entityData.get(SKIN);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.ATTACK_DAMAGE, 3.0)
                .add(Attributes.FOLLOW_RANGE, 24.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 0.8, true));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.6));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new TargetEnemyTagGoal(this, 24.0));
    }

    @Override
    protected void tickDeath() {
        ++this.deathTime;
        if (this.deathTime >= 60) {
            this.remove(Entity.RemovalReason.KILLED);
        }
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "controller", 5, this::predicate));
    }

    private PlayState predicate(AnimationState<AllyPenumbraNormalEntity> state) {
        if (getIsDead()) {
            state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("death"));
            return PlayState.CONTINUE;
        }

        switch (getAnimState()) {
            case 2 -> state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("attack"));
            case 3 -> state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("attack_2"));
            default -> {
                if (state.isMoving()) {
                    state.getController().setAnimation(RawAnimation.begin().thenLoop("walk"));
                } else {
                    state.getController().setAnimation(RawAnimation.begin().thenLoop("idle"));
                }
            }
        }
        return PlayState.CONTINUE;
    }
}
