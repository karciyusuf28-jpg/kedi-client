package kedi;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public class Sounds {
    public static final String[] NAMES = {"Mırrr", "Miyav", "Mırr-miyav", "Sokak kedisi", "Mama isteyen"};
    private static final SoundEvent[] EVENTS = {
            SoundEvents.ENTITY_CAT_PURR,
            SoundEvents.ENTITY_CAT_AMBIENT,
            SoundEvents.ENTITY_CAT_PURREOW,
            SoundEvents.ENTITY_CAT_STRAY_AMBIENT,
            SoundEvents.ENTITY_CAT_BEG_FOR_FOOD
    };

    public static void play(int index) {
        if (!KediClient.config.sounds) return;
        float volume = KediClient.config.volume / 100f;
        MinecraftClient.getInstance().getSoundManager()
                .play(PositionedSoundInstance.master(EVENTS[Math.floorMod(index, EVENTS.length)], 1.0f, volume));
    }
}
