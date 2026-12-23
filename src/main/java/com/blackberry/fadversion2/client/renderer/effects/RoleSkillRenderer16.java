package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel16;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity16;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer16 extends GeoEntityRenderer<RoleSkillEntity16> {

    public RoleSkillRenderer16(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel16());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity16 animatable) {
        return 0f;
    }
}
