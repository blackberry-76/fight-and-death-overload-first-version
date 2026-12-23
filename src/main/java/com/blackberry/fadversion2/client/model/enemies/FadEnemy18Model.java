package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy18Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy18Model extends GeoModel<FadEnemy18Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy18Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_18.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy18Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_18.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy18Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_18.animation.json");
    }
}
