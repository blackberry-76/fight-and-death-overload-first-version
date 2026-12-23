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

public class CustomModel13Entity extends BaseAnimatedEntity {

    private static final EntityDataAccessor<Integer> ENDTIME =
            SynchedEntityData.defineId(CustomModel13Entity.class, EntityDataSerializers.INT);
    // dietime = endtime 之後再多活幾 tick（讓 disappear 動畫播完）
    private static final EntityDataAccessor<Integer> DIETIME =
            SynchedEntityData.defineId(CustomModel13Entity.class, EntityDataSerializers.INT);

    private boolean disappearDone = false;

    public CustomModel13Entity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ENDTIME, 25);
        builder.define(DIETIME, 20); // disappear 動畫預留時間，預設 20 tick
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes();
    }

    public boolean isPlayingDeathAnim() {
        return this.tickCount >= this.entityData.get(ENDTIME);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide()) {
            int endtime = this.entityData.get(ENDTIME);
            int dietime = this.entityData.get(DIETIME);
            // 到了 endtime + dietime 就強制移除（保底，動畫播完後也會 remove）
            if (this.tickCount >= endtime + dietime) {
                this.remove(Entity.RemovalReason.DISCARDED);
            }
        }
    }

    @Override
    protected void tickDeath() {
        // 不走原本的死亡流程
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        // 強制保持 NoAI，防止 NBT 載入時被覆蓋回 false
        this.setNoAi(true);
        if (tag.contains("endtime")) this.entityData.set(ENDTIME, tag.getInt("endtime"));
        if (tag.contains("dietime")) this.entityData.set(DIETIME, tag.getInt("dietime"));
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("endtime", this.entityData.get(ENDTIME));
        tag.putInt("dietime", this.entityData.get(DIETIME));
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        if (tag.contains("endtime")) this.entityData.set(ENDTIME, tag.getInt("endtime"));
        if (tag.contains("dietime")) this.entityData.set(DIETIME, tag.getInt("dietime"));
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
            if (isPlayingDeathAnim()) {
                state.getController().setAnimation(
                    RawAnimation.begin().thenPlay("disappear")
                );
                // disappear 播完後 GeckoLib 回傳 STOP，在這裡 remove
                if (state.getController().getAnimationState()
                        == AnimationController.State.STOPPED) {
                    if (!this.level().isClientSide()) {
                        this.remove(Entity.RemovalReason.DISCARDED);
                    }
                }
            } else {
                state.getController().setAnimation(
                    RawAnimation.begin().thenLoop("idle")
                );
            }
            return PlayState.CONTINUE;
        }));
    }
}
