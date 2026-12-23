package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel2;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity2;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer2 extends GeoEntityRenderer<RoleSkillEntity2> {

    public RoleSkillRenderer2(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel2());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity2 animatable) {
        return 0f;
    }
}
