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
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import java.util.Objects;
import software.bernie.geckolib.animation.*;

public class MysteriousCube1Entity extends BaseAnimatedEntity {

    /** 目標懸浮高度：Entity 底部距地面幾格 */
    private static final double HOVER_HEIGHT = 1.2;
    /** Y 軸推力強度，值越大越快貼近目標高度 */
    private static final double HOVER_SPEED  = 0.12;
    /** 向下 raycast 最遠距離 */
    private static final double RAY_DIST     = 6.0;

    private boolean wasHurt = false;

    public MysteriousCube1Entity(EntityType<? extends MysteriousCube1Entity> type, Level level) {
        super(type, level);
        Objects.requireNonNull(this.getAttribute(Attributes.ATTACK_DAMAGE)).setBaseValue(0.1);
        this.setNoGravity(true);
        // 換成飛行移動控制，讓 AI 能正確驅動浮空 entity
        this.moveControl = new FlyingMoveControl(this, 10, false);
    }

    /** 換成飛行導航，讓 pathfinding 不依賴地面節點 */
    @Override
    protected PathNavigation createNavigation(Level level) {
        FlyingPathNavigation nav = new FlyingPathNavigation(this, level);
        nav.setCanOpenDoors(false);
        nav.setCanFloat(true);
        nav.setCanPassDoors(true);
        return nav;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 20.0)
            .add(Attributes.MOVEMENT_SPEED, 0.25)
            .add(Attributes.FLYING_SPEED, 0.25)
            .add(Attributes.ATTACK_DAMAGE, 0.1)
            .add(Attributes.FOLLOW_RANGE, 16.0);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide()) {
            applyHoverMovement();
        }
    }

    /**
     * 每 tick 向下 raycast 找地面，計算目標 Y，
     * 把 deltaMovement.y 推向該目標，讓魔方懸浮在地面上方。
     */
    private void applyHoverMovement() {
        Vec3 from = this.position();
        Vec3 to   = from.add(0, -RAY_DIST, 0);

        BlockHitResult hit = this.level().clip(new ClipContext(
                from, to,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                CollisionContext.empty()
        ));

        double targetY;
        if (hit.getType() == HitResult.Type.BLOCK) {
            // 找到地面：目標 Y = 地面 Y + 懸浮高度
            targetY = hit.getLocation().y + HOVER_HEIGHT;
        } else {
            // 沒找到地面（懸空很高）：維持現在高度
            targetY = this.getY();
        }

        double dy = targetY - this.getY();
        // 限制最大 Y 速度，避免抖動
        double newVY = Math.max(-0.3, Math.min(0.3, dy * HOVER_SPEED));
        this.setDeltaMovement(
                this.getDeltaMovement().x,
                newVY,
                this.getDeltaMovement().z
        );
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
        // 不加 FloatGoal（水裡會亂跳），其餘保留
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

    private PlayState predicate(AnimationState<MysteriousCube1Entity> state) {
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

    private PlayState hurtPredicate(AnimationState<MysteriousCube1Entity> state) {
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
