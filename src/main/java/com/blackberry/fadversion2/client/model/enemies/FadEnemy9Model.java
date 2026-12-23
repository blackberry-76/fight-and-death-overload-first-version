package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy9Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy9Model extends GeoModel<FadEnemy9Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy9Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_9.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy9Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_9.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy9Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_9.animation.json");
    }
}
