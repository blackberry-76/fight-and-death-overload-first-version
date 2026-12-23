package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy11Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy11Model extends GeoModel<FadEnemy11Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy11Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_11.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy11Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_11.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy11Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_11.animation.json");
    }
}
