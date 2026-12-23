package com.blackberry.fadversion2.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/**
 * Skill HUD payload — Server → Client。
 *
 * hudType == SKILL_ICON_UPDATE：
 *   slot      (int) : 0-3=技能1-4, 4=被動
 *   intVal    (int) : 圖示值（記分板的分數）；10000 = 隱藏
 *   totalTicks(int) : 忽略（填 0）
 *   remaining (int) : 忽略（填 0）
 *
 * hudType == SKILL_COOLDOWN：
 *   slot      (int) : 0-4
 *   intVal    (int) : 忽略（填 0）
 *   totalTicks(int) : 原始總 tick
 *   remaining (int) : 剩餘 tick（封包發出當下的值）
 */
public record FadSkillHudPayload(
        int hudType,
        int slot,
        int intVal,
        int totalTicks,
        int remainingTicks
) implements CustomPacketPayload {

    public static final int SKILL_ICON_UPDATE = 0;
    public static final int SKILL_COOLDOWN    = 1;

    public static final Type<FadSkillHudPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "fad_skill_hud"));

    public static final StreamCodec<ByteBuf, FadSkillHudPayload> STREAM_CODEC =
            new StreamCodec<>() {
                @Override
                public FadSkillHudPayload decode(ByteBuf buf) {
                    int hudType   = buf.readInt();
                    int slot      = buf.readInt();
                    int intVal    = buf.readInt();
                    int total     = buf.readInt();
                    int remaining = buf.readInt();
                    return new FadSkillHudPayload(hudType, slot, intVal, total, remaining);
                }

                @Override
                public void encode(ByteBuf buf, FadSkillHudPayload p) {
                    buf.writeInt(p.hudType());
                    buf.writeInt(p.slot());
                    buf.writeInt(p.intVal());
                    buf.writeInt(p.totalTicks());
                    buf.writeInt(p.remainingTicks());
                }
            };

    @Override
    public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
