package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity15;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel15 extends GeoModel<RoleSkillEntity15> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity15 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/15.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity15 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/15.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity15 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/15.animation.json");
    }
}
