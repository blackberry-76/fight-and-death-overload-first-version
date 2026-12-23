package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy27Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy27Model extends GeoModel<FadEnemy27Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy27Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_27.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy27Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_27.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy27Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_27.animation.json");
    }
}
