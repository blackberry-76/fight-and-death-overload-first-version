package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity16;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel16 extends GeoModel<RoleSkillEntity16> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity16 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/16.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity16 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/16.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity16 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/16.animation.json");
    }
}
