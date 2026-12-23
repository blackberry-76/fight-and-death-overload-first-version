package com.blackberry.fadversion2.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record SpyglassPayload(boolean enable) implements CustomPacketPayload {

    public static final Type<SpyglassPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "spyglass"));

    public static final StreamCodec<ByteBuf, SpyglassPayload> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.BOOL, SpyglassPayload::enable,
                    SpyglassPayload::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
