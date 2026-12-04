package dev.fx.smartvaultfinder.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Persistent settings. Uses no Minecraft APIs, so it does not depend on 26.3 names.
 * NOTE: not yet wired to any entrypoint, GUI, HUD or keybind.
 */
public final class FxConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    /** Registry id of the target item, e.g. "minecraft:diamond". */
    public String targetItemId = "minecraft:heavy_core";
    public boolean normalVaultEnabled = true;
    public boolean ominousVaultEnabled = true;
    /** Off by default: automated key use can violate server rules. */
    public boolean autoKey = false;
    public boolean autoDetection = true;
    public boolean hud = true;

    public static FxConfig load(Path file) {
        if (Files.exists(file)) {
            try (Reader r = Files.newBufferedReader(file)) {
                FxConfig c = GSON.fromJson(r, FxConfig.class);
                if (c != null) return c;
            } catch (IOException | RuntimeException ignored) {
                // fall through to defaults on unreadable or corrupt file
            }
        }
        return new FxConfig();
    }

    public void save(Path file) throws IOException {
        Files.createDirectories(file.getParent());
        try (Writer w = Files.newBufferedWriter(file)) {
            GSON.toJson(this, w);
        }
    }
}
