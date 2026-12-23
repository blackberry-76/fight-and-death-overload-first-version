package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel6;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity6;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer6 extends GeoEntityRenderer<RoleSkillEntity6> {

    public RoleSkillRenderer6(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel6());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity6 animatable) {
        return 0f;
    }
}
