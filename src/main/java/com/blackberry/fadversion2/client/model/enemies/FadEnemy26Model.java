package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy26Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy26Model extends GeoModel<FadEnemy26Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy26Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_26.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy26Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_26.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy26Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_26.animation.json");
    }
}
