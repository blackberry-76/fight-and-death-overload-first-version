package com.blackberry.fadversion2.entity.projectile;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public class BounceProjectileEntity extends ThrowableProjectile {

    private float speed         = 0.5f;
    private int   maxBounces    = 5;
    private int   lifetime      = 200;

    private int  currentBounces = 0;
    // 用 tickCount == 1 初始化，給 Minecraft 一 tick 把 Rotation 設好
    private boolean initialized = false;

    public BounceProjectileEntity(EntityType<? extends BounceProjectileEntity> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {}

    @Override
    protected double getDefaultGravity() {
        return 0.0;
    }

    @Override
    public void tick() {
        // tickCount 在 super.tick() 裡遞增，所以這裡 tickCount 是上一 tick 的值
        // tickCount == 0 代表第一次 tick，此時 Rotation 已確定
        if (!initialized && !this.level().isClientSide()) {
            Vec3 look = this.getLookAngle(); // 直接取面朝方向，不用自己算三角函數
            this.setDeltaMovement(look.x * speed, look.y * speed, look.z * speed);
            initialized = true;
        }

        super.tick();

        if (this.tickCount >= lifetime) {
            this.discard();
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        if (currentBounces >= maxBounces) {
            this.discard();
            return;
        }
        Vec3 v = this.getDeltaMovement();
        switch (result.getDirection().getAxis()) {
            case X -> this.setDeltaMovement(-v.x,  v.y,  v.z);
            case Y -> this.setDeltaMovement( v.x, -v.y,  v.z);
            case Z -> this.setDeltaMovement( v.x,  v.y, -v.z);
        }
        currentBounces++;
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        // 穿透
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("speed",        speed);
        tag.putInt("bounces",        maxBounces);
        tag.putInt("lifetime",       lifetime);
        tag.putInt("_bounceCount",   currentBounces);
        tag.putBoolean("_init",      initialized);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("speed"))        this.speed          = tag.getFloat("speed");
        if (tag.contains("bounces"))      this.maxBounces     = tag.getInt("bounces");
        if (tag.contains("lifetime"))     this.lifetime       = tag.getInt("lifetime");
        if (tag.contains("_bounceCount")) this.currentBounces = tag.getInt("_bounceCount");
        if (tag.contains("_init"))        this.initialized    = tag.getBoolean("_init");
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        if (tag.contains("speed"))    this.speed      = tag.getFloat("speed");
        if (tag.contains("bounces"))  this.maxBounces = tag.getInt("bounces");
        if (tag.contains("lifetime")) this.lifetime   = tag.getInt("lifetime");
    }
}