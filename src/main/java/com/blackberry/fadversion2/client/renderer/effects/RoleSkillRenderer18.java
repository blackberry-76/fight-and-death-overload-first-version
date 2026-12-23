package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel18;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity18;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer18 extends GeoEntityRenderer<RoleSkillEntity18> {

    public RoleSkillRenderer18(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel18());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity18 animatable) {
        return 0f;
    }
}
