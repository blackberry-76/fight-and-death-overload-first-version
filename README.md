<div align="center">

<img src="src/main/resources/logo.png" alt="Fight and Death Logo" width="160" />

# Fight and Death: Overload
### 戰渡死局：過載者（開源初版 / 地圖製作輔助模組）

An open-source NeoForge map-making utility mod — originally built for the **Fight and Death** roguelike modpack, now open to all datapack & modded map creators.

[![CurseForge Mod](https://img.shields.io/badge/CurseForge-Mod%20Page-F16436?style=for-the-badge&logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/fight-and-death-overload)
[![CurseForge Modpack](https://img.shields.io/badge/CurseForge-Fight%20and%20Death%20Modpack-FF784D?style=for-the-badge&logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/modpacks/fight-and-death)
[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-62B47A?style=for-the-badge&logo=minecraft&logoColor=white)](https://www.minecraft.net/)
[![NeoForge](https://img.shields.io/badge/NeoForge-21.1.219+-D96B27?style=for-the-badge)](https://neoforged.net/)
[![Version](https://img.shields.io/badge/Version-1.2.0-blue?style=for-the-badge)](https://www.curseforge.com/minecraft/mc-mods/fight-and-death-overload)
[![Code License: MIT](https://img.shields.io/badge/Code-MIT-yellow?style=for-the-badge)](LICENSE)
[![Assets License: ARR](https://img.shields.io/badge/Original%20Assets-All%20Rights%20Reserved-red?style=for-the-badge)](ASSETS_LICENSE.md)

**[English](#english)** • **[繁體中文](#繁體中文)** • **[Modpack / 地圖整合包](https://www.curseforge.com/minecraft/modpacks/fight-and-death)**

</div>

---

## English

### About This Mod

**Fight and Death: Overload** (`blackberry_fadversion2`) was originally developed to power the **[Fight and Death](https://www.curseforge.com/minecraft/modpacks/fight-and-death)** roguelike Minecraft modpack/map.

This repository open-sources the **v1.2.0** foundation so that **any map maker or datapack creator** can use it as a ready-to-use toolkit — or fork it as a starting point — to build rich, action-oriented modded maps without having to reinvent client-side HUDs, animations, physics, or cutscenes from scratch.

- **CurseForge Mod**: https://www.curseforge.com/minecraft/mc-mods/fight-and-death-overload
- **Featured Modpack (Map)**: https://www.curseforge.com/minecraft/modpacks/fight-and-death

### What You Can Build With It

- **Datapack-Driven Combat & Physics (`/fad`)**: Directional knockback/pull, tether chains, mob aggro forcing (`taunt`), directional player dash, flight control, and camera screen shake.
- **Scoreboard-Controlled GeckoLib Entities**: Drive custom mob animations and expressions directly from datapacks via the `anim_state` scoreboard objective — includes **30 enemy slots**, **3 Bosses**, **20 NPCs**, **allies**, **20 skill VFX entities**, and **bounce projectiles** ready to be reskinned via resource packs.
- **Cinematic Cutscenes (FDLib)**: Trigger common cutscenes with automatic player invulnerability and nearby mob aggro clearing.
- **Client HUD & Overlays**: Display loading bars, custom screen images, spyglass zoom toggles, and a 5-slot skill cooldown HUD directly from commands.
- **Custom Keybind Panel (`K`)**: Let players bind custom keyboard/mouse keys (with separate **short-press** and **long-hold** commands) to trigger your map's skills cleanly.
- **Weapon & Accessory Templates**: 10 melee weapons, 10 ranged weapons, and 8 Curios-compatible accessory slot templates ready for custom models and datapack behaviors.

---

### Quick Start for Map Makers

#### 1. Control GeckoLib Entity Animations via Scoreboard
Create the `anim_state` objective once in your map, then set any entity's score to switch its animation/expression state:
```mcfunction
scoreboard objectives add anim_state dummy
scoreboard players set @n[type=blackberry_fadversion2:fad_enemy_1] anim_state 1
```

#### 2. Trigger Combat Physics & VFX
```mcfunction
# Pull nearby enemies toward the caster
fad pull @e[type=!player,distance=..8] 1.2 from @s

# Tether a target within 6 blocks of an anchor for 5 seconds
fad chain @n[type=!player] @s 6 5 1.0

# Add camera shake and a 3-second HUD loading bar
fad vfx shake @a 3.0 10
fad loading @a 3
```

#### 3. Show Skill Cooldowns & Trigger Cutscenes
```mcfunction
# Display a 5-second cooldown on Skill Slot 1 (slots 1–4 = active, 5 = passive)
fad skills @s 1 5

# Play a common cutscene centered at coordinates with yaw 90
fad cutscene common @a 0 64 0 90
```

> **Tip for Custom Assets**: You can replace the models, textures, and animations of the registered enemies, NPCs, weapons, and VFX entities using a standard **Resource Pack** under `assets/blackberry_fadversion2/`.

---

### Available Commands (`/fad`)

| Command | Description |
| :--- | :--- |
| `/fad chain <target> <anchor> <max_dist> <seconds> [pull_strength]` | Binds entities to an anchor within a maximum distance (`release` to unbind). |
| `/fad cutscene common <targets> <center> <yaw>` | Plays the FDLib common cutscene with invulnerability & aggro protection. |
| `/fad dash <targets> <speed>` | Dashes players in their current movement direction. |
| `/fad fly <targets> on\|off` | Toggles player flight ability. |
| `/fad image <targets> <path> <w> <h> <x> <y> <ticks>` | Displays a custom image overlay on the player's screen. |
| `/fad knockback <targets> <strength> from <origin>` | Applies directional knockback away from an entity or coordinates. |
| `/fad loading <targets> <seconds>` | Displays a loading progress bar on the HUD. |
| `/fad pull <targets> <strength> from <origin>` | Pulls entities toward an entity or coordinates. |
| `/fad spyglass on\|off` | Toggles spyglass zoom view on the client. |
| `/fad taunt <attacker> <target>` | Forces selected mobs to target a specific living entity. |
| `/fad vfx shake <targets> <intensity> <ticks>` | Triggers camera screen shake. |
| `/fad cooldown <seconds>` | Sets the melee weapon cooldown duration. |
| `/fad skills <targets> <slot 1-5> <cooldown_second>` | Updates the skill cooldown HUD (slots 1–4 + slot 5 passive). |

### Requirements & Building

- **Minecraft**: `1.21.1` | **NeoForge**: `21.1.219`+ | **Java**: `21`
- **Required Mods**: **GeckoLib** (`4.8.2`+), **FDLib**
- **Optional**: **Curios API** (required if equipping accessory items)

```bash
./gradlew build
```
The compiled JAR will be generated in `build/libs/blackberry_fadversion2-1.2.0.jar`.

---

## 繁體中文

### 關於本模組

**戰渡死局：過載者（Fight and Death: Overload）**（`blackberry_fadversion2`）最初是為了搭配 **[Fight and Death](https://www.curseforge.com/minecraft/modpacks/fight-and-death)** Roguelike 模組地圖／整合包而開發的輔助工具模組。

本倉庫將 **v1.2.0 初版** 完整開源，希望能讓所有 **Minecraft 模組地圖與資料包作者** 都能直接使用這套工具，或是 Fork 進行二次開發，快速打造出具備動作手感、自訂動畫生物、HUD 與過場演出的模組地圖！

- **CurseForge 模組頁面**：https://www.curseforge.com/minecraft/mc-mods/fight-and-death-overload
- **搭配地圖／整合包**：https://www.curseforge.com/minecraft/modpacks/fight-and-death

### 你可以用它做出什麼？

- **資料包友善的戰鬥與物理指令（`/fad`）**：方向性擊退與拉近、鎖鏈束縛、強制仇恨（`taunt`）、依移動方向衝刺、飛行切換與鏡頭震動。
- **記分板驅動的 GeckoLib 動畫生物**：只需透過 `anim_state` 記分板即可控制生物的表情與動作。內建 **30 種敵人**、**3 隻 Boss**、**20 位 NPC**、**盟友**、**20 種技能特效實體** 與 **彈跳投射物**，搭配資源包就能直接換皮套用！
- **基於 FDLib 的過場動畫（Common Cutscene）**：一鍵播放過場，並自動給予玩家無敵保護與清除周圍怪物仇恨。
- **客戶端 HUD 與畫面演出**：透過指令直接顯示讀條、螢幕自訂圖片、望遠鏡縮放視角，以及 5 槽位技能冷卻 HUD。
- **內建自訂按鍵面板（預設 `K` 鍵）**：讓玩家自由綁定鍵盤／滑鼠的主鍵與替代鍵，並分別觸發 **短按** 與 **長按** 指令，輕鬆銜接資料包技能系統。
- **武器與飾品模板**：內建 10 把近戰武器、10 把遠程武器，以及 8 類 Curios 飾品槽位道具，方便直接套用自訂模型與機制。

---

### 地圖作者快速上手

#### 1. 用記分板控制 GeckoLib 生物動作
先建立 `anim_state` 記分板，再設定目標實體的分數即可切換動畫與表情狀態：
```mcfunction
scoreboard objectives add anim_state dummy
scoreboard players set @n[type=blackberry_fadversion2:fad_enemy_1] anim_state 1
```

#### 2. 搭配資料包觸發戰鬥物理與特效
```mcfunction
# 將周圍 8 格內的敵人拉向施法者
fad pull @e[type=!player,distance=..8] 1.2 from @s

# 將目標束縛在距離施法者 6 格內，持續 5 秒
fad chain @n[type=!player] @s 6 5 1.0

# 觸發鏡頭震動與 3 秒讀條畫面
fad vfx shake @a 3.0 10
fad loading @a 3
```

#### 3. 推送技能冷卻 HUD 與播放過場
```mcfunction
# 設定技能槽 1 進入 5 秒冷卻（1～4 為主動技能、5 為被動）
fad skills @s 1 5

# 在指定座標以朝向 90 度播放通用過場
fad cutscene common @a 0 64 0 90
```

> **自訂外觀小技巧**：所有內建的敵人、NPC、武器與技能特效實體，皆可直接透過 **資源包（Resource Pack）** 覆蓋 `assets/blackberry_fadversion2/` 下的模型、貼圖與動畫檔，免改程式碼就能客製化！

---

### 可用指令一覽（`/fad`）

| 指令 | 功能說明 |
| :--- | :--- |
| `/fad chain <目標> <錨點> <最大距離> <秒數> [拉回力道]` | 以鎖鏈將實體束縛於錨點範圍內（支援 `release` 解除）。 |
| `/fad cutscene common <玩家> <中心座標> <偏航角>` | 播放基於 FDLib 的通用過場動畫（附帶無敵與清仇恨保護）。 |
| `/fad dash <玩家> <速度>` | 依玩家當前移動方向進行衝刺。 |
| `/fad fly <玩家> on\|off` | 開啟或關閉玩家飛行權限。 |
| `/fad image <玩家> <路徑> <寬> <高> <x> <y> <ticks>` | 在玩家畫面指定位置顯示自訂圖片。 |
| `/fad knockback <目標> <力道> from <來源>` | 從指定實體或座標方向將目標擊退。 |
| `/fad pull <目標> <力道> from <來源>` | 將目標往指定實體或座標方向拉近。 |
| `/fad spyglass on\|off` | 開啟或關閉客戶端望遠鏡視角。 |
| `/fad taunt <攻擊者> <目標>` | 強制指定怪物切換仇恨並攻擊目標生物。 |
| `/fad vfx shake <玩家> <強度> <ticks>` | 觸發鏡頭震動特效。 |
| `/fad cooldown <秒數>` | 設定近戰武器的冷卻時間。 |
| `/fad skills <玩家> <槽位 1-5> <冷卻秒數>` | 更新技能冷卻 HUD（1～4 為主動技能、5 為被動）。 |

### 環境需求與自行編譯

- **Minecraft**：`1.21.1` ｜ **NeoForge**：`21.1.219`+ ｜ **Java**：`21`
- **必要前置模組**：**GeckoLib**（`4.8.2`+）、**FDLib**
- **選用前置模組**：**Curios API**（若需穿戴飾品道具）

```bash
./gradlew build
```
編譯完成後的 JAR 檔會輸出至 `build/libs/blackberry_fadversion2-1.2.0.jar`。

---

### License

- **Source Code (`src/main/java` & build scripts)**: Licensed under the **[MIT License](LICENSE)** — free to use, modify, and redistribute.
- **Original Art Assets (`src/main/resources/assets/` & `logo.png`)**: **All Rights Reserved** — see **[ASSETS_LICENSE.md](ASSETS_LICENSE.md)**.
  - Normal GitHub forking, local building, and running for testing/learning are permitted.
  - Extracting, reusing in other projects, or redistributing these original assets outside of GitHub without permission is prohibited.
  - If you publish a modified version of this mod using the MIT codebase, please replace the original assets with your own (or properly licensed) assets.
- **Third-Party Dependencies**:
  - The MIT License applies **only** to this repository's own code and does **not** cover third-party dependencies.
  - **FDLib** is Copyright (c) 2024 **FINDERFEED** (*All Rights Reserved*). **Embedding FDLib into your mod JAR or redistributing its code/assets is strictly prohibited.** Please download FDLib exclusively from its official CurseForge page.
  - **GeckoLib** is used as an external dependency under its own license.

> **授權摘要（繁體中文）**
> - **程式碼**：採 [MIT License](LICENSE) 開源，歡迎自由使用與改作。
> - **原創美術資源**（貼圖、模型、動畫與 Logo）：為 **All Rights Reserved**（詳見 [ASSETS_LICENSE.md](ASSETS_LICENSE.md)）。允許正常於 GitHub 上 Fork、本地編譯與執行；禁止單獨擷取挪用或於 GitHub 之外未經授權重新發布。若要發布基於本專案程式碼的修改版模組，請使用您自己的替代素材。
> - **第三方相依模組**：**FDLib** 為 `Copyright (c) 2024 FINDERFEED (All Rights Reserved)`，嚴禁嵌入至 mod JAR 或重新分發，請一律自官方 CurseForge 頁面下載。
