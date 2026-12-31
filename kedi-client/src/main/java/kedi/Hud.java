package kedi;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

import java.util.ArrayDeque;

public class Hud {
    private static final EquipmentSlot[] SET = {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.MAINHAND
    };
    private static final ArrayDeque<Long> clicks = new ArrayDeque<>();
    private static boolean wasAttacking;

    public static void render(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        PlayerEntity player = mc.player;
        if (player == null || mc.options.hudHidden) return;
        Config c = KediClient.config;
        int width = ctx.getScaledWindowWidth();
        int height = ctx.getScaledWindowHeight();

        // Dünya rengi ve ekran karartma: ekranın üstüne yarı saydam katman
        int tint = Theme.TINTS[Math.floorMod(c.worldTint, Theme.TINTS.length)];
        if (tint != 0) ctx.fill(0, 0, width, height, tint);
        if (c.dim > 0) ctx.fill(0, 0, width, height, (c.dim * 2) << 24);

        text(ctx, mc, "FPS: " + mc.getCurrentFps(), 4, 4, 0xFF7CFF7C);
        text(ctx, mc, "XYZ: " + player.getBlockX() + " " + player.getBlockY() + " " + player.getBlockZ(), 4, 14, 0xFFFFFFFF);

        long now = System.currentTimeMillis();
        boolean attacking = mc.options.attackKey.isPressed();
        if (attacking && !wasAttacking) clicks.addLast(now);
        wasAttacking = attacking;
        while (!clicks.isEmpty() && now - clicks.peekFirst() > 1000) clicks.removeFirst();

        int y = 28;
        if (c.showHealth) {
            float hp = player.getHealth() + player.getAbsorptionAmount();
            text(ctx, mc, String.format("Can: %.1f ❤", hp / 2f), 4, y, 0xFFFF5555);
            y += 10;
        }

        if (c.pvp) {
            text(ctx, mc, "CPS: " + clicks.size(), 4, y, 0xFFFFFF55);
            y += 10;
            String keys = (mc.options.forwardKey.isPressed() ? "[W]" : " W ")
                    + (mc.options.leftKey.isPressed() ? "[A]" : " A ")
                    + (mc.options.backKey.isPressed() ? "[S]" : " S ")
                    + (mc.options.rightKey.isPressed() ? "[D]" : " D ")
                    + (mc.options.jumpKey.isPressed() ? "[BOŞLUK]" : " BOŞLUK ");
            text(ctx, mc, keys, 4, y, 0xFFFFFFFF);

            // Sadece nişangahın üstündeki rakip
            if (mc.targetedEntity instanceof LivingEntity target) {
                String info = target.getName().getString()
                        + String.format("  %.1f ❤", (target.getHealth() + target.getAbsorptionAmount()) / 2f);
                ctx.drawCenteredTextWithShadow(mc.textRenderer, info, width / 2, height / 2 + 14, 0xFFFF7777);
            }
        }

        if (c.showSet) {
            int row = height / 2 - 45;
            for (EquipmentSlot slot : SET) {
                ItemStack stack = player.getEquippedStack(slot);
                if (stack.isEmpty()) continue;
                ctx.drawItem(stack, width - 20, row);
                if (stack.isDamageable()) {
                    int left = stack.getMaxDamage() - stack.getDamage();
                    int percent = left * 100 / stack.getMaxDamage();
                    int color = percent > 50 ? 0xFF55FF55 : percent > 20 ? 0xFFFFFF55 : 0xFFFF5555;
                    String label = left + " (%" + percent + ")";
                    text(ctx, mc, label, width - 24 - mc.textRenderer.getWidth(label), row + 4, color);
                }
                row += 18;
            }
        }

        Theme.cat(ctx, mc.textRenderer, width - 46, 4);
    }

    private static void text(DrawContext ctx, MinecraftClient mc, String s, int x, int y, int color) {
        ctx.drawTextWithShadow(mc.textRenderer, s, x, y, color);
    }
}
