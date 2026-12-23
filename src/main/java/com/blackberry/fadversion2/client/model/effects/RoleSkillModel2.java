package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity2;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel2 extends GeoModel<RoleSkillEntity2> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity2 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/2.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity2 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/2.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity2 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/2.animation.json");
    }
}
