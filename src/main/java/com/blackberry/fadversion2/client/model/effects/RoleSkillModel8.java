package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity8;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel8 extends GeoModel<RoleSkillEntity8> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity8 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/8.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity8 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/8.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity8 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/8.animation.json");
    }
}
