package com.blackberry.fadversion2.client.model.allies;

import com.blackberry.fadversion2.entity.allies.AllyPenumbraNormalEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class AllyPenumbraNormalModel extends GeoModel<AllyPenumbraNormalEntity> {

    @Override
    public ResourceLocation getModelResource(AllyPenumbraNormalEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/ally_penumbra_normal.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(AllyPenumbraNormalEntity entity) {
        return switch (entity.getSkin()) {
            case 1 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/ally_penumbra_normal_2.png");
            case 2 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/ally_penumbra_normal_3.png");
            default -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/ally_penumbra_normal.png");
        };
    }

    @Override
    public ResourceLocation getAnimationResource(AllyPenumbraNormalEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/ally_penumbra_normal.animation.json");
    }
}
