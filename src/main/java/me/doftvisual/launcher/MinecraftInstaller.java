package me.doftvisual.launcher;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class MinecraftInstaller {

    private static final String MANIFEST_URL =
            "https://piston-meta.mojang.com/mc/game/version_manifest_v2.json";

    public static void checkVersion() {
        try {
            System.out.println("Подключение к Mojang...");

            URL url = new URL(MANIFEST_URL);

            try (InputStreamReader reader = new InputStreamReader(
                    url.openStream(), StandardCharsets.UTF_8)) {

                JsonObject manifest =
                        JsonParser.parseReader(reader).getAsJsonObject();

                for (JsonElement element :
                        manifest.getAsJsonArray("versions")) {

                    JsonObject version = element.getAsJsonObject();

                    if (version.get("id").getAsString().equals("1.21.11")) {

                        System.out.println("Minecraft 1.21.11 найдена!");

                        URL versionUrl = new URL(
                                version.get("url").getAsString());

                        try (InputStreamReader versionReader =
                                new InputStreamReader(
                                        versionUrl.openStream(),
                                        StandardCharsets.UTF_8)) {

                            JsonObject versionData =
                                    JsonParser.parseReader(versionReader)
                                            .getAsJsonObject();

                            String clientUrl = versionData
                                    .getAsJsonObject("downloads")
                                    .getAsJsonObject("client")
                                    .get("url").getAsString();

                            Path gameFolder = Paths.get(
                                    System.getProperty("user.home"),
                                    ".doftvisual",
                                    "versions",
                                    "1.21.11"
                            );

                            Files.createDirectories(gameFolder);

                            System.out.println("Скачивание Minecraft...");

                            try (InputStream input =
                                    new URL(clientUrl).openStream()) {

                                Files.copy(
                                        input,
                                        gameFolder.resolve("client.jar"),
                                        StandardCopyOption.REPLACE_EXISTING
                                );
                            }

                            System.out.println("client.jar скачан!");

                            System.out.println(
                                    "Подготовка библиотек Minecraft...");

                            JsonArray libraries =
                                    versionData.getAsJsonArray("libraries");

                            System.out.println(
                                    "Всего библиотек: " + libraries.size());

                            System.out.println(
                                    "Подготовка завершена!");
                        }

                        return;
                    }
                }

                System.out.println("Версия 1.21.11 не найдена.");
            }

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
