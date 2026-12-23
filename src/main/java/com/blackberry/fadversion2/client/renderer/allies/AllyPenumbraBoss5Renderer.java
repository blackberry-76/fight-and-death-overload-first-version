package com.blackberry.fadversion2.client.renderer.allies;

import com.blackberry.fadversion2.client.model.allies.AllyPenumbraBoss5Model;
import com.blackberry.fadversion2.entity.allies.AllyPenumbraBoss5Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class AllyPenumbraBoss5Renderer extends GeoEntityRenderer<AllyPenumbraBoss5Entity> {

    public AllyPenumbraBoss5Renderer(EntityRendererProvider.Context context) {
        super(context, new AllyPenumbraBoss5Model());
    }

    @Override
    protected float getDeathMaxRotation(AllyPenumbraBoss5Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(AllyPenumbraBoss5Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
