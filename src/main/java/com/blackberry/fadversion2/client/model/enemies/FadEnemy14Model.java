package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy14Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy14Model extends GeoModel<FadEnemy14Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy14Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_14.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy14Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_14.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy14Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_14.animation.json");
    }
}
