package com.blackberry.fadversion2.cutscenes;

import com.finderfeed.fdlib.init.FDScreenEffects;
import com.finderfeed.fdlib.systems.cutscenes.CameraPos;
import com.finderfeed.fdlib.systems.cutscenes.CurveType;
import com.finderfeed.fdlib.systems.cutscenes.CutsceneData;
import com.finderfeed.fdlib.systems.cutscenes.EasingType;
import com.finderfeed.fdlib.systems.screen.screen_effect.instances.datas.ScreenColorData;
import net.minecraft.world.phys.Vec3;

/**
 * Stage 1 Boss 登場過場。
 *
 * 時間軸（ticks）：
 *   0  ~ 25  ：黑屏淡入（遮住玩家傳送瞬移）
 *   25 ~ 120 ：鏡頭繞圓弧推進（主體）
 *   120~ 140 ：黑屏淡出結束
 *   總計：140 ticks（7 秒）
 */
public class Stage1BossCutscene {

    public static final int DURATION_TICKS = 140;
    public static final int INVULN_TICKS   = DURATION_TICKS + 40;

    /**
     * 建立以 center 為圓心的過場資料。
     * @param center  Boss 的世界座標
     * @param bossYaw Boss 的 yaw（朝向），用來讓鏡頭從 Boss 正面開始。
     *                傳入 entity.getYRot() 即可。
     *                若不在意方向，傳 0f。
     */
    public static CutsceneData build(Vec3 center, float bossYaw) {

        // 把 Minecraft yaw（南=0，順時針為正）轉成弧度
        // 鏡頭從 Boss 正前方開始（+偏移），繞到稍微側面
        double yawRad     = Math.toRadians(bossYaw);
        double startAngle = yawRad + Math.PI;        // 從 Boss 正後方出發
        double endAngle   = yawRad + Math.PI * 0.15; // 繞到接近正前方

        CutsceneData data = CutsceneData.create()
                .time(DURATION_TICKS)
                .moveCurveType(CurveType.CATMULLROM)
                .timeEasing(EasingType.EASE_IN_OUT)
                .addScreenEffect(0,
                        FDScreenEffects.SCREEN_COLOR,
                        new ScreenColorData(0, 0, 0, 1f),
                        0, 15, 10)
                .addScreenEffect(110,
                        FDScreenEffects.SCREEN_COLOR,
                        new ScreenColorData(0, 0, 0, 1f),
                        10, 10, 20);

        int    KEYFRAMES   = 10;
        double startRadius = 24.0;
        double endRadius   = 8.0;
        double startY      = center.y + 12.0;
        double endY        = center.y + 4.0;

        for (int i = 0; i <= KEYFRAMES; i++) {
            double t      = (double) i / KEYFRAMES;
            double angle  = lerp(startAngle, endAngle, t);
            double radius = lerp(startRadius, endRadius, t);
            double y      = lerp(startY, endY, t);

            Vec3 camPos  = new Vec3(
                    center.x + Math.sin(angle) * radius,
                    y,
                    center.z + Math.cos(angle) * radius);
            Vec3 lookDir = center.add(0, 2.0, 0).subtract(camPos).normalize();

            data.addCameraPos(new CameraPos(camPos, lookDir));
        }

        return data;
    }

    /** 向下相容：不傳 yaw 時預設 0 */
    public static CutsceneData build(Vec3 center) {
        return build(center, 0f);
    }

    private static double lerp(double a, double b, double t) {
        return a + (b - a) * t;
    }
}
