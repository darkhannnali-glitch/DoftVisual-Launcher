package me.doftvisual.launcher;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.InputStreamReader;
import java.net.URL;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;

public class MinecraftInstaller {

    private static final String MANIFEST_URL =
            "https://piston-meta.mojang.com/mc/game/version_manifest_v2.json";

    public static void checkVersion() {
        try {
            URL url = new URL(MANIFEST_URL);

            try (InputStreamReader reader = new InputStreamReader(
                    url.openStream(), StandardCharsets.UTF_8)) {

                JsonObject manifest =
                        JsonParser.parseReader(reader).getAsJsonObject();

                for (com.google.gson.JsonElement element :
                        manifest.getAsJsonArray("versions")) {

                    JsonObject version = element.getAsJsonObject();

                    if (version.get("id").getAsString().equals("1.21.11")) {
                        System.out.println("Minecraft 1.21.11 найдена!");

                        System.out.println("Ссылка на данные: "
                                + version.get("url").getAsString());

                        try {
                            URL versionUrl = new URL(version.get("url").getAsString());

                            try (InputStreamReader versionReader = new InputStreamReader(
                                    versionUrl.openStream(), StandardCharsets.UTF_8)) {

                                JsonObject versionData =
                                        JsonParser.parseReader(versionReader).getAsJsonObject();

                                System.out.println("JSON Minecraft 1.21.11 успешно получен!");

                                System.out.println("Основной файл: "
                                        + versionData.get("downloads").getAsJsonObject()
                                        .get("client").getAsJsonObject()
                                        .get("url").getAsString());

                                String clientUrl = versionData.get("downloads")
                                        .getAsJsonObject()
                                        .get("client")
                                        .getAsJsonObject()
                                        .get("url").getAsString();

                                java.nio.file.Path gameFolder =
                                        java.nio.file.Paths.get(
                                                System.getProperty("user.home"),
                                                ".doftvisual", "versions", "1.21.11"
                                        );

                                java.nio.file.Files.createDirectories(gameFolder);

                                try (java.io.InputStream input =
                                        new URL(clientUrl).openStream()) {

                                    java.nio.file.Files.copy(
                                            input,
                                            gameFolder.resolve("client.jar"),
                                            java.nio.file.StandardCopyOption.REPLACE_EXISTING
                                    );
                                }

                                System.out.println("Minecraft client.jar скачан!");
                            }

                        } catch (Exception ex) {
                            System.out.println("Ошибка получения или скачивания: "
                                    + ex.getMessage());
                        }

                        return;
                    }
                }

                System.out.println("Версия 1.21.11 не найдена.");
            }

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
