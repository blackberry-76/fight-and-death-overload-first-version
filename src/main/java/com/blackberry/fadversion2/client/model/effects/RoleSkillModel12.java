package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity12;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel12 extends GeoModel<RoleSkillEntity12> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity12 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/12.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity12 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/12.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity12 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/12.animation.json");
    }
}
