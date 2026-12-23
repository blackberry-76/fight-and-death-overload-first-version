package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.Stage2BossEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class Stage2BossModel extends GeoModel<Stage2BossEntity> {

    @Override
    public ResourceLocation getModelResource(Stage2BossEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/stage_2_boss.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Stage2BossEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/stage_2_boss.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Stage2BossEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/stage_2_boss.animation.json");
    }
}
