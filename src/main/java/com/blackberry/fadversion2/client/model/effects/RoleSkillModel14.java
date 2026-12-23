package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity14;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel14 extends GeoModel<RoleSkillEntity14> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity14 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/14.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity14 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/14.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity14 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/14.animation.json");
    }
}
