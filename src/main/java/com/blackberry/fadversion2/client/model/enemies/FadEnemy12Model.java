package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy12Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy12Model extends GeoModel<FadEnemy12Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy12Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_12.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy12Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_12.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy12Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_12.animation.json");
    }
}
