package com.blackberry.fadversion2.client.model.allies;

import com.blackberry.fadversion2.entity.allies.AllyPenumbraBoss1Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class AllyPenumbraBoss1Model extends GeoModel<AllyPenumbraBoss1Entity> {

    @Override
    public ResourceLocation getModelResource(AllyPenumbraBoss1Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/ally_penumbra_boss_1.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(AllyPenumbraBoss1Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/ally_penumbra_boss_1.png");
    }

    @Override
    public ResourceLocation getAnimationResource(AllyPenumbraBoss1Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/ally_penumbra_boss_1.animation.json");
    }
}
