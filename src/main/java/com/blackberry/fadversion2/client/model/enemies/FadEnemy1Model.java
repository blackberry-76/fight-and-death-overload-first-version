package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy1Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy1Model extends GeoModel<FadEnemy1Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy1Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_1.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy1Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_1.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy1Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_1.animation.json");
    }
}
