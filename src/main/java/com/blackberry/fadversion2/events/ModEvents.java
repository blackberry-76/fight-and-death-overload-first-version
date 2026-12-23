package com.blackberry.fadversion2.events;

import com.blackberry.fadversion2.entity.enemies.*;
import com.blackberry.fadversion2.entity.npcs.*;
import com.blackberry.fadversion2.entity.allies.*;
import com.blackberry.fadversion2.entity.effects.*;
import com.blackberry.fadversion2.registry.EntityRegistry;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

public class ModEvents {

    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(EntityRegistry.MYSTERIOUS_CUBE_1.get(), MysteriousCube1Entity.createAttributes().build());

        event.put(EntityRegistry.FAD_ENEMY_1.get(), FadEnemy1Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_2.get(), FadEnemy2Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_3.get(), FadEnemy3Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_4.get(), FadEnemy4Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_5.get(), FadEnemy5Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_6.get(), FadEnemy6Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_7.get(), FadEnemy7Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_8.get(), FadEnemy8Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_9.get(), FadEnemy9Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_10.get(), FadEnemy10Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_11.get(), FadEnemy11Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_12.get(), FadEnemy12Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_13.get(), FadEnemy13Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_14.get(), FadEnemy14Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_15.get(), FadEnemy15Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_16.get(), FadEnemy16Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_17.get(), FadEnemy17Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_18.get(), FadEnemy18Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_19.get(), FadEnemy19Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_20.get(), FadEnemy20Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_21.get(), FadEnemy21Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_22.get(), FadEnemy22Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_23.get(), FadEnemy23Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_24.get(), FadEnemy24Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_25.get(), FadEnemy25Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_26.get(), FadEnemy26Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_27.get(), FadEnemy27Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_28.get(), FadEnemy28Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_29.get(), FadEnemy29Entity.createAttributes().build());
        event.put(EntityRegistry.FAD_ENEMY_30.get(), FadEnemy30Entity.createAttributes().build());

        event.put(EntityRegistry.STAGE_1_BOSS.get(), Stage1BossEntity.createAttributes().build());
        event.put(EntityRegistry.STAGE_2_BOSS.get(), Stage1BossEntity.createAttributes().build());
        event.put(EntityRegistry.STAGE_4_BOSS.get(), Stage4BossEntity.createAttributes().build());

        event.put(EntityRegistry.NPC_1.get(), Npc1Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_2.get(), Npc2Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_3.get(), Npc3Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_4.get(), Npc4Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_5.get(), Npc5Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_6.get(), Npc6Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_7.get(), Npc7Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_8.get(), Npc8Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_9.get(), Npc9Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_10.get(), Npc10Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_11.get(), Npc11Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_12.get(), Npc12Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_13.get(), Npc13Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_14.get(), Npc14Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_15.get(), Npc15Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_16.get(), Npc16Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_17.get(), Npc17Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_18.get(), Npc18Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_19.get(), Npc19Entity.createAttributes().build());
        event.put(EntityRegistry.NPC_20.get(), Npc20Entity.createAttributes().build());
        event.put(EntityRegistry.ALLY_PENUMBRA_NORMAL.get(), AllyPenumbraNormalEntity.createAttributes().build());
        event.put(EntityRegistry.ALLY_PENUMBRA_BOSS_1.get(), AllyPenumbraBoss1Entity.createAttributes().build());
        event.put(EntityRegistry.ALLY_PENUMBRA_BOSS_2.get(), AllyPenumbraBoss2Entity.createAttributes().build());
        event.put(EntityRegistry.ALLY_PENUMBRA_BOSS_3.get(), AllyPenumbraBoss3Entity.createAttributes().build());
        event.put(EntityRegistry.ALLY_PENUMBRA_BOSS_4.get(), AllyPenumbraBoss4Entity.createAttributes().build());
        event.put(EntityRegistry.ALLY_PENUMBRA_BOSS_5.get(), AllyPenumbraBoss5Entity.createAttributes().build());

        // Effects
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_1.get(), RoleSkillEntity1.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_2.get(), RoleSkillEntity2.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_3.get(), RoleSkillEntity3.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_4.get(), RoleSkillEntity4.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_5.get(), RoleSkillEntity5.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_6.get(), RoleSkillEntity6.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_7.get(), RoleSkillEntity7.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_8.get(), RoleSkillEntity8.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_9.get(), RoleSkillEntity9.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_10.get(), RoleSkillEntity10.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_11.get(), RoleSkillEntity11.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_12.get(), RoleSkillEntity12.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_13.get(), RoleSkillEntity13.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_14.get(), RoleSkillEntity14.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_15.get(), RoleSkillEntity15.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_16.get(), RoleSkillEntity16.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_17.get(), RoleSkillEntity17.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_18.get(), RoleSkillEntity18.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_19.get(), RoleSkillEntity19.createAttributes().build());
        event.put(EntityRegistry.ROLE_SKILL_ENTITY_20.get(), RoleSkillEntity20.createAttributes().build());
    }
}