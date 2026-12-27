package me.doftvisual.launcher;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class MinecraftInstaller {

    private static final String MANIFEST_URL =
            "https://piston-meta.mojang.com/mc/game/version_manifest_v2.json";

    public static void checkVersion() {
        try {
            URL url = new URL(MANIFEST_URL);

            try (InputStreamReader reader = new InputStreamReader(
                    url.openStream(), StandardCharsets.UTF_8)) {

                JsonObject manifest = JsonParser.parseReader(reader).getAsJsonObject();

                System.out.println("DoftVisual: официальный список версий получен!");

                System.out.println(
                        "Найдено версий: " +
                        manifest.getAsJsonArray("versions").size()
                );
            }

        } catch (Exception e) {
            System.out.println("Ошибка загрузки списка версий: " + e.getMessage());
        }
    }
}
