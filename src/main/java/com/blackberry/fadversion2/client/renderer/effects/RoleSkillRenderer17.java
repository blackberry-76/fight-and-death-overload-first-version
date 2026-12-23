package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel17;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity17;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer17 extends GeoEntityRenderer<RoleSkillEntity17> {

    public RoleSkillRenderer17(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel17());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity17 animatable) {
        return 0f;
    }
}
