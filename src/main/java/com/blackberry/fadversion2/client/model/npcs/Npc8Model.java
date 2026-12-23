package com.blackberry.fadversion2.client.model.npcs;

import com.blackberry.fadversion2.entity.npcs.Npc8Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class Npc8Model extends GeoModel<Npc8Entity> {

    @Override
    public ResourceLocation getModelResource(Npc8Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/npc_8.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Npc8Entity entity) {
        return switch (entity.getEmoteState()) {
            case 1 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_8_e1.png");
            case 2 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_8_e2.png");
            case 3 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_8_e3.png");
            case 4 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_8_e4.png");
            case 5 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_8_e5.png");
            default -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_8.png");
        };
    }

    @Override
    public ResourceLocation getAnimationResource(Npc8Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/npc_8.animation.json");
    }
}
