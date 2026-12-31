package kedi;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.function.Supplier;

public class MenuScreen extends Screen {
    private final Screen parent;
    private boolean soundPage;

    public MenuScreen(Screen parent) {
        super(Text.literal("Kedi Menüsü"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        Config c = KediClient.config;
        if (!soundPage) {
            button(0, 0, () -> "PvP modu: " + onOff(c.pvp), () -> c.pvp = !c.pvp);
            button(1, 0, () -> "FPS modu: " + onOff(c.fps), () -> Modes.setFps(client.options, !c.fps));
            button(0, 1, () -> "Set canı: " + onOff(c.showSet), () -> c.showSet = !c.showSet);
            button(1, 1, () -> "Can göstergesi: " + onOff(c.showHealth), () -> c.showHealth = !c.showHealth);
            button(0, 2, () -> "Fullbright: " + onOff(c.fullbright), () -> c.fullbright = !c.fullbright);
            button(1, 2, () -> "Parlaklık: %" + Math.round(client.options.getGamma().getValue() * 100), () -> {
                long step = Math.round(client.options.getGamma().getValue() * 4);
                client.options.getGamma().setValue(((step + 1) % 5) / 4.0);
                client.options.write();
            });
            button(0, 3, () -> "Ekran karartma: %" + c.dim, () -> c.dim = (c.dim + 10) % 70);
            button(1, 3, () -> "Arka plan: " + Theme.BG_NAMES[Math.floorMod(c.background, 6)],
                    () -> c.background = (c.background + 1) % Theme.BG_NAMES.length);
            button(0, 4, () -> "Dünya rengi: " + Theme.TINT_NAMES[Math.floorMod(c.worldTint, 6)],
                    () -> c.worldTint = (c.worldTint + 1) % Theme.TINT_NAMES.length);
            button(1, 4, () -> "Sesler >", () -> {
                soundPage = true;
                clearAndInit();
            });
        } else {
            button(0, 0, () -> "Sesler: " + onOff(c.sounds), () -> c.sounds = !c.sounds);
            button(1, 0, () -> "Ses düzeyi: %" + c.volume, () -> c.volume = c.volume >= 100 ? 25 : c.volume + 25);
            button(0, 1, () -> "Açılış: " + Sounds.NAMES[Math.floorMod(c.openSound, 5)], () -> {
                c.openSound = (c.openSound + 1) % Sounds.NAMES.length;
                Sounds.play(c.openSound);
            });
            button(1, 1, () -> "Kapanış: " + Sounds.NAMES[Math.floorMod(c.closeSound, 5)], () -> {
                c.closeSound = (c.closeSound + 1) % Sounds.NAMES.length;
                Sounds.play(c.closeSound);
            });
            for (int i = 0; i < Sounds.NAMES.length; i++) {
                int sound = i;
                button(i % 2, 2 + i / 2, () -> "▶ " + Sounds.NAMES[sound], () -> Sounds.play(sound));
            }
            button(1, 4, () -> "< Geri", () -> {
                soundPage = false;
                clearAndInit();
            });
        }
    }

    private void button(int column, int row, Supplier<String> label, Runnable action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label.get()), b -> {
            action.run();
            KediClient.config.save();
            b.setMessage(Text.literal(label.get()));
        }).dimensions(width / 2 - 154 + column * 158, height / 2 - 60 + row * 24, 150, 20).build());
    }

    private static String onOff(boolean value) {
        return value ? "AÇIK" : "KAPALI";
    }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {
        Theme.background(ctx, width, height);
        Theme.cat(ctx, textRenderer, width / 2 - 20, height / 2 - 100);
        ctx.drawCenteredTextWithShadow(textRenderer, soundPage ? "Kedi Sesleri" : "Kedi Menüsü",
                width / 2, height / 2 - 70, 0xFFFFFFFF);
    }

    @Override
    public void close() {
        Sounds.play(KediClient.config.closeSound);
        client.setScreen(parent);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
