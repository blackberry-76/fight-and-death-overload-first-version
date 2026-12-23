package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity6;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel6 extends GeoModel<RoleSkillEntity6> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity6 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/6.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity6 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/6.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity6 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/6.animation.json");
    }
}
