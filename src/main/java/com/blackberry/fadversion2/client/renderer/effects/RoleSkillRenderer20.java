package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel20;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity20;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer20 extends GeoEntityRenderer<RoleSkillEntity20> {

    public RoleSkillRenderer20(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel20());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity20 animatable) {
        return 0f;
    }
}
