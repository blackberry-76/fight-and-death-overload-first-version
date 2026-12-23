package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy6Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy6Model extends GeoModel<FadEnemy6Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy6Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_6.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy6Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_6.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy6Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_6.animation.json");
    }
}
