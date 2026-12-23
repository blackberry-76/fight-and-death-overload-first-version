package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity9;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel9 extends GeoModel<RoleSkillEntity9> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity9 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/9.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity9 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/9.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity9 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/9.animation.json");
    }
}
