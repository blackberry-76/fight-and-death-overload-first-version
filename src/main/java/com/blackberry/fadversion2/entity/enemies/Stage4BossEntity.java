package com.blackberry.fadversion2.entity.enemies;

import com.blackberry.fadversion2.entity.base.BaseAnimatedEntity;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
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

public class Stage4BossEntity extends BaseAnimatedEntity {

    private static final EntityDataAccessor<Integer> PHASE =
            SynchedEntityData.defineId(Stage4BossEntity.class, EntityDataSerializers.INT);

    private int phaseCheckTimer = 0;

    public Stage4BossEntity(EntityType<? extends Stage4BossEntity> type, Level level) {
        super(type, level);
        Objects.requireNonNull(this.getAttribute(Attributes.ATTACK_DAMAGE)).setBaseValue(8.0);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 500.0)
                .add(Attributes.MOVEMENT_SPEED, 0.0)
                .add(Attributes.ATTACK_DAMAGE, 8.0)
                .add(Attributes.FOLLOW_RANGE, 32.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(PHASE, 1);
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
    public void tick() {
        super.tick();
        if (!this.level().isClientSide && ++phaseCheckTimer >= 10) {
            phaseCheckTimer = 0;
            var scoreboard = this.level().getScoreboard();
            var obj = scoreboard.getObjective("boss_phase");
            if (obj != null) {
                var holder = ScoreHolder.forNameOnly(this.getStringUUID());
                var scoreInfo = scoreboard.getPlayerScoreInfo(holder, obj);
                int value = (scoreInfo == null) ? 1 : scoreInfo.value();
                this.entityData.set(PHASE, value);
            }
        }
    }

    public int getPhase() {
        return this.entityData.get(PHASE);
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
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, false));
        // 不加 LookAtPlayerGoal：身體朝向完全交給玩家手動 /tp 調整，
        // 頭部朝向改由 Stage4BossModel#setCustomAnimations 控制
    }

    // 鎖死身體朝向，防止 AI（追擊/攻擊時）自動轉動身體。
    // 朝向完全交由外部指令（例如 /tp @s ~ ~ ~ <yaw> <pitch>）手動控制。
    @Override
    public void setYBodyRot(float yBodyRot) {
        // 不接受 AI 對身體旋轉的更新，維持目前朝向
    }

    @Override
    public void setYHeadRot(float yHeadRot) {
        // 頭部旋轉改由 Model 端的 setCustomAnimations 疊加控制，
        // 這裡同樣忽略 AI/vanilla 對頭部旋轉的更新
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "controller", 5, this::predicate));
    }

    // 幽靈飄浮型態：不需要 walk 動畫，移動中/靜止都播 idle
    private PlayState predicate(AnimationState<Stage4BossEntity> state) {
        if (getIsDead()) {
            state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("death"));
            return PlayState.CONTINUE;
        }

        switch (getAnimState()) {
            case 2 ->
                    state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("attack"));
            case 3 ->
                    state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("skill1"));
            case 4 ->
                    state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("skill2"));
            case 5 ->
                    state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("skill3"));
            case 6 ->
                    state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("skillult"));
            case 100 ->
                    state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("intro"));
            default ->
                    state.getController().setAnimation(RawAnimation.begin().thenLoop("idle"));
        }
        return PlayState.CONTINUE;
    }
}