package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel15;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity15;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer15 extends GeoEntityRenderer<RoleSkillEntity15> {

    public RoleSkillRenderer15(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel15());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity15 animatable) {
        return 0f;
    }
}
