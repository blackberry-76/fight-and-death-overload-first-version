package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc11Model;
import com.blackberry.fadversion2.entity.npcs.Npc11Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc11Renderer extends GeoEntityRenderer<Npc11Entity> {

    public Npc11Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc11Model());
    }
}
