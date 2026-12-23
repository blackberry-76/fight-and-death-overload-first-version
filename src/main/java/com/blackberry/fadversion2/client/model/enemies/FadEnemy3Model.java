package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy3Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy3Model extends GeoModel<FadEnemy3Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy3Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_3.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy3Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_3.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy3Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_3.animation.json");
    }
}
