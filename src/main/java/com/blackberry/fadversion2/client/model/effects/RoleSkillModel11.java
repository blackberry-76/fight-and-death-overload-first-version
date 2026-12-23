package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity11;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel11 extends GeoModel<RoleSkillEntity11> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity11 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/11.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity11 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/11.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity11 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/11.animation.json");
    }
}
