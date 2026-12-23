package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel5;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity5;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer5 extends GeoEntityRenderer<RoleSkillEntity5> {

    public RoleSkillRenderer5(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel5());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity5 animatable) {
        return 0f;
    }
}
