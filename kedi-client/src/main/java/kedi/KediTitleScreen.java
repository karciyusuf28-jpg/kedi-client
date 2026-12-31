package kedi;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class KediTitleScreen extends Screen {
    public KediTitleScreen() {
        super(Text.literal("Kedi Client"));
    }

    @Override
    protected void init() {
        button(0, "Tek Oyunculu", () -> client.setScreen(new SelectWorldScreen(this)));
        button(1, "Çok Oyunculu", () -> client.setScreen(new MultiplayerScreen(this)));
        button(2, "Kedi Menüsü", () -> KediClient.openMenu(this));
        button(3, "Ayarlar", () -> client.setScreen(new OptionsScreen(this, client.options)));
        button(4, "Çıkış", () -> client.scheduleStop());
    }

    private void button(int row, String label, Runnable action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label), b -> action.run())
                .dimensions(width / 2 - 100, height / 4 + 40 + row * 24, 200, 20).build());
    }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {
        Theme.background(ctx, width, height);
        Theme.cat(ctx, textRenderer, width / 2 - 20, height / 4 - 24);
        ctx.drawCenteredTextWithShadow(textRenderer, "KEDİ CLIENT", width / 2, height / 4 + 16, 0xFFFFD27F);
        ctx.drawTextWithShadow(textRenderer, "Minecraft 1.21.1  •  mırrr", 4, height - 12, 0xFFAAAAAA);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }
}
