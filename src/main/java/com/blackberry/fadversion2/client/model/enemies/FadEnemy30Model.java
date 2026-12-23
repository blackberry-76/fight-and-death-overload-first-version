package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy30Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy30Model extends GeoModel<FadEnemy30Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy30Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_30.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy30Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_30.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy30Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_30.animation.json");
    }
}
