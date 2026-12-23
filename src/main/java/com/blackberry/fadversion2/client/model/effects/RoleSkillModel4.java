package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity4;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel4 extends GeoModel<RoleSkillEntity4> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity4 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/4.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity4 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/4.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity4 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/4.animation.json");
    }
}
