package com.example.chattoggle;

import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import org.lwjgl.input.Keyboard;
import org.spongepowered.asm.launch.MixinBootstrap;
import org.spongepowered.asm.mixin.Mixins;

@Mod(modid = "chattoggle", name = "Chat Toggle", version = "1.1", clientSideOnly = true)
public class ChatToggleMod {

    public static boolean isChatHidden = false;
    private static KeyBinding toggleKey;

    public ChatToggleMod() {
        // Инициализируем миксины
        MixinBootstrap.init();
        Mixins.addConfiguration("mixins.chattoggle.json");
    }

    @EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(this);
        toggleKey = new KeyBinding("Toggle Chat", Keyboard.KEY_J, "Chat Toggle");
        ClientRegistry.registerKeyBinding(toggleKey);
    }

    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event) {
        if (toggleKey != null && toggleKey.isPressed()) {
            isChatHidden = !isChatHidden;
        }
    }

    @SubscribeEvent
    public void onRenderChat(RenderGameOverlayEvent.Chat event) {
        if (isChatHidden) {
            event.setCanceled(true);
        }
    }
}