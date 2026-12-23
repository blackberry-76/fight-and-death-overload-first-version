package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc10Model;
import com.blackberry.fadversion2.entity.npcs.Npc10Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc10Renderer extends GeoEntityRenderer<Npc10Entity> {

    public Npc10Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc10Model());
    }
}
