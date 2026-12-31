package kedi;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

public class Theme {
    public static final String[] BG_NAMES = {"Mor", "Gece mavisi", "Pembe", "Yeşil", "Turuncu", "Siyah"};
    private static final int[][] BG = {
            {0xFF3B1F5E, 0xFF12081F}, {0xFF12325C, 0xFF050B18}, {0xFF8A2E62, 0xFF2A0C1E},
            {0xFF1F5E3B, 0xFF081F12}, {0xFF8A4A14, 0xFF2A1404}, {0xFF1A1A1A, 0xFF000000}
    };

    public static final String[] TINT_NAMES = {"Normal", "Pembe", "Mavi", "Yeşil", "Turuncu", "Mor"};
    public static final int[] TINTS = {0, 0x28FF66B2, 0x283388FF, 0x2833DD66, 0x28FF8800, 0x289944FF};

    private static final String[] CAT = {" /\\_/\\ ", "( o.o )", " > ^ < "};

    public static void background(DrawContext ctx, int width, int height) {
        int[] c = BG[Math.floorMod(KediClient.config.background, BG.length)];
        ctx.fillGradient(0, 0, width, height, c[0], c[1]);
    }

    public static void cat(DrawContext ctx, TextRenderer font, int x, int y) {
        for (int i = 0; i < CAT.length; i++) {
            ctx.drawTextWithShadow(font, CAT[i], x, y + i * 10, 0xFFFFD27F);
        }
    }
}
