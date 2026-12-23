package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel19;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity19;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer19 extends GeoEntityRenderer<RoleSkillEntity19> {

    public RoleSkillRenderer19(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel19());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity19 animatable) {
        return 0f;
    }
}
