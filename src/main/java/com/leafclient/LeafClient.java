package com.leafclient;
import com.leafclient.screen.LeafMenuScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.TitleScreen;
import org.lwjgl.glfw.GLFW;
public final class LeafClient implements ClientModInitializer {
 private boolean shiftPressed;
 public void onInitializeClient() {
 ClientTickEvents.END_CLIENT_TICK.register(client -> {
 boolean pressed = GLFW.glfwGetKey(client.getWindow().getWindow(), GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
 if (pressed && !shiftPressed) {
 if (client.screen instanceof LeafMenuScreen menu) client.setScreen(menu.parentScreen());
 else if (client.screen == null || client.screen instanceof TitleScreen) client.setScreen(new LeafMenuScreen(client.screen));
 }
 shiftPressed = pressed;
 });
 }
 public static void openMenu() { Minecraft game = Minecraft.getInstance(); game.setScreen(new LeafMenuScreen(game.screen)); }
}