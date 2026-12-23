package com.blackberry.fadversion2.entity.enemies;

import com.blackberry.fadversion2.entity.base.BaseAnimatedEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animation.*;
import java.util.Objects;

public class FadEnemy15Entity extends BaseAnimatedEntity {

    private boolean wasHurt = false;

    public FadEnemy15Entity(EntityType<? extends FadEnemy15Entity> type, Level level) {
        super(type, level);
        Objects.requireNonNull(this.getAttribute(Attributes.ATTACK_DAMAGE)).setBaseValue(3.0);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 20.0)
            .add(Attributes.MOVEMENT_SPEED, 0.25)
            .add(Attributes.ATTACK_DAMAGE, 3.0)
            .add(Attributes.FOLLOW_RANGE, 16.0);
    }

    @Override
    protected void tickDeath() {
        ++this.deathTime;
        if (this.deathTime >= 60) {
            this.remove(Entity.RemovalReason.KILLED);
        }
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 0.8, true));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.6));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0f));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, false));
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "controller", 5, this::predicate));
        controllers.add(new AnimationController<>(this, "hurt_controller", 0, this::hurtPredicate));
    }

    private PlayState predicate(AnimationState<FadEnemy15Entity> state) {
        if (getIsDead()) {
            state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("death"));
            return PlayState.CONTINUE;
        }
        if (getAnimState() == 2) {
            state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("attack"));
            return PlayState.CONTINUE;
        }
        if (state.isMoving()) {
            state.getController().setAnimation(RawAnimation.begin().thenLoop("walk"));
        } else {
            state.getController().setAnimation(RawAnimation.begin().thenLoop("idle"));
        }
        return PlayState.CONTINUE;
    }

    private PlayState hurtPredicate(AnimationState<FadEnemy15Entity> state) {
        if (this.hurtTime > 0 && !getIsDead()) {
            if (!wasHurt) {
                state.getController().forceAnimationReset();
                wasHurt = true;
            }
            state.getController().setAnimation(RawAnimation.begin().thenPlay("hurt"));
            return PlayState.CONTINUE;
        }
        wasHurt = false;
        return PlayState.STOP;
    }
}
