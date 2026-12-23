package com.blackberry.fadversion2.client.renderer.projectile;

import com.blackberry.fadversion2.entity.projectile.BounceProjectileEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class BounceProjectileRenderer extends EntityRenderer<BounceProjectileEntity> {

    public BounceProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    // 不渲染任何東西，效果完全交給 datapack 粒子
    @Override
    public void render(BounceProjectileEntity entity, float entityYaw, float partialTick,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        // 故意留空
    }

    @Override
    public ResourceLocation getTextureLocation(BounceProjectileEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/empty.png");
    }
}
