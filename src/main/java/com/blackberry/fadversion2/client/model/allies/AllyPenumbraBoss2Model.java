package com.blackberry.fadversion2.client.model.allies;

import com.blackberry.fadversion2.entity.allies.AllyPenumbraBoss2Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class AllyPenumbraBoss2Model extends GeoModel<AllyPenumbraBoss2Entity> {

    @Override
    public ResourceLocation getModelResource(AllyPenumbraBoss2Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/ally_penumbra_boss_2.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(AllyPenumbraBoss2Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/ally_penumbra_boss_2.png");
    }

    @Override
    public ResourceLocation getAnimationResource(AllyPenumbraBoss2Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/ally_penumbra_boss_2.animation.json");
    }
}
