package com.blackberry.fadversion2.client.renderer.effects;

import com.blackberry.fadversion2.client.model.effects.RoleSkillModel9;
import com.blackberry.fadversion2.entity.effects.RoleSkillEntity9;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RoleSkillRenderer9 extends GeoEntityRenderer<RoleSkillEntity9> {

    public RoleSkillRenderer9(EntityRendererProvider.Context context) {
        super(context, new RoleSkillModel9());
    }

    @Override
    protected float getDeathMaxRotation(RoleSkillEntity9 animatable) {
        return 0f;
    }
}
