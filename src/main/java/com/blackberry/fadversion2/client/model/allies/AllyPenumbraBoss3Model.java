package com.blackberry.fadversion2.client.model.allies;

import com.blackberry.fadversion2.entity.allies.AllyPenumbraBoss3Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class AllyPenumbraBoss3Model extends GeoModel<AllyPenumbraBoss3Entity> {

    @Override
    public ResourceLocation getModelResource(AllyPenumbraBoss3Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/ally_penumbra_boss_3.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(AllyPenumbraBoss3Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/ally_penumbra_boss_3.png");
    }

    @Override
    public ResourceLocation getAnimationResource(AllyPenumbraBoss3Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/ally_penumbra_boss_3.animation.json");
    }
}
