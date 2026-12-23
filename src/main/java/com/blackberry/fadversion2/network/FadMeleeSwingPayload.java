package com.blackberry.fadversion2.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/**
 * Server → Client（廣播給附近玩家）：通知某玩家播放近戰武器揮動動畫。
 * entityId：揮動武器的玩家/實體 ID，讓收到封包的每個 client 都知道「誰」在揮動。
 * swingDurationTicks：揮動動畫要花幾個 tick 播完，client 端插值用。
 */
public record FadMeleeSwingPayload(
        int entityId,
        int swingDurationTicks
) implements CustomPacketPayload {

    public static final Type<FadMeleeSwingPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "fad_melee_swing"));

    public static final StreamCodec<ByteBuf, FadMeleeSwingPayload> STREAM_CODEC =
            new StreamCodec<>() {
                @Override
                public FadMeleeSwingPayload decode(ByteBuf buf) {
                    return new FadMeleeSwingPayload(
                            buf.readInt(),
                            buf.readInt()
                    );
                }

                @Override
                public void encode(ByteBuf buf, FadMeleeSwingPayload payload) {
                    buf.writeInt(payload.entityId());
                    buf.writeInt(payload.swingDurationTicks());
                }
            };

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
