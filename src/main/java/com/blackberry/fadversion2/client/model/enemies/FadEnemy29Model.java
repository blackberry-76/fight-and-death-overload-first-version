package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy29Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy29Model extends GeoModel<FadEnemy29Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy29Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_29.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy29Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_29.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy29Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_29.animation.json");
    }
}
