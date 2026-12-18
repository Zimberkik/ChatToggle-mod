package com.example.chattoggle.mixin;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiNewChat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(GuiNewChat.class)
public class MixinGuiNewChat {

    // Перехватываем вызов drawRect внутри метода drawChat
    @Redirect(method = "drawChat", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;drawRect(IIIII)V"))
    private void redirectDrawRect(int left, int top, int right, int bottom, int color) {
        // Стандартный фон чата — 0x80000000 (50% черного).
        // 0x00000000 — это ПОЛНОСТЬЮ прозрачный фон (0%).
        if (color == 0x80000000) {
            color = 0x00000000; 
        }
        Gui.drawRect(left, top, right, bottom, color);
    }
}