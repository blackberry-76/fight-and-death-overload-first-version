package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc5Model;
import com.blackberry.fadversion2.entity.npcs.Npc5Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc5Renderer extends GeoEntityRenderer<Npc5Entity> {

    public Npc5Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc5Model());
    }
}
