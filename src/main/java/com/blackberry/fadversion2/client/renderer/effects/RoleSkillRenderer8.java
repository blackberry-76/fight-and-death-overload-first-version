package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel8;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity8;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer8 extends GeoEntityRenderer<RoleSkillEntity8> {

    public RoleSkillRenderer8(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel8());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity8 animatable) {
        return 0f;
    }
}
