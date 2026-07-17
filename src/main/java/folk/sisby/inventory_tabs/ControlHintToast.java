package folk.sisby.inventory_tabs;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Font;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.components.toasts.Toast;
import net.minecraft.client.gui.components.toasts.ToastManager;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import net.minecraft.resources.Identifier;

public class ControlHintToast implements Toast {
    protected Component title;
    protected Component keyHint;
    protected KeyMapping keyBinding;
    protected int titleWidth;
    protected int hintWidth;
    protected Visibility wantedVisibility = Visibility.HIDE;
    private static final Identifier BACKGROUND_SPRITE = Identifier.withDefaultNamespace("toast/system");

    public ControlHintToast(Component title, KeyMapping keybinding)
    {
        this.title = title;
        this.keyBinding = keybinding;
        keyHint = Component.translatable("toast.inventory_tabs.disabled.key_hint", keyBinding.getTranslatedKeyMessage().copy().withStyle(ChatFormatting.YELLOW)).withStyle(ChatFormatting.BLUE);
        titleWidth = Minecraft.getInstance().font.width(title);
        hintWidth = Minecraft.getInstance().font.width(keyHint);
    }


    @Override
    public Visibility getWantedVisibility() {
        return wantedVisibility;
    }

    @Override
    public void update(ToastManager manager, long fullyVisibleForMs) {
        wantedVisibility = fullyVisibleForMs >= 2000 * manager.getNotificationDisplayTimeMultiplier() ? Visibility.HIDE : Visibility.SHOW;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor context, Font font, long fullyVisibleForMs) {
        context.blitSprite(RenderPipelines.GUI_TEXTURED, BACKGROUND_SPRITE, 0, 0, width(), height());
        context.text(font, title, (width() - titleWidth) / 2, 7, 0xFFFFFF, false);
        context.text(font, keyHint, (width() - hintWidth) / 2, 18, 0xFFFFFF, false);
    }

    @Override
    public int width() {
        return Math.max(titleWidth, hintWidth) + 24;
    }
}
