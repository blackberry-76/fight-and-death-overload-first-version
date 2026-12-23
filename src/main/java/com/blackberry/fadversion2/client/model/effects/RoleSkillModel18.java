package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity18;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel18 extends GeoModel<RoleSkillEntity18> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity18 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/18.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity18 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/18.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity18 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/18.animation.json");
    }
}
