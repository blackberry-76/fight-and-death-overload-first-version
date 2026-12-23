package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc9Model;
import com.blackberry.fadversion2.entity.npcs.Npc9Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc9Renderer extends GeoEntityRenderer<Npc9Entity> {

    public Npc9Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc9Model());
    }
}
