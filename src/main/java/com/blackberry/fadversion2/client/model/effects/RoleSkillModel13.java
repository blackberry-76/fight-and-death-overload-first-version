package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity13;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel13 extends GeoModel<RoleSkillEntity13> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity13 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/13.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity13 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/13.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity13 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/13.animation.json");
    }
}
