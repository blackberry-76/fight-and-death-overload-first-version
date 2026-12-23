package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity10;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel10 extends GeoModel<RoleSkillEntity10> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity10 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/10.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity10 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/10.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity10 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/10.animation.json");
    }
}
