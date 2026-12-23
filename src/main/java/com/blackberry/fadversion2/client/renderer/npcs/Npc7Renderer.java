package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc7Model;
import com.blackberry.fadversion2.entity.npcs.Npc7Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc7Renderer extends GeoEntityRenderer<Npc7Entity> {

    public Npc7Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc7Model());
    }
}
