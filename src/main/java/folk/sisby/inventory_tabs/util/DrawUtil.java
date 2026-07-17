package folk.sisby.inventory_tabs.util;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public class DrawUtil {
    public static void drawCrunchedSprite(GuiGraphicsExtractor context, Identifier sprite, int x, int y, int width, int height, int spriteWidth, int spriteHeight, int sourceWidth, int sourceHeight, int u, int v) {
        int leftWidth = width / 2 + (width % 2);
        int topHeight = height / 2 + (height % 2);
        int rightWidth = width - leftWidth;
        int bottomHeight = height - topHeight;

        context.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, spriteWidth, spriteHeight, u, v, x, y, leftWidth, topHeight);
        context.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, spriteWidth, spriteHeight, u + sourceWidth - rightWidth, v, x + leftWidth, y, rightWidth, topHeight);
        context.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, spriteWidth, spriteHeight, u, v + sourceHeight - bottomHeight, x, y + topHeight, leftWidth, bottomHeight);
        context.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, spriteWidth, spriteHeight, u + sourceWidth - rightWidth, v + sourceHeight - bottomHeight, x + leftWidth, y + topHeight, rightWidth, bottomHeight);
    }
}
