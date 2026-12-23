package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy17Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy17Model extends GeoModel<FadEnemy17Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy17Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_17.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy17Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_17.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy17Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_17.animation.json");
    }
}
