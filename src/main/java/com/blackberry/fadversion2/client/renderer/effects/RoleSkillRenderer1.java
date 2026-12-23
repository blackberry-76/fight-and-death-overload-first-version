package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel1;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity1;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer1 extends GeoEntityRenderer<RoleSkillEntity1> {

    public RoleSkillRenderer1(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel1());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity1 animatable) {
        return 0f;
    }
}
