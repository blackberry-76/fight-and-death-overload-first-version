package com.blackberry.fadversion2.entity.npcs;

import com.blackberry.fadversion2.entity.base.BaseAnimatedEntity;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.scores.ScoreHolder;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animation.*;

public class Npc18Entity extends BaseAnimatedEntity {

    private static final EntityDataAccessor<Integer> EMOTE_STATE =
        SynchedEntityData.defineId(Npc18Entity.class, EntityDataSerializers.INT);

    private int emoteCheckTimer = 0;

    public Npc18Entity(EntityType<? extends Npc18Entity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 20.0)
            .add(Attributes.MOVEMENT_SPEED, 0.0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(EMOTE_STATE, 0);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide && ++emoteCheckTimer >= 10) {
            emoteCheckTimer = 0;
            var scoreboard = this.level().getScoreboard();
            var obj = scoreboard.getObjective("npc_emote");
            if (obj != null) {
                var holder = ScoreHolder.forNameOnly(this.getStringUUID());
                var scoreInfo = scoreboard.getPlayerScoreInfo(holder, obj);
                int value = (scoreInfo == null) ? 0 : scoreInfo.value();
                this.entityData.set(EMOTE_STATE, value);
            }
        }
    }

    public int getEmoteState() {
        return this.entityData.get(EMOTE_STATE);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "controller", 5, this::predicate));
    }

    private PlayState predicate(AnimationState<Npc18Entity> state) {
        if (getAnimState() == 2) {
            state.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("talk"));
            return PlayState.CONTINUE;
        }
        state.getController().setAnimation(RawAnimation.begin().thenLoop("idle"));
        return PlayState.CONTINUE;
    }
}
