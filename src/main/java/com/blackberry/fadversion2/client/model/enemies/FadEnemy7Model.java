package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy7Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy7Model extends GeoModel<FadEnemy7Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy7Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_7.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy7Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_7.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy7Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_7.animation.json");
    }
}
