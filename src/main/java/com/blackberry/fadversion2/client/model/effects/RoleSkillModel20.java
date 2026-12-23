package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity20;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel20 extends GeoModel<RoleSkillEntity20> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity20 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/20.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity20 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/20.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity20 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/20.animation.json");
    }
}
