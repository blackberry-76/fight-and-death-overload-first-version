package com.blackberry.fadversion2.events;

import com.blackberry.fadversion2.BlackberryFadversion2;
import com.blackberry.fadversion2.network.FadHudPayload;
import com.blackberry.fadversion2.network.FadSkillHudPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.ScoreHolder;
import net.minecraft.world.scores.Scoreboard;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

@EventBusSubscriber(modid = BlackberryFadversion2.MOD_ID)
public class FadServerEvents {

    private static int tickCounter = 0;
    private static final int BROADCAST_INTERVAL = 10;

    // 技能圖示記分板名稱（順序對應槽 0-4）
    private static final String[] SKILL_SCOREBOARD_NAMES = {
            "icon_role_1",
            "icon_role_2",
            "icon_role_3",
            "icon_role_4",
            "icon_role_passive"
    };

    // 玩家離線時通知隊友移除
    @SubscribeEvent
    public static void onPlayerLogout(net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedOutEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer leaving)) return;

        var server    = leaving.getServer();
        if (server == null) return;
        Scoreboard scoreboard = server.getScoreboard();
        PlayerTeam team       = scoreboard.getPlayerTeam("player");
        if (team == null) return;

        // 確認離線玩家在 team=player
        PlayerTeam leavingTeam = scoreboard.getPlayersTeam(leaving.getScoreboardName());
        if (leavingTeam == null || !leavingTeam.getName().equals("player")) return;

        // 用 fVal3 = -1 當作「移除」訊號
        FadHudPayload removePayload = new FadHudPayload(
                FadHudPayload.TEAM_UPDATE,
                leaving.getScoreboardName(),
                0f, 0f, -1f, 0f, 0
        );

        for (ServerPlayer target : server.getPlayerList().getPlayers()) {
            if (target == leaving) continue;
            PlayerTeam targetTeam = scoreboard.getPlayersTeam(target.getScoreboardName());
            if (targetTeam == null || !targetTeam.getName().equals("player")) continue;
            PacketDistributor.sendToPlayer(target, removePayload);
        }
    }

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        tickCounter++;
        if (tickCounter % BROADCAST_INTERVAL != 0) return;

        var server = event.getServer();
        Scoreboard scoreboard = server.getScoreboard();
        Objective manaObj     = scoreboard.getObjective("mana");
        Objective baseManaObj = scoreboard.getObjective("base_mana");

        PlayerTeam team = scoreboard.getPlayerTeam("player");
        if (team == null) return;

        List<ServerPlayer> allPlayers = server.getPlayerList().getPlayers();

        for (ServerPlayer target : allPlayers) {
            PlayerTeam myTeam = scoreboard.getPlayersTeam(target.getScoreboardName());
            if (myTeam == null || !myTeam.getName().equals("player")) continue;

            for (String memberName : team.getPlayers()) {
                // 只處理真正的玩家，過濾掉假 entity
                ServerPlayer member = server.getPlayerList().getPlayerByName(memberName);
                if (member == null) continue;

                // hp ratio
                float hpRatio = 0f;
                if (member != null) {
                    float hp    = member.getHealth();
                    float maxHp = member.getMaxHealth();
                    hpRatio = maxHp > 0 ? Math.min(hp / maxHp, 1f) : 0f;
                }

                // mana ratio
                float manaRatio = 0f;
                if (manaObj != null && baseManaObj != null) {
                    var holder   = ScoreHolder.forNameOnly(memberName);
                    var manaInfo = scoreboard.getPlayerScoreInfo(holder, manaObj);
                    var baseInfo = scoreboard.getPlayerScoreInfo(holder, baseManaObj);
                    int mana     = manaInfo != null ? manaInfo.value() : 0;
                    int baseMana = baseInfo != null ? baseInfo.value() : 0;
                    manaRatio = baseMana > 0 ? Math.min((float) mana / baseMana, 1f) : 0f;
                }

                // isDead tag → 用 fVal3 傳 1.0 代表死亡
                float isDead = member.getTags().contains("death") ? 1f : 0f;

                FadHudPayload payload = new FadHudPayload(
                        FadHudPayload.TEAM_UPDATE,
                        memberName,
                        hpRatio,
                        manaRatio,
                        isDead, 0f, 0
                );
                PacketDistributor.sendToPlayer(target, payload);
            }
        }

        // ── 推送技能圖示值給每位玩家（直接對自己，不用 team 過濾）──
        // 因為 client scoreboard 不同步沒有 displayslot 的 objective，
        // 所以必須由 server 主動讀取並推送。
        for (ServerPlayer player : allPlayers) {
            ScoreHolder holder = ScoreHolder.forNameOnly(player.getScoreboardName());
            for (int slot = 0; slot < SKILL_SCOREBOARD_NAMES.length; slot++) {
                Objective obj = scoreboard.getObjective(SKILL_SCOREBOARD_NAMES[slot]);
                int value = 0;
                if (obj != null) {
                    var info = scoreboard.getPlayerScoreInfo(holder, obj);
                    value = info != null ? info.value() : 0;
                }
                PacketDistributor.sendToPlayer(player,
                        new FadSkillHudPayload(FadSkillHudPayload.SKILL_ICON_UPDATE, slot, value, 0, 0));
            }
        }
    }
}
