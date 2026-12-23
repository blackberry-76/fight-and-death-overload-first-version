package com.blackberry.fadversion2.events;

import com.blackberry.fadversion2.BlackberryFadversion2;
import com.blackberry.fadversion2.client.renderer.enemies.*;
import com.blackberry.fadversion2.client.renderer.npcs.*;
import com.blackberry.fadversion2.client.renderer.allies.*;
import com.blackberry.fadversion2.client.renderer.effects.*;
import com.blackberry.fadversion2.client.renderer.projectile.*;
import com.blackberry.fadversion2.registry.EntityRegistry;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = BlackberryFadversion2.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(EntityRegistry.MYSTERIOUS_CUBE_1.get(), MysteriousCube1Renderer::new);

        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_1.get(), FadEnemy1Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_2.get(), FadEnemy2Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_3.get(), FadEnemy3Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_4.get(), FadEnemy4Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_5.get(), FadEnemy5Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_6.get(), FadEnemy6Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_7.get(), FadEnemy7Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_8.get(), FadEnemy8Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_9.get(), FadEnemy9Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_10.get(), FadEnemy10Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_11.get(), FadEnemy11Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_12.get(), FadEnemy12Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_13.get(), FadEnemy13Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_14.get(), FadEnemy14Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_15.get(), FadEnemy15Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_16.get(), FadEnemy16Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_17.get(), FadEnemy17Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_18.get(), FadEnemy18Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_19.get(), FadEnemy19Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_20.get(), FadEnemy20Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_21.get(), FadEnemy21Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_22.get(), FadEnemy22Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_23.get(), FadEnemy23Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_24.get(), FadEnemy24Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_25.get(), FadEnemy25Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_26.get(), FadEnemy26Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_27.get(), FadEnemy27Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_28.get(), FadEnemy28Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_29.get(), FadEnemy29Renderer::new);
        event.registerEntityRenderer(EntityRegistry.FAD_ENEMY_30.get(), FadEnemy30Renderer::new);

        event.registerEntityRenderer(EntityRegistry.STAGE_1_BOSS.get(), Stage1BossRenderer::new);
        event.registerEntityRenderer(EntityRegistry.STAGE_2_BOSS.get(), Stage2BossRenderer::new);
        event.registerEntityRenderer(EntityRegistry.STAGE_4_BOSS.get(), Stage4BossRenderer::new);

        event.registerEntityRenderer(EntityRegistry.NPC_1.get(), Npc1Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_2.get(), Npc2Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_3.get(), Npc3Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_4.get(), Npc4Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_5.get(), Npc5Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_6.get(), Npc6Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_7.get(), Npc7Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_8.get(), Npc8Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_9.get(), Npc9Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_10.get(), Npc10Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_11.get(), Npc11Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_12.get(), Npc12Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_13.get(), Npc13Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_14.get(), Npc14Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_15.get(), Npc15Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_16.get(), Npc16Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_17.get(), Npc17Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_18.get(), Npc18Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_19.get(), Npc19Renderer::new);
        event.registerEntityRenderer(EntityRegistry.NPC_20.get(), Npc20Renderer::new);

        event.registerEntityRenderer(EntityRegistry.ALLY_PENUMBRA_NORMAL.get(), AllyPenumbraNormalRenderer::new);
        event.registerEntityRenderer(EntityRegistry.ALLY_PENUMBRA_BOSS_1.get(), AllyPenumbraBoss1Renderer::new);
        event.registerEntityRenderer(EntityRegistry.ALLY_PENUMBRA_BOSS_2.get(), AllyPenumbraBoss2Renderer::new);
        event.registerEntityRenderer(EntityRegistry.ALLY_PENUMBRA_BOSS_3.get(), AllyPenumbraBoss3Renderer::new);
        event.registerEntityRenderer(EntityRegistry.ALLY_PENUMBRA_BOSS_4.get(), AllyPenumbraBoss4Renderer::new);
        event.registerEntityRenderer(EntityRegistry.ALLY_PENUMBRA_BOSS_5.get(), AllyPenumbraBoss5Renderer::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_1.get(), RoleSkillRenderer1::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_2.get(), RoleSkillRenderer2::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_3.get(), RoleSkillRenderer3::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_4.get(), RoleSkillRenderer4::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_5.get(), RoleSkillRenderer5::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_6.get(), RoleSkillRenderer6::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_7.get(), RoleSkillRenderer7::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_8.get(), RoleSkillRenderer8::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_9.get(), RoleSkillRenderer9::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_10.get(), RoleSkillRenderer10::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_11.get(), RoleSkillRenderer11::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_12.get(), RoleSkillRenderer12::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_13.get(), RoleSkillRenderer13::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_14.get(), RoleSkillRenderer14::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_15.get(), RoleSkillRenderer15::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_16.get(), RoleSkillRenderer16::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_17.get(), RoleSkillRenderer17::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_18.get(), RoleSkillRenderer18::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_19.get(), RoleSkillRenderer19::new);
        event.registerEntityRenderer(EntityRegistry.ROLE_SKILL_ENTITY_20.get(), RoleSkillRenderer20::new);
        // Projectiles
        event.registerEntityRenderer(EntityRegistry.BOUNCE_PROJECTILE.get(), BounceProjectileRenderer::new);

    }
}