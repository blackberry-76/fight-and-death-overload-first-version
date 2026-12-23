package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy21Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy21Model extends GeoModel<FadEnemy21Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy21Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_21.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy21Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_21.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy21Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_21.animation.json");
    }
}
