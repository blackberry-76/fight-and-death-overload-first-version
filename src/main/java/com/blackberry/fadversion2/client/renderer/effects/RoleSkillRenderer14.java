package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel14;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity14;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer14 extends GeoEntityRenderer<RoleSkillEntity14> {

    public RoleSkillRenderer14(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel14());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity14 animatable) {
        return 0f;
    }
}
