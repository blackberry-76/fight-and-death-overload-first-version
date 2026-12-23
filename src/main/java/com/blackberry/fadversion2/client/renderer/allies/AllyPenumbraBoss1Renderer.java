package com.blackberry.fadversion2.client.renderer.allies;

import com.blackberry.fadversion2.client.model.allies.AllyPenumbraBoss1Model;
import com.blackberry.fadversion2.entity.allies.AllyPenumbraBoss1Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class AllyPenumbraBoss1Renderer extends GeoEntityRenderer<AllyPenumbraBoss1Entity> {

    public AllyPenumbraBoss1Renderer(EntityRendererProvider.Context context) {
        super(context, new AllyPenumbraBoss1Model());
    }

    @Override
    protected float getDeathMaxRotation(AllyPenumbraBoss1Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(AllyPenumbraBoss1Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
