package com.blackberry.fadversion2.item;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.ScoreHolder;
import net.minecraft.world.scores.Scoreboard;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;

/**
 * 所有 Fad 系列武器（近戰／遠程）共用的行為邏輯，寫成靜態工具方法而非父類別。
 *
 * 之所以不用「共用抽象類別 + 繼承」的設計，是因為 Java 不支援多重繼承：
 * 近戰武器需要繼承 SwordItem（拿到原版揮砍傷害/掃擊行為），遠程武器繼承
 * 一般 Item，兩者不能同時再繼承同一個自訂的 FadWeaponItemBase。
 * 改用「介面 IFadWeapon + 這裡的靜態方法」的組合方式，讓兩種武器類別
 * 各自繼承正確的原版基底，同時把 use() 內部的重複邏輯抽出來共用一份。
 *
 * 用法：武器類別實作 IFadWeapon，在覆寫的 use() 裡呼叫
 * FadWeaponBehavior.handleUse(...)，把處理結果直接回傳即可。
 */
public final class FadWeaponBehavior {

    private static final String SCOREBOARD_OBJECTIVE = "fad_item_use";

    /**
     * 冷卻時間（tick），近戰／遠程武器共用同一個全域設定，可透過 /fad cooldown
     * 指令動態調整（改一次，所有 20 把武器一起套用新的冷卻長度）。
     * 預設 108 tick（5.4 秒）。
     */
    private static int cooldownTicks = 108;

    private FadWeaponBehavior() {}

    /** 由 /fad cooldown 指令呼叫，動態調整冷卻時間。 */
    public static void setCooldownTicks(int ticks) {
        cooldownTicks = Math.max(0, ticks);
    }

    public static int getCooldownTicks() {
        return cooldownTicks;
    }

    /**
     * 處理右鍵使用的共用邏輯：冷卻判斷、觸發 attack 動畫、計分板 +1。
     * 冷卻長度統一讀取這個類別內的全域 cooldownTicks（近戰/遠程武器共用同一份，
     * 可透過 /fad cooldown 指令一次調整全部 20 把武器）。
     *
     * 冷卻採「組內聯動」：用了任何一把近戰武器，全部 10 把近戰武器一起進冷卻；
     * 用了任何一把遠程武器，全部 10 把遠程武器一起進冷卻；近戰／遠程兩組互不影響
     * （對應「玩家不會同時持有兩種武器類型」的平衡設計）。
     *
     * @param item 呼叫方的 Item 實例本身（用於判斷冷卻中與否，以及決定要
     *             一起進冷卻的同組武器清單，見 sameGroupWeapons）
     */
    public static InteractionResultHolder<ItemStack> handleUse(
            Item item, Level level, Player player, InteractionHand hand) {

        ItemStack stack = player.getItemInHand(hand);

        if (cooldownTicks > 0 && player.getCooldowns().isOnCooldown(item)) {
            if (!level.isClientSide) {
                level.playSound(null, player.getX(), player.getY(), player.getZ(),
                        SoundEvents.FIRE_EXTINGUISH, SoundSource.PLAYERS, 0.5f, 1.4f);
            }
            return InteractionResultHolder.fail(stack);
        }

        if (level instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer
                && item instanceof GeoItem geoItem) {
            if (cooldownTicks > 0) {
                // 觸發者自己 + 同組（近戰或遠程）其他所有武器，一起進冷卻。
                for (Item groupMember : sameGroupWeapons(item)) {
                    player.getCooldowns().addCooldown(groupMember, cooldownTicks);
                }
            }

            geoItem.triggerAnim(player, GeoItem.getOrAssignId(stack, serverLevel), "controller", "attack");
            incrementScoreboard(serverPlayer);
        }

        // 用 pass（不是 success）：success 會讓 client 端額外觸發原版的持物揮動反饋，
        // 跟我們自己的 GeckoLib attack 動畫疊加，造成「先播原版揮動、才播 attack」
        // 的詭異雙重動畫（這是官方 wiki 範例 use() 回傳 super.use() 而非 success 的原因，
        // 我們雖然不是走 super.use()，但同樣需要避開 success 這個會觸發額外反饋的結果碼）。
        return InteractionResultHolder.pass(stack);
    }

    /**
     * 傳入一把武器，回傳「跟它同一組」的所有武器（含它自己）。
     * 近戰武器（IFadWeapon 且 item instanceof FadMeleeWeaponItem 的判斷交給呼叫端類型）
     * 回傳全部 10 把近戰；遠程武器回傳全部 10 把遠程。
     *
     * 這裡用 instanceof 判斷組別而不是額外開一個「武器類型」欄位，因為
     * FadMeleeWeaponItem／FadRangeWeaponItem 這兩個類別本身就已經是最直接的
     * 分組依據，不需要重複定義。
     */
    private static java.util.List<Item> sameGroupWeapons(Item item) {
        if (item instanceof FadMeleeWeaponItem) {
            return new java.util.ArrayList<>(
                    com.blackberry.fadversion2.registry.ItemRegistry.MELEE_WEAPONS.values().stream()
                            .map(net.neoforged.neoforge.registries.DeferredHolder::get)
                            .map(i -> (Item) i)
                            .toList());
        }
        if (item instanceof FadRangeWeaponItem) {
            return new java.util.ArrayList<>(
                    com.blackberry.fadversion2.registry.ItemRegistry.RANGE_WEAPONS.values().stream()
                            .map(net.neoforged.neoforge.registries.DeferredHolder::get)
                            .map(i -> (Item) i)
                            .toList());
        }
        // 不屬於已知分組（例如未來的 special_melee_weapon 這類獨立武器）：只影響自己。
        return java.util.List.of(item);
    }

