package com.blackberry.fadversion2.client.model.allies;

import com.blackberry.fadversion2.entity.allies.AllyPenumbraBoss4Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class AllyPenumbraBoss4Model extends GeoModel<AllyPenumbraBoss4Entity> {

    @Override
    public ResourceLocation getModelResource(AllyPenumbraBoss4Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/ally_penumbra_boss_4.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(AllyPenumbraBoss4Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/ally_penumbra_boss_4.png");
    }

    @Override
    public ResourceLocation getAnimationResource(AllyPenumbraBoss4Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/ally_penumbra_boss_4.animation.json");
    }
}
