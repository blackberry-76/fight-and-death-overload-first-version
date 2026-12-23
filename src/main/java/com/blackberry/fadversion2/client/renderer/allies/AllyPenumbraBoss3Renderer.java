package com.blackberry.fadversion2.client.renderer.allies;

import com.blackberry.fadversion2.client.model.allies.AllyPenumbraBoss3Model;
import com.blackberry.fadversion2.entity.allies.AllyPenumbraBoss3Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class AllyPenumbraBoss3Renderer extends GeoEntityRenderer<AllyPenumbraBoss3Entity> {

    public AllyPenumbraBoss3Renderer(EntityRendererProvider.Context context) {
        super(context, new AllyPenumbraBoss3Model());
    }

    @Override
    protected float getDeathMaxRotation(AllyPenumbraBoss3Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(AllyPenumbraBoss3Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
