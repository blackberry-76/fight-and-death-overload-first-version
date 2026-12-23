package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity3;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel3 extends GeoModel<RoleSkillEntity3> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity3 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/3.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity3 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/3.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity3 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/3.animation.json");
    }
}
