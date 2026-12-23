package com.blackberry.fadversion2.entity.effects;

import com.blackberry.fadversion2.entity.base.BaseAnimatedEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animation.*;

public class RoleSkillEntity10 extends BaseAnimatedEntity {

    private static final EntityDataAccessor<Integer> DIETIME =
            SynchedEntityData.defineId(RoleSkillEntity10.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ACT =
            SynchedEntityData.defineId(RoleSkillEntity10.class, EntityDataSerializers.INT);

    public RoleSkillEntity10(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DIETIME, 40);
        builder.define(ACT, 1);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes();
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide()) {
            if (this.tickCount >= this.entityData.get(DIETIME)) {
                this.remove(Entity.RemovalReason.DISCARDED);
            }
        }
    }

    @Override
    protected void tickDeath() {}

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setNoAi(true);
        if (tag.contains("dietime")) this.entityData.set(DIETIME, tag.getInt("dietime"));
        if (tag.contains("act"))     this.entityData.set(ACT,     tag.getInt("act"));
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("dietime", this.entityData.get(DIETIME));
        tag.putInt("act",     this.entityData.get(ACT));
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        if (tag.contains("dietime")) this.entityData.set(DIETIME, tag.getInt("dietime"));
        if (tag.contains("act"))     this.entityData.set(ACT,     tag.getInt("act"));
    }

    @Override
    public boolean hurt(DamageSource source, float amount) { return false; }

    @Override
    public boolean isPushable() { return false; }

    @Override
    public boolean isPickable() { return false; }

    @Override
    public boolean removeWhenFarAway(double d) { return false; }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "controller", 0, state -> {
            String animName = String.valueOf(this.entityData.get(ACT));
            state.getController().setAnimation(
                RawAnimation.begin().thenPlay(animName)
            );
            return PlayState.CONTINUE;
        }));
    }
}
