package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy16Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy16Model extends GeoModel<FadEnemy16Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy16Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_16.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy16Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_16.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy16Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_16.animation.json");
    }
}
