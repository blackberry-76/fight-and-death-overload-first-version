package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel7;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity7;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer7 extends GeoEntityRenderer<RoleSkillEntity7> {

    public RoleSkillRenderer7(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel7());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity7 animatable) {
        return 0f;
    }
}
