package com.blackberry.fadversion2.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/**
 * HUD payload.
 *
 * LOADING     : intVal = totalTicks
 * IMAGE       : text1=path, fVal1=w, fVal2=h, fVal3=offsetX, fVal4=offsetY, intVal=duration
 * TEAM_UPDATE : text1=playerName, fVal1=hpRatio, fVal2=manaRatio
 */
public record FadHudPayload(
        int    hudType,
        String text1,
        float  fVal1,
        float  fVal2,
        float  fVal3,
        float  fVal4,
        int    intVal
) implements CustomPacketPayload {

    public static final int LOADING     = 0;
    public static final int IMAGE       = 1;
    public static final int TEAM_UPDATE = 2;

    public static final Type<FadHudPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "fad_hud"));

    public static final StreamCodec<ByteBuf, FadHudPayload> STREAM_CODEC =
            new StreamCodec<>() {
                @Override
                public FadHudPayload decode(ByteBuf buf) {
                    int hudType = buf.readInt();
                    int len = buf.readInt();
                    String text1 = buf.readCharSequence(len, java.nio.charset.StandardCharsets.UTF_8).toString();
                    float f1 = buf.readFloat();
                    float f2 = buf.readFloat();
                    float f3 = buf.readFloat();
                    float f4 = buf.readFloat();
                    int iv = buf.readInt();
                    return new FadHudPayload(hudType, text1, f1, f2, f3, f4, iv);
                }

                @Override
                public void encode(ByteBuf buf, FadHudPayload p) {
                    buf.writeInt(p.hudType());
                    byte[] b = p.text1().getBytes(java.nio.charset.StandardCharsets.UTF_8);
                    buf.writeInt(b.length);
                    buf.writeBytes(b);
                    buf.writeFloat(p.fVal1());
                    buf.writeFloat(p.fVal2());
                    buf.writeFloat(p.fVal3());
                    buf.writeFloat(p.fVal4());
                    buf.writeInt(p.intVal());
                }
            };

    @Override
    public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
