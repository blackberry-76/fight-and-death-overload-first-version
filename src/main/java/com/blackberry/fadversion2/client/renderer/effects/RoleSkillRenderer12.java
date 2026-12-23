package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel12;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity12;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer12 extends GeoEntityRenderer<RoleSkillEntity12> {

    public RoleSkillRenderer12(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel12());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity12 animatable) {
        return 0f;
    }
}
