package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy20Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy20Model extends GeoModel<FadEnemy20Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy20Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_20.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy20Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_20.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy20Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_20.animation.json");
    }
}