    private static void incrementScoreboard(ServerPlayer player) {
        ServerLevel serverLevel = player.serverLevel();
        Scoreboard scoreboard = serverLevel.getServer().getScoreboard();
        Objective objective = scoreboard.getObjective(SCOREBOARD_OBJECTIVE);
        if (objective == null) {
            // Objective 尚未建立（使用者需自行 /scoreboard objectives add fad_item_use dummy）
            return;
        }
        ScoreHolder scoreHolder = ScoreHolder.forNameOnly(player.getScoreboardName());
        scoreboard.getOrCreatePlayerScore(scoreHolder, objective).add(1);
    }

    /**
     * 共用的 idle/attack 動畫 predicate，武器類別在 registerControllers 裡
     * 把這個方法參考傳給 AnimationController 當作 handler。
     */
    public static <T extends software.bernie.geckolib.animatable.GeoAnimatable> PlayState idlePredicate(AnimationState<T> state) {
        return state.setAndContinue(RawAnimation.begin().thenLoop("idle"));
    }

    /**
     * 共用的 createGeoRenderer 邏輯：回傳一個延遲建立、快取住的 FadWeaponRenderer。
     * 武器類別在 createGeoRenderer(consumer) 裡呼叫這個方法取得 GeoRenderProvider 傳給 consumer。
     *
     * 型別參數 T 由呼叫端推斷（呼叫端是武器類別自己，例如 FadMeleeWeaponItem，
     * 天然滿足 Item & GeoAnimatable 邊界），避免在這裡寫死一個不滿足邊界的具體型別。
     */
    /**
     * 共用的 initializeClient 邏輯：讓武器套用原版弩（CROSSBOW_HOLD）的持拿舉手姿勢。
     * 這是 NeoForge 官方擴展點（IClientItemExtensions#getArmPose），不需要 Mixin
     * 也不需要繼承 CrossbowItem，只要武器在手上（不論有沒有右鍵）就會套用，
     * 跟 GeckoLib 的 createGeoRenderer（另一條獨立機制，控制武器模型本身的骨骼動畫）
     * 互不影響，可以同時存在同一個 IClientItemExtensions 匿名物件裡。
     *
     * 武器類別在覆寫的 initializeClient(consumer) 裡呼叫這個方法即可。
     */
    /**
     * 共用的 createGeoRenderer 邏輯：回傳一個延遲建立、快取住的 FadWeaponRenderer。
     * 武器類別在 createGeoRenderer(consumer) 裡呼叫這個方法取得 GeoRenderProvider 傳給 consumer。
     *
     * 型別參數 T 由呼叫端推斷（呼叫端是武器類別自己，例如 FadMeleeWeaponItem，
     * 天然滿足 Item & GeoAnimatable 邊界），避免在這裡寫死一個不滿足邊界的具體型別。
     */
    public static <T extends Item & software.bernie.geckolib.animatable.GeoAnimatable>
            software.bernie.geckolib.animatable.client.GeoRenderProvider createRenderProvider(Class<T> ignored) {
        return new software.bernie.geckolib.animatable.client.GeoRenderProvider() {
            private BlockEntityWithoutLevelRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getGeoItemRenderer() {
                if (this.renderer == null) {
                    this.renderer = new com.blackberry.fadversion2.client.renderer.item.FadWeaponRenderer<T>();
                }
                return this.renderer;
            }
        };
    }

    /**
     * 共用的 initializeClient 邏輯：讓武器套用原版弩（CROSSBOW_HOLD）的持拿舉手姿勢。
     * 這是 NeoForge 官方擴展點（IClientItemExtensions#getArmPose），不需要 Mixin
     * 也不需要繼承 CrossbowItem，只要武器在手上（不論有沒有右鍵）就會套用，
     * 跟 GeckoLib 的 createGeoRenderer（另一條獨立機制，控制武器模型本身的骨骼動畫）
     * 互不影響，可以同時存在同一個 IClientItemExtensions 匿名物件裡。
     *
     * 武器類別在覆寫的 initializeClient(consumer) 裡呼叫這個方法即可。
     */
    public static void initializeClientArmPose(
            java.util.function.Consumer<net.neoforged.neoforge.client.extensions.common.IClientItemExtensions> consumer) {
        consumer.accept(new net.neoforged.neoforge.client.extensions.common.IClientItemExtensions() {
            @Override
            public net.minecraft.client.model.HumanoidModel.ArmPose getArmPose(
                    net.minecraft.world.entity.LivingEntity entityLiving,
                    InteractionHand hand,
                    ItemStack itemStack) {
                return net.minecraft.client.model.HumanoidModel.ArmPose.CROSSBOW_HOLD;
            }
        });
    }
}
