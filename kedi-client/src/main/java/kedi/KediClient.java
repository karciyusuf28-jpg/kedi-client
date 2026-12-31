package kedi;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import org.lwjgl.glfw.GLFW;

public class KediClient implements ClientModInitializer {
    public static Config config;
    private boolean brightApplied;
    private int oldFov = -1;

    @Override
    public void onInitializeClient() {
        config = Config.load();
        KeyBinding menu = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.kedi.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "category.kedi"));
        KeyBinding zoom = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.kedi.zoom", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_C, "category.kedi"));

        HudRenderCallback.EVENT.register((ctx, tickCounter) -> Hud.render(ctx));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.currentScreen instanceof TitleScreen) client.setScreen(new KediTitleScreen());
            while (menu.wasPressed()) openMenu(client.currentScreen);
            fullbright(client);
            zoom(client, zoom.isPressed());
        });
    }

    public static void openMenu(Screen parent) {
        Sounds.play(config.openSound);
        MinecraftClient.getInstance().setScreen(new MenuScreen(parent));
    }

    private void fullbright(MinecraftClient client) {
        if (client.player == null) {
            brightApplied = false;
            return;
        }
        if (config.fullbright) {
            // Sadece senin ekranında geçerli gece görüşü
            client.player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 400, 0, false, false, false));
            brightApplied = true;
        } else if (brightApplied) {
            client.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
            brightApplied = false;
        }
    }

    private void zoom(MinecraftClient client, boolean held) {
        if (held && oldFov < 0) {
            oldFov = client.options.getFov().getValue();
            client.options.getFov().setValue(30);
        } else if (!held && oldFov >= 0) {
            client.options.getFov().setValue(oldFov);
            oldFov = -1;
        }
    }
}
