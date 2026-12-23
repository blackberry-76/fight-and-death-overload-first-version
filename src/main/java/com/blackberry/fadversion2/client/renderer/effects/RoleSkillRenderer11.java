package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel11;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity11;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer11 extends GeoEntityRenderer<RoleSkillEntity11> {

    public RoleSkillRenderer11(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel11());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity11 animatable) {
        return 0f;
    }
}
