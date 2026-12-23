package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc4Model;
import com.blackberry.fadversion2.entity.npcs.Npc4Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc4Renderer extends GeoEntityRenderer<Npc4Entity> {

    public Npc4Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc4Model());
    }
}
