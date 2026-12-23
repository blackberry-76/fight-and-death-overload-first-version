package com.blackberry.fadversion2.client.model.enemies;

import com.blackberry.fadversion2.entity.enemies.MysteriousCube1Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MysteriousCube1Model extends GeoModel<MysteriousCube1Entity> {

    @Override
    public ResourceLocation getModelResource(MysteriousCube1Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/mysterious_cube_1.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(MysteriousCube1Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/mysterious_cube_1.png");
    }

    @Override
    public ResourceLocation getAnimationResource(MysteriousCube1Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/mysterious_cube_1.animation.json");
    }
}
