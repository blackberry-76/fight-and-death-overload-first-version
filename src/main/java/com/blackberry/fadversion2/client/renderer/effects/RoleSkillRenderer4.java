package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel4;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity4;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer4 extends GeoEntityRenderer<RoleSkillEntity4> {

    public RoleSkillRenderer4(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel4());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity4 animatable) {
        return 0f;
    }
}
