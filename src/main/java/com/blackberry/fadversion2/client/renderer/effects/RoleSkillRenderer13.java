package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel13;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity13;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer13 extends GeoEntityRenderer<RoleSkillEntity13> {

    public RoleSkillRenderer13(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel13());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity13 animatable) {
        return 0f;
    }
}
