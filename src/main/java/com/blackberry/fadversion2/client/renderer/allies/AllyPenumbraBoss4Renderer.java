package com.blackberry.fadversion2.client.renderer.allies;

import com.blackberry.fadversion2.client.model.allies.AllyPenumbraBoss4Model;
import com.blackberry.fadversion2.entity.allies.AllyPenumbraBoss4Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class AllyPenumbraBoss4Renderer extends GeoEntityRenderer<AllyPenumbraBoss4Entity> {

    public AllyPenumbraBoss4Renderer(EntityRendererProvider.Context context) {
        super(context, new AllyPenumbraBoss4Model());
    }

    @Override
    protected float getDeathMaxRotation(AllyPenumbraBoss4Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(AllyPenumbraBoss4Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
