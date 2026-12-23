package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc13Model;
import com.blackberry.fadversion2.entity.npcs.Npc13Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc13Renderer extends GeoEntityRenderer<Npc13Entity> {

    public Npc13Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc13Model());
    }
}
