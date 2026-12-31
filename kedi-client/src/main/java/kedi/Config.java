package kedi;

import com.google.gson.Gson;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Config {
    public boolean pvp = true, fps = false, fullbright = false, showSet = true, showHealth = true, sounds = true;
    public int background = 0, worldTint = 0, dim = 0, openSound = 1, closeSound = 0, volume = 100;

    // FPS modu açılmadan önceki video ayarları
    public int oldView = 12, oldParticles = 0, oldClouds = 2, oldBlend = 2;
    public boolean oldShadows = true;

    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("kedi.json");

    public static Config load() {
        try {
            if (Files.exists(FILE)) {
                Config c = new Gson().fromJson(Files.readString(FILE), Config.class);
                if (c != null) return c;
            }
        } catch (IOException | RuntimeException e) {
            System.err.println("Kedi ayarları okunamadı: " + e);
        }
        return new Config();
    }

    public void save() {
        try {
            Files.writeString(FILE, new Gson().toJson(this));
        } catch (IOException e) {
            System.err.println("Kedi ayarları kaydedilemedi: " + e);
        }
    }
}
