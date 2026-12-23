package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy13Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy13Model extends GeoModel<FadEnemy13Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy13Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_13.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy13Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_13.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy13Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_13.animation.json");
    }
}
