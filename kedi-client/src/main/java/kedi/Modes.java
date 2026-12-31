package kedi;

import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.ParticlesMode;

public class Modes {
    /** FPS modu: video ayarlarını düşürür, kapatınca eskisini geri yükler. */
    public static void setFps(GameOptions options, boolean on) {
        Config c = KediClient.config;
        if (on == c.fps) return;
        if (on) {
            c.oldView = options.getViewDistance().getValue();
            c.oldParticles = options.getParticles().getValue().ordinal();
            c.oldClouds = options.getCloudRenderMode().getValue().ordinal();
            c.oldBlend = options.getBiomeBlendRadius().getValue();
            c.oldShadows = options.getEntityShadows().getValue();

            options.getViewDistance().setValue(Math.min(c.oldView, 6));
            options.getParticles().setValue(ParticlesMode.MINIMAL);
            options.getCloudRenderMode().setValue(CloudRenderMode.OFF);
            options.getBiomeBlendRadius().setValue(0);
            options.getEntityShadows().setValue(false);
        } else {
            options.getViewDistance().setValue(c.oldView);
            options.getParticles().setValue(ParticlesMode.values()[c.oldParticles]);
            options.getCloudRenderMode().setValue(CloudRenderMode.values()[c.oldClouds]);
            options.getBiomeBlendRadius().setValue(c.oldBlend);
            options.getEntityShadows().setValue(c.oldShadows);
        }
        c.fps = on;
        options.write();
        c.save();
    }
}
