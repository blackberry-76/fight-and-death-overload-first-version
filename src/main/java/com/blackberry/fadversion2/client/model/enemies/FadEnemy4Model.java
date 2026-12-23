package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy4Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy4Model extends GeoModel<FadEnemy4Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy4Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_4.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy4Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_4.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy4Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_4.animation.json");
    }
}
