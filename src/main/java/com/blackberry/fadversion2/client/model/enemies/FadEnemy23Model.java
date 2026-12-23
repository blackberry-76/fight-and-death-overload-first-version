package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy23Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy23Model extends GeoModel<FadEnemy23Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy23Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_23.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy23Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_23.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy23Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_23.animation.json");
    }
}
