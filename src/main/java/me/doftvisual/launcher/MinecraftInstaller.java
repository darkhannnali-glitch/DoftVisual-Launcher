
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

                    if (!version.get("id").getAsString().equals("1.21.11")) {
                        continue;
                    }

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

                        Path baseFolder = Paths.get(
                                System.getProperty("user.home"),
                                ".doftvisual"
                        );

                        Path gameFolder = baseFolder.resolve(
                                "versions/1.21.11"
                        );

                        Files.createDirectories(gameFolder);

                        String clientUrl = versionData
                                .getAsJsonObject("downloads")
                                .getAsJsonObject("client")
                                .get("url").getAsString();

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

                        String osName = System.getProperty("os.name")
                                .toLowerCase();

                        String osArch = System.getProperty("os.arch")
                                .toLowerCase();

                        System.out.println("Операционная система: " + osName);
                        System.out.println("Архитектура: " + osArch);

                        JsonArray libraries =
                                versionData.getAsJsonArray("libraries");

                        Path librariesFolder =
                                baseFolder.resolve("libraries");

                        Files.createDirectories(librariesFolder);

                        int downloaded = 0;

                        for (JsonElement libraryElement : libraries) {
                            JsonObject library =
                                    libraryElement.getAsJsonObject();

                            if (!library.has("downloads")) {
                                continue;
                            }

                            JsonObject downloads =
                                    library.getAsJsonObject("downloads");

                            if (!downloads.has("artifact")) {
                                continue;
                            }

                            JsonObject artifact =
                                    downloads.getAsJsonObject("artifact");

                            String libraryUrl =
                                    artifact.get("url").getAsString();

                            String libraryPath =
                                    artifact.get("path").getAsString();

                            Path destination =
                                    librariesFolder.resolve(libraryPath);

                            Files.createDirectories(destination.getParent());

                            if (!Files.exists(destination)) {
                                try (InputStream input =
                                        new URL(libraryUrl).openStream()) {

                                    Files.copy(input, destination);
                                }
                            }

                            downloaded++;
                        }

                        System.out.println(
                                "Библиотек обработано: " + downloaded);

                        JsonObject assetIndex =
                                versionData.getAsJsonObject("assetIndex");

                        String assetIndexUrl =
                                assetIndex.get("url").getAsString();

                        String assetIndexId =
                                assetIndex.get("id").getAsString();

                        Path assetsFolder =
                                baseFolder.resolve("assets");

                        Path indexesFolder =
                                assetsFolder.resolve("indexes");

                        Files.createDirectories(indexesFolder);

                        Path indexFile =
                                indexesFolder.resolve(assetIndexId + ".json");

                        try (InputStream input =
                                new URL(assetIndexUrl).openStream()) {

                            Files.copy(
                                    input,
                                    indexFile,
                                    StandardCopyOption.REPLACE_EXISTING
                            );
                        }

                        System.out.println("Индекс ресурсов скачан!");

                        JsonObject assetData;

                        try (InputStreamReader assetReader =
                                new InputStreamReader(
                                        Files.newInputStream(indexFile),
                                        StandardCharsets.UTF_8)) {

                            assetData = JsonParser.parseReader(assetReader)
                                    .getAsJsonObject();
                        }

                        JsonObject objects =
                                assetData.getAsJsonObject("objects");

                        Path objectsFolder =
                                assetsFolder.resolve("objects");

                        int assetsDownloaded = 0;

                        for (String assetName : objects.keySet()) {
                            JsonObject asset =
                                    objects.getAsJsonObject(assetName);

                            String hash =
                                    asset.get("hash").getAsString();

                            String prefix = hash.substring(0, 2);

                            Path assetFile =
                                    objectsFolder.resolve(prefix + "/" + hash);

                            if (Files.exists(assetFile)) {
                                continue;
                            }

                            Files.createDirectories(
                                    assetFile.getParent());

                            String assetUrl =
                                    "https://resources.download.minecraft.net/"
                                    + prefix + "/" + hash;

                            try (InputStream input =
                                    new URL(assetUrl).openStream()) {

                                Files.copy(input, assetFile);
                            }

                            assetsDownloaded++;
                        }

                        System.out.println(
                                "Новых ресурсов скачано: " + assetsDownloaded);

                        System.out.println("Подготовка завершена!");
                    }

                    return;
                }

                System.out.println("Версия 1.21.11 не найдена.");
            }

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
