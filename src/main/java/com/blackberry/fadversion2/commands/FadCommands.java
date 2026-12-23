package com.blackberry.fadversion2.commands;

import com.blackberry.fadversion2.cutscenes.FadCutsceneManager;
import com.blackberry.fadversion2.cutscenes.Stage1BossCutscene;
import com.blackberry.fadversion2.item.FadMeleeWeaponItem;
import com.blackberry.fadversion2.item.FadWeaponBehavior;
import com.blackberry.fadversion2.network.FadHudPayload;
import com.blackberry.fadversion2.network.FadSkillHudPayload;
import com.blackberry.fadversion2.network.FadVfxPayload;
import com.blackberry.fadversion2.network.SpyglassPayload;
import com.blackberry.fadversion2.util.FadChainManager;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.coordinates.Vec3Argument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.Collection;

public class FadCommands {

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();

        dispatcher.register(
                Commands.literal("fad")

                        // ── /fad taunt ────────────────────────────────────────
                        .then(Commands.literal("taunt")
                                .then(Commands.argument("attacker", EntityArgument.entities())
                                        .then(Commands.argument("target", EntityArgument.entity())
                                                .executes(ctx -> {
                                                    Collection<? extends net.minecraft.world.entity.Entity> attackers =
                                                            EntityArgument.getEntities(ctx, "attacker");
                                                    net.minecraft.world.entity.Entity targetEntity =
                                                            EntityArgument.getEntity(ctx, "target");
                                                    if (!(targetEntity instanceof LivingEntity target)) {
                                                        ctx.getSource().sendFailure(Component.literal("目標必須是生物！"));
                                                        return 0;
                                                    }
                                                    int count = 0;
                                                    for (var entity : attackers) {
                                                        if (entity instanceof Mob mob) { mob.setTarget(target); count++; }
                                                    }
                                                    final int finalCount = count;
                                                    ctx.getSource().sendSuccess(
                                                            () -> Component.literal("已讓 " + finalCount + " 個生物攻擊目標"), true);
                                                    return finalCount;
                                                })
                                        )
                                )
                        )

                        // ── /fad knockback ─────────────────────────────────────
                        .then(Commands.literal("knockback")
                                .then(Commands.argument("targets", EntityArgument.entities())
                                        .then(Commands.argument("strength", FloatArgumentType.floatArg(0))
                                                .then(Commands.literal("from")
                                                        .then(Commands.argument("origin_entity", EntityArgument.entity())
                                                                .executes(ctx -> {
                                                                    Collection<? extends net.minecraft.world.entity.Entity> targets =
                                                                            EntityArgument.getEntities(ctx, "targets");
                                                                    float strength = FloatArgumentType.getFloat(ctx, "strength");
                                                                    Vec3 origin = EntityArgument.getEntity(ctx, "origin_entity").position();
                                                                    return applyForce(ctx.getSource(), targets, origin, strength, false);
                                                                })
                                                        )
                                                        .then(Commands.argument("origin_pos", Vec3Argument.vec3())
                                                                .executes(ctx -> {
                                                                    Collection<? extends net.minecraft.world.entity.Entity> targets =
                                                                            EntityArgument.getEntities(ctx, "targets");
                                                                    float strength = FloatArgumentType.getFloat(ctx, "strength");
                                                                    Vec3 origin = Vec3Argument.getVec3(ctx, "origin_pos");
                                                                    return applyForce(ctx.getSource(), targets, origin, strength, false);
                                                                })
                                                        )
                                                )
                                        )
                                )
                        )

                        // ── /fad cutscene ──────────────────────────────────────
                        .then(Commands.literal("cutscene")
                                .then(Commands.literal("common")
                                        .then(Commands.argument("targets", EntityArgument.players())
                                                .then(Commands.argument("center", Vec3Argument.vec3())
                                                        .then(Commands.argument("yaw", FloatArgumentType.floatArg(-360f, 360f))
                                                                .executes(ctx -> {
                                                                    Collection<ServerPlayer> players =
                                                                            EntityArgument.getPlayers(ctx, "targets");
                                                                    Vec3 center = Vec3Argument.getVec3(ctx, "center");
                                                                    float yaw   = FloatArgumentType.getFloat(ctx, "yaw");
                                                                    return startCutsceneCommon(ctx.getSource(), players, center, yaw);
                                                                })
                                                        )
                                                )
                                        )
                                )
                        )

                        // ── /fad pull ──────────────────────────────────────────
                        .then(Commands.literal("pull")
                                .then(Commands.argument("targets", EntityArgument.entities())
                                        .then(Commands.argument("strength", FloatArgumentType.floatArg(0))
                                                .then(Commands.literal("from")
                                                        .then(Commands.argument("origin_entity", EntityArgument.entity())
                                                                .executes(ctx -> {
                                                                    Collection<? extends net.minecraft.world.entity.Entity> targets =
                                                                            EntityArgument.getEntities(ctx, "targets");
                                                                    float strength = FloatArgumentType.getFloat(ctx, "strength");
                                                                    Vec3 origin = EntityArgument.getEntity(ctx, "origin_entity").position();
                                                                    return applyForce(ctx.getSource(), targets, origin, strength, true);
                                                                })
                                                        )
                                                        .then(Commands.argument("origin_pos", Vec3Argument.vec3())
                                                                .executes(ctx -> {
                                                                    Collection<? extends net.minecraft.world.entity.Entity> targets =
                                                                            EntityArgument.getEntities(ctx, "targets");
                                                                    float strength = FloatArgumentType.getFloat(ctx, "strength");
                                                                    Vec3 origin = Vec3Argument.getVec3(ctx, "origin_pos");
                                                                    return applyForce(ctx.getSource(), targets, origin, strength, true);
                                                                })
                                                        )
                                                )
                                        )
                                )
                        )

                        // ── /fad spyglass on|off ───────────────────────────────
                        .then(Commands.literal("spyglass")
                                .then(Commands.literal("on")
                                        .executes(ctx -> {
                                            ServerPlayer p = ctx.getSource().getPlayerOrException();
                                            PacketDistributor.sendToPlayer(p, new SpyglassPayload(true));
                                            ctx.getSource().sendSuccess(() -> Component.literal("望遠鏡視角已開啟"), false);
                                            return 1;
                                        })
                                )
                                .then(Commands.literal("off")
                                        .executes(ctx -> {
                                            ServerPlayer p = ctx.getSource().getPlayerOrException();
                                            PacketDistributor.sendToPlayer(p, new SpyglassPayload(false));
                                            ctx.getSource().sendSuccess(() -> Component.literal("望遠鏡視角已關閉"), false);
                                            return 1;
                                        })
                                )
                        )

                        // ── /fad dash <targets> <speed> ──────────────────────
                        .then(Commands.literal("dash")
                                .then(Commands.argument("targets", EntityArgument.players())
                                        .then(Commands.argument("speed", FloatArgumentType.floatArg(0.1f, 10f))
                                                .executes(ctx -> {
                                                    var players = EntityArgument.getPlayers(ctx, "targets");
                                                    float speed = FloatArgumentType.getFloat(ctx, "speed");
                                                    for (ServerPlayer p : players) {
                                                        Vec3 dir = com.blackberry.fadversion2.util.FadDashManager.getMoveDirection(p);
                                                        p.setDeltaMovement(
                                                                dir.x * speed,
                                                                p.getDeltaMovement().y,
                                                                dir.z * speed
                                                        );
                                                        p.hurtMarked = true;
                                                    }
                                                    final int fc = players.size();
                                                    ctx.getSource().sendSuccess(
                                                            () -> Component.literal("衝刺 " + fc + " 個玩家"), true);
                                                    return fc;
                                                })
                                        )
                                )
                        )

                        // ── /fad chain ───────────────────────────────────────
                        .then(Commands.literal("chain")
                                .then(Commands.argument("target", EntityArgument.entities())
                                        .then(Commands.argument("anchor", EntityArgument.entity())
                                                .then(Commands.argument("max_dist", FloatArgumentType.floatArg(0.5f, 128f))
                                                        .then(Commands.argument("seconds", FloatArgumentType.floatArg(0.1f, 600f))
                                                                .executes(ctx -> chainCmd(ctx, 1.0f))
                                                                .then(Commands.argument("pull_strength", FloatArgumentType.floatArg(0.1f, 5f))
                                                                        .executes(ctx -> chainCmd(ctx,
                                                                                FloatArgumentType.getFloat(ctx, "pull_strength")))
                                                                )
                                                        )
                                                )
                                        )
                                )
                                .then(Commands.literal("release")
                                        .then(Commands.argument("targets", EntityArgument.entities())
                                                .executes(ctx -> {
                                                    var targets = EntityArgument.getEntities(ctx, "targets");
                                                    int count = 0;
                                                    for (var entity : targets) {
                                                        FadChainManager.release(entity);
                                                        count++;
                                                    }
                                                    final int fc = count;
                                                    ctx.getSource().sendSuccess(
                                                            () -> Component.literal("解除 " + fc + " 個實體的鏈條"), true);
                                                    return fc;
                                                })
                                        )
                                )
                        )

                        // ── /fad fly on|off ────────────────────────────────────
                        .then(Commands.literal("fly")
                                .then(Commands.argument("targets", EntityArgument.players())
                                        .then(Commands.literal("on")
                                                .executes(ctx -> {
                                                    var players = EntityArgument.getPlayers(ctx, "targets");
                                                    for (ServerPlayer p : players) {
                                                        p.getAbilities().mayfly = true;
                                                        p.getAbilities().flying = true;
                                                        p.onUpdateAbilities();
                                                    }
                                                    final int fc = players.size();
                                                    ctx.getSource().sendSuccess(
                                                            () -> Component.literal("已開啟 " + fc + " 位玩家的飛行"), true);
                                                    return fc;
                                                })
                                        )
                                        .then(Commands.literal("off")
                                                .executes(ctx -> {
                                                    var players = EntityArgument.getPlayers(ctx, "targets");
                                                    for (ServerPlayer p : players) {
                                                        p.getAbilities().mayfly = false;
                                                        p.getAbilities().flying = false;
                                                        p.onUpdateAbilities();
                                                    }
                                                    final int fc = players.size();
                                                    ctx.getSource().sendSuccess(
                                                            () -> Component.literal("已關閉 " + fc + " 位玩家的飛行"), true);
                                                    return fc;
                                                })
                                        )
                                )
                        )

                        // ── /fad loading <targets> <seconds> ─────────────────
                        .then(Commands.literal("loading")
                                .then(Commands.argument("targets", EntityArgument.players())
                                        .then(Commands.argument("seconds", FloatArgumentType.floatArg(0.5f, 3600f))
                                                .executes(ctx -> {
                                                    var players = EntityArgument.getPlayers(ctx, "targets");
                                                    float seconds = FloatArgumentType.getFloat(ctx, "seconds");
                                                    int totalTicks = Math.round(seconds * 20);
                                                    for (ServerPlayer p : players)
                                                        PacketDistributor.sendToPlayer(p,
                                                                new FadHudPayload(FadHudPayload.LOADING, "", 0f, 0f, 0f, 0f, totalTicks));
                                                    final int fc = players.size();
                                                    ctx.getSource().sendSuccess(
                                                            () -> Component.literal("已對 " + fc + " 位玩家顯示讀條（" + seconds + "s）"), true);
                                                    return fc;
                                                })
                                        )
                                )
                        )

                        // ── /fad image <targets> <path> <w> <h> <x> <y> <ticks>
                        .then(Commands.literal("image")
                                .then(Commands.argument("targets", EntityArgument.players())
                                        .then(Commands.argument("path", StringArgumentType.string())
                                                .then(Commands.argument("width", FloatArgumentType.floatArg(0.01f, 1.0f))
                                                        .then(Commands.argument("height", FloatArgumentType.floatArg(0.01f, 1.0f))
                                                                .then(Commands.argument("x", FloatArgumentType.floatArg(-1.0f, 1.0f))
                                                                        .then(Commands.argument("y", FloatArgumentType.floatArg(-1.0f, 1.0f))
                                                                                .then(Commands.argument("ticks", IntegerArgumentType.integer(1, 72000))
                                                                                        .executes(ctx -> {
                                                                                            var players = EntityArgument.getPlayers(ctx, "targets");
                                                                                            String path = StringArgumentType.getString(ctx, "path");
                                                                                            float w = FloatArgumentType.getFloat(ctx, "width");
                                                                                            float h = FloatArgumentType.getFloat(ctx, "height");
                                                                                            float x = FloatArgumentType.getFloat(ctx, "x");
                                                                                            float y = FloatArgumentType.getFloat(ctx, "y");
                                                                                            int ticks = IntegerArgumentType.getInteger(ctx, "ticks");
                                                                                            for (ServerPlayer p : players)
                                                                                                PacketDistributor.sendToPlayer(p,
                                                                                                        new FadHudPayload(FadHudPayload.IMAGE, path, w, h, x, y, ticks));
                                                                                            final int fc = players.size();
                                                                                            ctx.getSource().sendSuccess(
                                                                                                    () -> Component.literal("已對 " + fc + " 位玩家顯示圖片"), true);
                                                                                            return fc;
                                                                                        })
                                                                                )
                                                                        )
                                                                )
                                                        )
                                                )
                                        )
                                )
                        )

                        // ── /fad vfx ─────────────────────────────────────────
                        .then(Commands.literal("vfx")
                                // /fad vfx shake <targets> <intensity> <ticks>
                                .then(Commands.literal("shake")
                                        .then(Commands.argument("targets", EntityArgument.players())
                                                .then(Commands.argument("intensity", FloatArgumentType.floatArg(0.1f, 20f))
                                                        .then(Commands.argument("ticks", IntegerArgumentType.integer(1, 200))
                                                                .executes(ctx -> {
                                                                    var players = EntityArgument.getPlayers(ctx, "targets");
                                                                    float intensity = FloatArgumentType.getFloat(ctx, "intensity");
                                                                    int ticks = IntegerArgumentType.getInteger(ctx, "ticks");
                                                                    for (ServerPlayer p : players)
                                                                        PacketDistributor.sendToPlayer(p,
                                                                                new FadVfxPayload(FadVfxPayload.SHAKE, intensity, ticks, 0));
                                                                    return players.size();
                                                                })
                                                        )
                                                )
                                        )
                                )
                        )

                        // ── /fad cooldown <seconds> ─────────────────────────────
                        // 設定近戰武器（FadMeleeWeaponItem）的冷卻時間，例如 /fad cooldown 5.4
                        // 所有使用該 Item 的武器（不論 CustomModelData 為何）共享同一條冷卻，
                        // 這是原版 ItemCooldowns 綁在 Item 實例上的預設行為。
                        .then(Commands.literal("cooldown")
                                .then(Commands.argument("seconds", FloatArgumentType.floatArg(0f))
                                        .executes(ctx -> {
                                            float seconds = FloatArgumentType.getFloat(ctx, "seconds");
                                            int ticks = Math.round(seconds * 20f);
                                            FadWeaponBehavior.setCooldownTicks(ticks);
                                            ctx.getSource().sendSuccess(
                                                    () -> Component.literal("近戰武器冷卻時間已設為 " + seconds + " 秒（" + ticks + " tick）"),
                                                    true);
                                            return ticks;
                                        })
                                )
                        )

                        // ── /fad skills <targets> <slot> <cooldown_second> ──────
                        // 設定技能槽冷卻並推送 HUD 封包給指定玩家。
                        // slot: 1=技能1, 2=技能2, 3=技能3, 4=技能4, 5=被動(passive)
                        // cooldown_second: 冷卻秒數（0 = 立即清除冷卻）
                        // 範例：/fad skills @s 1 3.5
                        //       /fad skills @s 5 5
                        .then(Commands.literal("skills")
                                .then(Commands.argument("targets", EntityArgument.players())
                                        .then(Commands.argument("slot", IntegerArgumentType.integer(1, 5))
                                                .then(Commands.argument("cooldown_second", FloatArgumentType.floatArg(0f, 3600f))
                                                        .executes(ctx -> {
                                                            var players = EntityArgument.getPlayers(ctx, "targets");
                                                            int slotNum = IntegerArgumentType.getInteger(ctx, "slot");
                                                            float seconds = FloatArgumentType.getFloat(ctx, "cooldown_second");
                                                            // slot 1-5 → index 0-4
                                                            int slotIndex = slotNum - 1;
                                                            int totalTicks = Math.round(seconds * 20f);
                                                            for (ServerPlayer p : players) {
                                                                PacketDistributor.sendToPlayer(p,
                                                                        new FadSkillHudPayload(
                                                                                FadSkillHudPayload.SKILL_COOLDOWN,
                                                                                slotIndex,
                                                                                0,
                                                                                totalTicks,
                                                                                totalTicks));
                                                            }
                                                            final int fc = players.size();
                                                            final int finalSlotNum = slotNum;
                                                            final float finalSec = seconds;
                                                            ctx.getSource().sendSuccess(
                                                                    () -> Component.literal(
                                                                            "已為 " + fc + " 位玩家設定技能槽 " + finalSlotNum
                                                                            + " 冷卻 " + finalSec + " 秒"),
                                                                    true);
                                                            return fc;
                                                        })
                                                )
                                        )
                                )
                        )
        );
    }

    // ── Helper methods ────────────────────────────────────────────

    private static int startCutsceneCommon(CommandSourceStack source,
                                           Collection<ServerPlayer> players, Vec3 center, float yaw) {
        var cutsceneData = Stage1BossCutscene.build(center, yaw);
        int count = 0;
        for (ServerPlayer player : players) {
            FadCutsceneManager.startCutsceneForPlayer(player, Stage1BossCutscene.INVULN_TICKS, cutsceneData);
            count++;
        }
        final int finalCount = count;
        source.sendSuccess(() -> Component.literal("已為 " + finalCount + " 位玩家播放過場"), true);
        return finalCount;
    }

    private static int applyForce(CommandSourceStack source,
                                  Collection<? extends net.minecraft.world.entity.Entity> targets,
                                  Vec3 origin, float strength, boolean pull) {
        int count = 0;
        for (var entity : targets) {
            if (entity instanceof LivingEntity living) {
                Vec3 dir = living.position().subtract(origin).normalize();
                if (dir.lengthSqr() == 0) dir = new Vec3(0, 1, 0);
                if (pull) dir = dir.scale(-1);
                living.setDeltaMovement(
                        dir.x * strength,
                        dir.y * strength + (pull ? 0.1 : 0.3),
                        dir.z * strength);
                living.hurtMarked = true;
                count++;
            }
        }
        final int fc = count;
        final String action = pull ? "拉向" : "炸飛";
        source.sendSuccess(() -> Component.literal(action + " " + fc + " 個實體"), true);
        return fc;
    }

    /** /fad chain 的共用邏輯 */
    private static int chainCmd(com.mojang.brigadier.context.CommandContext<CommandSourceStack> ctx,
                                float pullStrength) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        var targets  = EntityArgument.getEntities(ctx, "target");
        var anchor   = EntityArgument.getEntity(ctx, "anchor");
        float maxDist = FloatArgumentType.getFloat(ctx, "max_dist");
        float seconds = FloatArgumentType.getFloat(ctx, "seconds");
        int ticks     = Math.round(seconds * 20);
        int count = 0;
        for (var entity : targets) {
            FadChainManager.chain(entity, anchor, maxDist, ticks, pullStrength);
            count++;
        }
        final int fc = count;
        ctx.getSource().sendSuccess(
                () -> Component.literal("鏈住 " + fc + " 個實體，距離 " + maxDist + "，持續 " + seconds + " 秒"), true);
        return fc;
    }

}