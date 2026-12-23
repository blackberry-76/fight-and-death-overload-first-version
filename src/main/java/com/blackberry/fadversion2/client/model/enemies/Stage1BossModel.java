package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.Stage1BossEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class Stage1BossModel extends GeoModel<Stage1BossEntity> {

    @Override
    public ResourceLocation getModelResource(Stage1BossEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/stage_1_boss.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Stage1BossEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/stage_1_boss.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Stage1BossEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/stage_1_boss.animation.json");
    }
}
