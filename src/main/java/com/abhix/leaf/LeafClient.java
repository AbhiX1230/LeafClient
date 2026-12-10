package com.abhix.leaf;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.TitleScreen;
import org.lwjgl.glfw.GLFW;
public final class LeafClient implements ClientModInitializer {
 private boolean held;
 public void onInitializeClient() {
  LeafSettings.load();
  ClientTickEvents.END_CLIENT_TICK.register(client -> {
   boolean down = GLFW.glfwGetKey(client.getWindow().handle(), GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
   if (down && !held && (client.screen == null || client.screen instanceof TitleScreen)) client.setScreen(new LeafScreen(client.screen));
   held = down;
   if (client.player != null && client.screen == null && LeafSettings.sprint && client.player.zza > 0 && !client.player.isShiftKeyDown()) client.player.setSprinting(true);
  });
 }
}
