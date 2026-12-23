package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy24Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy24Model extends GeoModel<FadEnemy24Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy24Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_24.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy24Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_24.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy24Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_24.animation.json");
    }
}
