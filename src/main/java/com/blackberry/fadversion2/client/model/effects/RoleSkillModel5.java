package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity5;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel5 extends GeoModel<RoleSkillEntity5> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity5 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/5.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity5 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/5.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity5 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/5.animation.json");
    }
}
