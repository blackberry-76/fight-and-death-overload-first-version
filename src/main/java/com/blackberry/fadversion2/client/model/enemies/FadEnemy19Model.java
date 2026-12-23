package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy19Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy19Model extends GeoModel<FadEnemy19Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy19Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_19.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy19Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_19.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy19Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_19.animation.json");
    }
}
