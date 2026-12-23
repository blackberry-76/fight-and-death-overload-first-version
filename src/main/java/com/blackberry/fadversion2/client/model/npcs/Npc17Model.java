package com.blackberry.fadversion2.client.model.npcs;

import com.blackberry.fadversion2.entity.npcs.Npc17Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class Npc17Model extends GeoModel<Npc17Entity> {

    @Override
    public ResourceLocation getModelResource(Npc17Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/npc_17.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Npc17Entity entity) {
        return switch (entity.getEmoteState()) {
            case 1 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_17_e1.png");
            case 2 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_17_e2.png");
            case 3 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_17_e3.png");
            case 4 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_17_e4.png");
            case 5 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_17_e5.png");
            default -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_17.png");
        };
    }

    @Override
    public ResourceLocation getAnimationResource(Npc17Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/npc_17.animation.json");
    }
}
