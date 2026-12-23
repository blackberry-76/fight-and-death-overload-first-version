package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy10Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy10Model extends GeoModel<FadEnemy10Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy10Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_10.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy10Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_10.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy10Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_10.animation.json");
    }
}
