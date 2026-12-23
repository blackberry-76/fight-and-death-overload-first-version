package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy5Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy5Model extends GeoModel<FadEnemy5Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy5Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_5.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy5Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_5.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy5Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_5.animation.json");
    }
}
