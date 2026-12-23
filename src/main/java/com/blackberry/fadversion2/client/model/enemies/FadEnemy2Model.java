package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.FadEnemy2Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FadEnemy2Model extends GeoModel<FadEnemy2Entity> {

    @Override
    public ResourceLocation getModelResource(FadEnemy2Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/fad_enemy_2.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadEnemy2Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/fad_enemy_2.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadEnemy2Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/fad_enemy_2.animation.json");
    }
}
