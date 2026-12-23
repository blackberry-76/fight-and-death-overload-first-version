package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc15Model;
import com.blackberry.fadversion2.entity.npcs.Npc15Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc15Renderer extends GeoEntityRenderer<Npc15Entity> {

    public Npc15Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc15Model());
    }
}
