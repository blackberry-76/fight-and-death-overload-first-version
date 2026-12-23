package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc12Model;
import com.blackberry.fadversion2.entity.npcs.Npc12Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc12Renderer extends GeoEntityRenderer<Npc12Entity> {

    public Npc12Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc12Model());
    }
}
