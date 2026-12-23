package com.blackberry.fadversion2.registry;

import com.blackberry.fadversion2.BlackberryFadversion2;
import com.blackberry.fadversion2.entity.enemies.*;
import com.blackberry.fadversion2.entity.npcs.*;
import com.blackberry.fadversion2.entity.allies.*;
import com.blackberry.fadversion2.entity.effects.*;
import com.blackberry.fadversion2.entity.projectile.*;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;

public class EntityRegistry {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, BlackberryFadversion2.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<MysteriousCube1Entity>> MYSTERIOUS_CUBE_1 =
            ENTITY_TYPES.register("mysterious_cube_1", () -> EntityType.Builder.of(MysteriousCube1Entity::new, MobCategory.MONSTER).sized(1.0f, 1.0f).build("mysterious_cube_1"));

    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy1Entity>> FAD_ENEMY_1 = ENTITY_TYPES.register("fad_enemy_1", () -> EntityType.Builder.of(FadEnemy1Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_1"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy2Entity>> FAD_ENEMY_2 = ENTITY_TYPES.register("fad_enemy_2", () -> EntityType.Builder.of(FadEnemy2Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_2"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy3Entity>> FAD_ENEMY_3 = ENTITY_TYPES.register("fad_enemy_3", () -> EntityType.Builder.of(FadEnemy3Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_3"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy4Entity>> FAD_ENEMY_4 = ENTITY_TYPES.register("fad_enemy_4", () -> EntityType.Builder.of(FadEnemy4Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_4"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy5Entity>> FAD_ENEMY_5 = ENTITY_TYPES.register("fad_enemy_5", () -> EntityType.Builder.of(FadEnemy5Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_5"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy6Entity>> FAD_ENEMY_6 = ENTITY_TYPES.register("fad_enemy_6", () -> EntityType.Builder.of(FadEnemy6Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_6"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy7Entity>> FAD_ENEMY_7 = ENTITY_TYPES.register("fad_enemy_7", () -> EntityType.Builder.of(FadEnemy7Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_7"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy8Entity>> FAD_ENEMY_8 = ENTITY_TYPES.register("fad_enemy_8", () -> EntityType.Builder.of(FadEnemy8Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_8"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy9Entity>> FAD_ENEMY_9 = ENTITY_TYPES.register("fad_enemy_9", () -> EntityType.Builder.of(FadEnemy9Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_9"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy10Entity>> FAD_ENEMY_10 = ENTITY_TYPES.register("fad_enemy_10", () -> EntityType.Builder.of(FadEnemy10Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_10"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy11Entity>> FAD_ENEMY_11 = ENTITY_TYPES.register("fad_enemy_11", () -> EntityType.Builder.of(FadEnemy11Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_11"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy12Entity>> FAD_ENEMY_12 = ENTITY_TYPES.register("fad_enemy_12", () -> EntityType.Builder.of(FadEnemy12Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_12"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy13Entity>> FAD_ENEMY_13 = ENTITY_TYPES.register("fad_enemy_13", () -> EntityType.Builder.of(FadEnemy13Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_13"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy14Entity>> FAD_ENEMY_14 = ENTITY_TYPES.register("fad_enemy_14", () -> EntityType.Builder.of(FadEnemy14Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_14"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy15Entity>> FAD_ENEMY_15 = ENTITY_TYPES.register("fad_enemy_15", () -> EntityType.Builder.of(FadEnemy15Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_15"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy16Entity>> FAD_ENEMY_16 = ENTITY_TYPES.register("fad_enemy_16", () -> EntityType.Builder.of(FadEnemy16Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_16"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy17Entity>> FAD_ENEMY_17 = ENTITY_TYPES.register("fad_enemy_17", () -> EntityType.Builder.of(FadEnemy17Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_17"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy18Entity>> FAD_ENEMY_18 = ENTITY_TYPES.register("fad_enemy_18", () -> EntityType.Builder.of(FadEnemy18Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_18"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy19Entity>> FAD_ENEMY_19 = ENTITY_TYPES.register("fad_enemy_19", () -> EntityType.Builder.of(FadEnemy19Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_19"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy20Entity>> FAD_ENEMY_20 = ENTITY_TYPES.register("fad_enemy_20", () -> EntityType.Builder.of(FadEnemy20Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_20"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy21Entity>> FAD_ENEMY_21 = ENTITY_TYPES.register("fad_enemy_21", () -> EntityType.Builder.of(FadEnemy21Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_21"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy22Entity>> FAD_ENEMY_22 = ENTITY_TYPES.register("fad_enemy_22", () -> EntityType.Builder.of(FadEnemy22Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_22"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy23Entity>> FAD_ENEMY_23 = ENTITY_TYPES.register("fad_enemy_23", () -> EntityType.Builder.of(FadEnemy23Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_23"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy24Entity>> FAD_ENEMY_24 = ENTITY_TYPES.register("fad_enemy_24", () -> EntityType.Builder.of(FadEnemy24Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_24"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy25Entity>> FAD_ENEMY_25 = ENTITY_TYPES.register("fad_enemy_25", () -> EntityType.Builder.of(FadEnemy25Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_25"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy26Entity>> FAD_ENEMY_26 = ENTITY_TYPES.register("fad_enemy_26", () -> EntityType.Builder.of(FadEnemy26Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_26"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy27Entity>> FAD_ENEMY_27 = ENTITY_TYPES.register("fad_enemy_27", () -> EntityType.Builder.of(FadEnemy27Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_27"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy28Entity>> FAD_ENEMY_28 = ENTITY_TYPES.register("fad_enemy_28", () -> EntityType.Builder.of(FadEnemy28Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_28"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy29Entity>> FAD_ENEMY_29 = ENTITY_TYPES.register("fad_enemy_29", () -> EntityType.Builder.of(FadEnemy29Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_29"));
    public static final DeferredHolder<EntityType<?>, EntityType<FadEnemy30Entity>> FAD_ENEMY_30 = ENTITY_TYPES.register("fad_enemy_30", () -> EntityType.Builder.of(FadEnemy30Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("fad_enemy_30"));

    // Boss
    public static final DeferredHolder<EntityType<?>, EntityType<Stage1BossEntity>> STAGE_1_BOSS =
            ENTITY_TYPES.register("stage_1_boss", () -> EntityType.Builder.of(Stage1BossEntity::new, MobCategory.MONSTER).sized(0.8f, 2.0f).build("stage_1_boss"));
    public static final DeferredHolder<EntityType<?>, EntityType<Stage2BossEntity>> STAGE_2_BOSS =
            ENTITY_TYPES.register("stage_2_boss", () -> EntityType.Builder.of(Stage2BossEntity::new, MobCategory.MONSTER).sized(0.8f, 2.0f).build("stage_2_boss"));
    public static final DeferredHolder<EntityType<?>, EntityType<Stage4BossEntity>> STAGE_4_BOSS =
            ENTITY_TYPES.register("stage_4_boss", () -> EntityType.Builder.of(Stage4BossEntity::new, MobCategory.MONSTER).sized(0.8f, 2.0f).build("stage_4_boss"));

    public static final DeferredHolder<EntityType<?>, EntityType<Npc1Entity>> NPC_1 = ENTITY_TYPES.register("npc_1", () -> EntityType.Builder.of(Npc1Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_1"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc2Entity>> NPC_2 = ENTITY_TYPES.register("npc_2", () -> EntityType.Builder.of(Npc2Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_2"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc3Entity>> NPC_3 = ENTITY_TYPES.register("npc_3", () -> EntityType.Builder.of(Npc3Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_3"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc4Entity>> NPC_4 = ENTITY_TYPES.register("npc_4", () -> EntityType.Builder.of(Npc4Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_4"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc5Entity>> NPC_5 = ENTITY_TYPES.register("npc_5", () -> EntityType.Builder.of(Npc5Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_5"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc6Entity>> NPC_6 = ENTITY_TYPES.register("npc_6", () -> EntityType.Builder.of(Npc6Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_6"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc7Entity>> NPC_7 = ENTITY_TYPES.register("npc_7", () -> EntityType.Builder.of(Npc7Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_7"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc8Entity>> NPC_8 = ENTITY_TYPES.register("npc_8", () -> EntityType.Builder.of(Npc8Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_8"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc9Entity>> NPC_9 = ENTITY_TYPES.register("npc_9", () -> EntityType.Builder.of(Npc9Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_9"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc10Entity>> NPC_10 = ENTITY_TYPES.register("npc_10", () -> EntityType.Builder.of(Npc10Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_10"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc11Entity>> NPC_11 = ENTITY_TYPES.register("npc_11", () -> EntityType.Builder.of(Npc11Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_11"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc12Entity>> NPC_12 = ENTITY_TYPES.register("npc_12", () -> EntityType.Builder.of(Npc12Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_12"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc13Entity>> NPC_13 = ENTITY_TYPES.register("npc_13", () -> EntityType.Builder.of(Npc13Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_13"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc14Entity>> NPC_14 = ENTITY_TYPES.register("npc_14", () -> EntityType.Builder.of(Npc14Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_14"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc15Entity>> NPC_15 = ENTITY_TYPES.register("npc_15", () -> EntityType.Builder.of(Npc15Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_15"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc16Entity>> NPC_16 = ENTITY_TYPES.register("npc_16", () -> EntityType.Builder.of(Npc16Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_16"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc17Entity>> NPC_17 = ENTITY_TYPES.register("npc_17", () -> EntityType.Builder.of(Npc17Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_17"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc18Entity>> NPC_18 = ENTITY_TYPES.register("npc_18", () -> EntityType.Builder.of(Npc18Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_18"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc19Entity>> NPC_19 = ENTITY_TYPES.register("npc_19", () -> EntityType.Builder.of(Npc19Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_19"));
    public static final DeferredHolder<EntityType<?>, EntityType<Npc20Entity>> NPC_20 = ENTITY_TYPES.register("npc_20", () -> EntityType.Builder.of(Npc20Entity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("npc_20"));

    // Allies
    public static final DeferredHolder<EntityType<?>, EntityType<AllyPenumbraNormalEntity>> ALLY_PENUMBRA_NORMAL =
            ENTITY_TYPES.register("ally_penumbra_normal", () -> EntityType.Builder.of(AllyPenumbraNormalEntity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("ally_penumbra_normal"));

    public static final DeferredHolder<EntityType<?>, EntityType<AllyPenumbraBoss1Entity>> ALLY_PENUMBRA_BOSS_1 =
            ENTITY_TYPES.register("ally_penumbra_boss_1", () -> EntityType.Builder.of(AllyPenumbraBoss1Entity::new, MobCategory.CREATURE).sized(0.8f, 2.0f).build("ally_penumbra_boss_1"));

    public static final DeferredHolder<EntityType<?>, EntityType<AllyPenumbraBoss2Entity>> ALLY_PENUMBRA_BOSS_2 =
            ENTITY_TYPES.register("ally_penumbra_boss_2", () -> EntityType.Builder.of(AllyPenumbraBoss2Entity::new, MobCategory.CREATURE).sized(0.8f, 2.0f).build("ally_penumbra_boss_2"));
    public static final DeferredHolder<EntityType<?>, EntityType<AllyPenumbraBoss3Entity>> ALLY_PENUMBRA_BOSS_3 =
            ENTITY_TYPES.register("ally_penumbra_boss_3", () -> EntityType.Builder.of(AllyPenumbraBoss3Entity::new, MobCategory.CREATURE).sized(0.8f, 2.0f).build("ally_penumbra_boss_3"));
    public static final DeferredHolder<EntityType<?>, EntityType<AllyPenumbraBoss4Entity>> ALLY_PENUMBRA_BOSS_4 =
            ENTITY_TYPES.register("ally_penumbra_boss_4", () -> EntityType.Builder.of(AllyPenumbraBoss4Entity::new, MobCategory.CREATURE).sized(0.8f, 2.0f).build("ally_penumbra_boss_4"));
    public static final DeferredHolder<EntityType<?>, EntityType<AllyPenumbraBoss5Entity>> ALLY_PENUMBRA_BOSS_5 =
            ENTITY_TYPES.register("ally_penumbra_boss_5", () -> EntityType.Builder.of(AllyPenumbraBoss5Entity::new, MobCategory.CREATURE).sized(0.8f, 2.0f).build("ally_penumbra_boss_5"));


    // Effects
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity1>> ROLE_SKILL_ENTITY_1 =
            ENTITY_TYPES.register("role_skill_entity_1", () -> EntityType.Builder.of(RoleSkillEntity1::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_1"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity2>> ROLE_SKILL_ENTITY_2 =
            ENTITY_TYPES.register("role_skill_entity_2", () -> EntityType.Builder.of(RoleSkillEntity2::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_2"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity3>> ROLE_SKILL_ENTITY_3 =
            ENTITY_TYPES.register("role_skill_entity_3", () -> EntityType.Builder.of(RoleSkillEntity3::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_3"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity4>> ROLE_SKILL_ENTITY_4 =
            ENTITY_TYPES.register("role_skill_entity_4", () -> EntityType.Builder.of(RoleSkillEntity4::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_4"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity5>> ROLE_SKILL_ENTITY_5 =
            ENTITY_TYPES.register("role_skill_entity_5", () -> EntityType.Builder.of(RoleSkillEntity5::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_5"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity6>> ROLE_SKILL_ENTITY_6 =
            ENTITY_TYPES.register("role_skill_entity_6", () -> EntityType.Builder.of(RoleSkillEntity6::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_6"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity7>> ROLE_SKILL_ENTITY_7 =
            ENTITY_TYPES.register("role_skill_entity_7", () -> EntityType.Builder.of(RoleSkillEntity7::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_7"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity8>> ROLE_SKILL_ENTITY_8 =
            ENTITY_TYPES.register("role_skill_entity_8", () -> EntityType.Builder.of(RoleSkillEntity8::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_8"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity9>> ROLE_SKILL_ENTITY_9 =
            ENTITY_TYPES.register("role_skill_entity_9", () -> EntityType.Builder.of(RoleSkillEntity9::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_9"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity10>> ROLE_SKILL_ENTITY_10 =
            ENTITY_TYPES.register("role_skill_entity_10", () -> EntityType.Builder.of(RoleSkillEntity10::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_10"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity11>> ROLE_SKILL_ENTITY_11 =
            ENTITY_TYPES.register("role_skill_entity_11", () -> EntityType.Builder.of(RoleSkillEntity11::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_11"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity12>> ROLE_SKILL_ENTITY_12 =
            ENTITY_TYPES.register("role_skill_entity_12", () -> EntityType.Builder.of(RoleSkillEntity12::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_12"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity13>> ROLE_SKILL_ENTITY_13 =
            ENTITY_TYPES.register("role_skill_entity_13", () -> EntityType.Builder.of(RoleSkillEntity13::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_13"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity14>> ROLE_SKILL_ENTITY_14 =
            ENTITY_TYPES.register("role_skill_entity_14", () -> EntityType.Builder.of(RoleSkillEntity14::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_14"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity15>> ROLE_SKILL_ENTITY_15 =
            ENTITY_TYPES.register("role_skill_entity_15", () -> EntityType.Builder.of(RoleSkillEntity15::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_15"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity16>> ROLE_SKILL_ENTITY_16 =
            ENTITY_TYPES.register("role_skill_entity_16", () -> EntityType.Builder.of(RoleSkillEntity16::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_16"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity17>> ROLE_SKILL_ENTITY_17 =
            ENTITY_TYPES.register("role_skill_entity_17", () -> EntityType.Builder.of(RoleSkillEntity17::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_17"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity18>> ROLE_SKILL_ENTITY_18 =
            ENTITY_TYPES.register("role_skill_entity_18", () -> EntityType.Builder.of(RoleSkillEntity18::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_18"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity19>> ROLE_SKILL_ENTITY_19 =
            ENTITY_TYPES.register("role_skill_entity_19", () -> EntityType.Builder.of(RoleSkillEntity19::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_19"));
    public static final DeferredHolder<EntityType<?>, EntityType<RoleSkillEntity20>> ROLE_SKILL_ENTITY_20 =
            ENTITY_TYPES.register("role_skill_entity_20", () -> EntityType.Builder.of(RoleSkillEntity20::new, MobCategory.MISC).sized(1.0f, 1.0f).build("role_skill_entity_20"));

    // Projectiles
    public static final DeferredHolder<EntityType<?>, EntityType<BounceProjectileEntity>> BOUNCE_PROJECTILE =
            ENTITY_TYPES.register("bounce_projectile", () -> EntityType.Builder
                    .<BounceProjectileEntity>of(BounceProjectileEntity::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .build("bounce_projectile"));

    public static void register(IEventBus modEventBus) {
        ENTITY_TYPES.register(modEventBus);
    }
}