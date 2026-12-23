package com.blackberry.fadversion2.client.keys;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.neoforged.fml.loading.FMLPaths;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FadKeyConfig {

    private static final Path CONFIG_PATH =
            FMLPaths.CONFIGDIR.get().resolve("fad_keys.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public static List<FadKeySlot> slots = new ArrayList<>();

    public static void load() {
        if (!Files.exists(CONFIG_PATH)) {
            slots = new ArrayList<>();
            return;
        }
        try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
            FadKeySlot[] loaded = GSON.fromJson(reader, FadKeySlot[].class);
            slots = loaded != null ? new ArrayList<>(Arrays.asList(loaded)) : new ArrayList<>();
        } catch (Exception e) {
            slots = new ArrayList<>();
        }
    }

    public static void save() {
        try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
            GSON.toJson(slots.toArray(new FadKeySlot[0]), writer);
        } catch (Exception ignored) {}
    }
}
