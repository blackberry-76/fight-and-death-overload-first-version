package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.Stage4BossEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class Stage4BossModel extends GeoModel<Stage4BossEntity> {

    // 兩個 phase 用不同骨架名稱時記得跟著改；如果 phase2 的 head bone 名稱不同，改這裡即可
    private static final String HEAD_BONE = "head";

    @Override
    public ResourceLocation getModelResource(Stage4BossEntity entity) {
        return switch (entity.getPhase()) {
            case 2 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/stage_4_boss_phase2.geo.json");
            default -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/stage_4_boss.geo.json");
        };
    }

    @Override
    public ResourceLocation getTextureResource(Stage4BossEntity entity) {
        // 兩個 phase 共用同一張貼圖
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/stage_4_boss.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Stage4BossEntity entity) {
        return switch (entity.getPhase()) {
            case 2 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/stage_4_boss_phase2.animation.json");
            default -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/stage_4_boss.animation.json");
        };
    }

    @Override
    public void setCustomAnimations(Stage4BossEntity animatable, long instanceId, AnimationState<Stage4BossEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        // 只有在 idle（非戰鬥狀態，anim_state 不是 attack/skill/intro）時才讓頭轉向玩家，
        // 避免蓋掉技能動畫自己做的甩頭效果
        if (animatable.getAnimState() != 0 && animatable.getAnimState() != 1) return;

        GeoBone head = getAnimationProcessor().getBone(HEAD_BONE);
        if (head != null) {
            EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
            head.setRotX(entityData.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(entityData.netHeadYaw() * Mth.DEG_TO_RAD);
        }
    }
}
