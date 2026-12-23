package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel3;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity3;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer3 extends GeoEntityRenderer<RoleSkillEntity3> {

    public RoleSkillRenderer3(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel3());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity3 animatable) {
        return 0f;
    }
}
