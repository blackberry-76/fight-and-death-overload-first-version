package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc2Model;
import com.blackberry.fadversion2.entity.npcs.Npc2Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc2Renderer extends GeoEntityRenderer<Npc2Entity> {

    public Npc2Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc2Model());
    }
}
