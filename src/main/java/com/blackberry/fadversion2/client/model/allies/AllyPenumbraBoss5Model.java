package com.blackberry.fadversion2.client.model.allies;

import com.blackberry.fadversion2.entity.allies.AllyPenumbraBoss5Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class AllyPenumbraBoss5Model extends GeoModel<AllyPenumbraBoss5Entity> {

    @Override
    public ResourceLocation getModelResource(AllyPenumbraBoss5Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/ally_penumbra_boss_5.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(AllyPenumbraBoss5Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/ally_penumbra_boss_5.png");
    }

    @Override
    public ResourceLocation getAnimationResource(AllyPenumbraBoss5Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/ally_penumbra_boss_5.animation.json");
    }
}
