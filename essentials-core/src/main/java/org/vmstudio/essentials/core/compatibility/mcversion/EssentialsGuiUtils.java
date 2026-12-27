package org.vmstudio.essentials.core.compatibility.mcversion;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import org.vmstudio.visor.api.compatibility.multiversion.McIdentifier;
//? if >=26.2 {
import net.minecraft.client.gui.Hud;
import net.minecraft.client.renderer.RenderPipelines;
//?} elif >=1.21.6 {
/*import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.RenderPipelines;
*///?} elif >=1.21.2 {
/*import net.minecraft.client.renderer.RenderType;
*///?} elif <1.20.2 {
/*import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
*///?}

// GUI adapters Visor's compatibility/multiversion has no counterpart for
public final class EssentialsGuiUtils {
    private EssentialsGuiUtils() {
    }

    //? if >=1.21.11 {
    // one nine-sliced sprite for both sizes
    private static final Identifier EFFECT_BACKGROUND_LARGE =
            McIdentifier.create("container/inventory/effect_background");
    private static final Identifier EFFECT_BACKGROUND_SMALL = EFFECT_BACKGROUND_LARGE;
    //?} elif >=1.20.2 {
    /*private static final ResourceLocation EFFECT_BACKGROUND_LARGE =
            McIdentifier.create("container/inventory/effect_background_large");
    private static final ResourceLocation EFFECT_BACKGROUND_SMALL =
            McIdentifier.create("container/inventory/effect_background_small");
    *///?}


    // ------- MOB EFFECTS -------

    public static void blitEffectBackground(GuiGraphicsExtractor guiGraphics, int x, int y, boolean large) {
        int width = large ? 120 : 32;
        //? if >=1.21.6 {
        guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED,
                large ? EFFECT_BACKGROUND_LARGE : EFFECT_BACKGROUND_SMALL, x, y, width, 32);
        //?} elif >=1.21.2 {
        /*guiGraphics.blitSprite(RenderType::guiTextured,
                large ? EFFECT_BACKGROUND_LARGE : EFFECT_BACKGROUND_SMALL, x, y, width, 32);
        *///?} elif >=1.20.2 {
        /*guiGraphics.blitSprite(large ? EFFECT_BACKGROUND_LARGE : EFFECT_BACKGROUND_SMALL, x, y, width, 32);
        *///?} else {
        /*guiGraphics.blit(AbstractContainerScreen.INVENTORY_LOCATION, x, y, 0, large ? 166 : 198, width, 32);
        *///?}
    }

    public static void blitEffectIcon(GuiGraphicsExtractor guiGraphics, MobEffectInstance effect, int x, int y, int size) {
        //? if >=26.2 {
        guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED,
                Hud.getMobEffectSprite(effect.getEffect()), x, y, size, size);
        //?} elif >=1.21.6 {
        /*guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED,
                Gui.getMobEffectSprite(effect.getEffect()), x, y, size, size);
        *///?} elif >=1.21.2 {
        /*guiGraphics.blitSprite(RenderType::guiTextured,
                Minecraft.getInstance().getMobEffectTextures().get(effect.getEffect()), x, y, size, size);
        *///?} else {
        /*guiGraphics.blit(x, y, 0, size, size,
                Minecraft.getInstance().getMobEffectTextures().get(effect.getEffect()));
        *///?}
    }
}
