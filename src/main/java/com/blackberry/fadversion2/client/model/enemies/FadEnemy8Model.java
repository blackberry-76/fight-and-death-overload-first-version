package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy8Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy8Model extends GeoModel<FadEnemy8Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy8Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_8.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy8Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_8.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy8Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_8.animation.json");
    }
}
