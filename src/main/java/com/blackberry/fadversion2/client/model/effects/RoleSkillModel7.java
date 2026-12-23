package com.blackberry.fadversion2.client.model.effects;

import com.blackberry.fadversion2.entity.effects.RoleSkillEntity7;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RoleSkillModel7 extends GeoModel<RoleSkillEntity7> {

    @Override
    public ResourceLocation getModelResource(RoleSkillEntity7 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/role_skills/7.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(RoleSkillEntity7 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/role_skills/7.png");
    }

    @Override
    public ResourceLocation getAnimationResource(RoleSkillEntity7 entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/role_skills/7.animation.json");
    }
}
