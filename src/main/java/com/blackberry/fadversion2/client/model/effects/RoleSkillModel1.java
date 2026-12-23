package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity1;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel1 extends GeoModel<RoleSkillEntity1> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity1 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/1.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity1 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/1.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity1 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/1.animation.json");
    }
}
