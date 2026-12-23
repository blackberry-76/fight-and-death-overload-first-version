package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy28Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy28Model extends GeoModel<FadEnemy28Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy28Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_28.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy28Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_28.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy28Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_28.animation.json");
    }
}
