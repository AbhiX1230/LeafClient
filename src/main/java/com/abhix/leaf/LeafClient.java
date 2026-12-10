package com.abhix.leaf;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.TitleScreen;
import org.lwjgl.glfw.GLFW;
public final class LeafClient implements ClientModInitializer {
 private boolean held; private boolean firstTitle=true; private Integer oldFov; private Double oldGamma;
 public void onInitializeClient() {
  LeafSettings.load();
  LeafHud.register();
  LeafWearables.register();
  ClientTickEvents.END_CLIENT_TICK.register(client -> {
   LeafHud.tick(client);
   if(firstTitle&&client.gui.screen() instanceof TitleScreen){firstTitle=false;client.gui.setScreen(new LeafHomeScreen());}
   boolean zooming=LeafSettings.zoom&&client.player!=null&&client.gui.screen()==null&&GLFW.glfwGetKey(client.getWindow().handle(),GLFW.GLFW_KEY_C)==GLFW.GLFW_PRESS;
   if(zooming){if(oldFov==null)oldFov=client.options.fov().get();if(client.options.fov().get()!=LeafSettings.zoomFov)client.options.fov().set(LeafSettings.zoomFov);}else if(oldFov!=null){client.options.fov().set(oldFov);oldFov=null;}
   if(LeafSettings.bright&&client.player!=null){if(oldGamma==null)oldGamma=client.options.gamma().get();if(client.options.gamma().get()!=1.0)client.options.gamma().set(1.0);}else if(oldGamma!=null){client.options.gamma().set(oldGamma);oldGamma=null;}
   boolean down = GLFW.glfwGetKey(client.getWindow().handle(), GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
   if (down && !held && (client.gui.screen() == null || client.gui.screen() instanceof TitleScreen)) client.gui.setScreen(new LeafScreen(client.gui.screen()));
   held = down;
   if (client.player != null && client.gui.screen() == null && LeafSettings.sprint && client.player.zza > 0 && !client.player.isShiftKeyDown()) client.player.setSprinting(true);
  });
 }
}
