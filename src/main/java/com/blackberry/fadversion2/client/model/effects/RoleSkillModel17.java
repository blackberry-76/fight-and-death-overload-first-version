package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity17;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel17 extends GeoModel<RoleSkillEntity17> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity17 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/17.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity17 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/17.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity17 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/17.animation.json");
    }
}
