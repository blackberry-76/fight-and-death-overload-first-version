package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy25Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy25Model extends GeoModel<FadEnemy25Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy25Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_25.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy25Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_25.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy25Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_25.animation.json");
    }
}
