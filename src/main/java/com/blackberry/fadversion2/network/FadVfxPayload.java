package com.blackberry.fadversion2.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/**
 * Server → Client：觸發視覺效果。
 * vfxType: 0=shake, 1=vignette, 2=flash
 */
public record FadVfxPayload(
        int   vfxType,
        float intensity,
        int   durationTicks,
        int   color          // ARGB，vignette 用；shake/flash 忽略
) implements CustomPacketPayload {

    public static final int SHAKE    = 0;
    public static final int VIGNETTE = 1;
    public static final int FLASH    = 2;

    public static final Type<FadVfxPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "fad_vfx"));

    public static final StreamCodec<ByteBuf, FadVfxPayload> STREAM_CODEC =
            new StreamCodec<>() {
                @Override
                public FadVfxPayload decode(ByteBuf buf) {
                    return new FadVfxPayload(
                            buf.readInt(),
                            buf.readFloat(),
                            buf.readInt(),
                            buf.readInt()
                    );
                }

                @Override
                public void encode(ByteBuf buf, FadVfxPayload payload) {
                    buf.writeInt(payload.vfxType());
                    buf.writeFloat(payload.intensity());
                    buf.writeInt(payload.durationTicks());
                    buf.writeInt(payload.color());
                }
            };

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
