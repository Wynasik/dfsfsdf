package com.github.franckyi.guapi.base.theme.vanilla.delegate;

import com.github.franckyi.guapi.api.node.CheckBox;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class VanillaCheckBoxSkinDelegate extends AbstractWidget implements VanillaWidgetSkinDelegate {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            "ibeeditor",
            "textures/gui/checkbox.png"
    );

    protected final CheckBox node;

    public VanillaCheckBoxSkinDelegate(CheckBox node) {
        super(
                node.getX(),
                node.getY(),
                Math.max(20, node.getWidth()),
                Math.max(16, node.getHeight()),
                node.getLabel()
        );

        this.node = node;
        initLabeledWidget(node);
        node.checkedProperty().addListener(this::onModelChange);
    }

    private void onModelChange() {
        // В 1.21.4 мы рисуем состояние напрямую из node.isChecked(),
        // поэтому здесь ничего дополнительно делать не нужно.
    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        node.setChecked(!node.isChecked());
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float delta) {
        Minecraft mc = Minecraft.getInstance();

        RenderSystem.setShaderTexture(0, TEXTURE);
        RenderSystem.enableDepthTest();
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, this.alpha);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.blendFunc(
                GlStateManager.SourceFactor.SRC_ALPHA,
                GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA
        );

        guiGraphics.blit(
                RenderType::guiTextured,
                TEXTURE,
                getX(),
                getY(),
                isHoveredOrFocused() ? 16 : 0,
                node.isChecked() ? 16 : 0,
                16,
                16,
                32,
                32
        );

        guiGraphics.drawString(
                mc.font,
                getMessage(),
                getX() + 20,
                getY() + (height - mc.font.lineHeight - 1) / 2,
                14737632 | Mth.ceil(alpha * 255.0F) << 24
        );
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
    }
}