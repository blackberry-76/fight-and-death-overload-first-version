package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy22Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy22Model extends GeoModel<FadEnemy22Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy22Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_22.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy22Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_22.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy22Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_22.animation.json");
    }
}
