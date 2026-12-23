package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity19;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel19 extends GeoModel<RoleSkillEntity19> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity19 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/19.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity19 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/19.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity19 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/19.animation.json");
    }
}
