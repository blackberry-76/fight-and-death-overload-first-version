package com.blackberry.fadversion2.entity.enemies;

import com.blackberry.fadversion2.entity.base.BaseAnimatedEntity;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.scores.ScoreHolder;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animation.*;
import java.util.Objects;

public class Stage1BossEntity extends BaseAnimatedEntity {

    public Stage1BossEntity(EntityType<? extends Stage1BossEntity> type, Level level) {
        super(type, level);
        Objects.requireNonNull(this.getAttribute(Attributes.ATTACK_DAMAGE)).setBaseValue(8.0);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 500.0)
                .add(Attributes.MOVEMENT_SPEED, 0.22)
                .add(Attributes.ATTACK_DAMAGE, 8.0)
                .add(Attributes.FOLLOW_RANGE, 32.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty,
                                        MobSpawnType spawnType, @Nullable SpawnGroupData spawnGroupData) {
        var result = super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
        var scoreboard = level.getLevel().getScoreboard();
        var obj = scoreboard.getObjective("anim_state");
        if (obj != null) {
            scoreboard.getOrCreatePlayerScore(
                    ScoreHolder.forNameOnly(this.getStringUUID()), obj
            ).set(1);
        }
        return result;
    }

    @Override
    protected void tickDeath() {
        ++this.deathTime;
        if (this.deathTime >= 120) {
            this.remove(Entity.RemovalReason.KILLED);
        }
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 0.8, true));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.6));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 16.0f));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, false));
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "controller", 5, this::predicate));
    }

    private PlayState predicate(AnimationState<Stage1BossEntity> state) {
        if (getIsDead()) {
            state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("death"));
            return PlayState.CONTINUE;
        }

        switch (getAnimState()) {
            case 1 -> {
                if (state.isMoving()) {
                    state.getController().setAnimation(RawAnimation.begin().thenLoop("walk"));
                } else {
                    state.getController().setAnimation(RawAnimation.begin().thenLoop("idle"));
                }
            }
            case 2 ->
                    state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("attack"));
            case 3 ->
                    state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("skill1"));
            case 4 ->
                    state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("skill2"));
            case 5 ->
                    state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("skillult"));
            case 100 ->
                    state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("intro"));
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