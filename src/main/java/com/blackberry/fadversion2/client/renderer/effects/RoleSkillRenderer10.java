package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel10;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity10;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer10 extends GeoEntityRenderer<RoleSkillEntity10> {

    public RoleSkillRenderer10(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel10());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity10 animatable) {
        return 0f;
    }
}
