package com.autosprint;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class AutoSprint implements ClientModInitializer {
    private static boolean enabled = true;
    private static KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.autosprint.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_S,
                "category.autosprint"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            while (toggleKey.wasPressed()) {
                enabled = !enabled;
                if (!enabled) client.options.sprintKey.setPressed(false);
                client.player.sendMessage(
                        Text.literal("AutoSprint: " + (enabled ? "ВКЛ" : "ВЫКЛ")), true);
            }

            if (enabled) {
                client.options.sprintKey.setPressed(true);
            }
        });
    }
}
