package com.abhix.leaf;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.TitleScreen;
import org.lwjgl.glfw.GLFW;
public final class LeafClient implements ClientModInitializer {
 private boolean held; private boolean seenVanilla=false; private boolean wasInWorld=false; private Integer oldFov; private Double oldGamma;
 public void onInitializeClient() {
  LeafSettings.load();
  LeafHud.register();
  LeafWearables.register();
  ClientTickEvents.END_CLIENT_TICK.register(client -> {
   LeafHud.tick(client);
   if(client.player!=null)wasInWorld=true; if(client.gui.screen() instanceof TitleScreen){if((!seenVanilla||wasInWorld)&&LeafSettings.home){wasInWorld=false;seenVanilla=true;client.gui.setScreen(new LeafHomeScreen());}else seenVanilla=true;}
   boolean zooming=LeafSettings.zoom&&client.player!=null&&client.gui.screen()==null&&GLFW.glfwGetKey(client.getWindow().handle(),LeafSettings.zoomKey)==GLFW.GLFW_PRESS;
   if(zooming){if(oldFov==null)oldFov=client.options.fov().get();int current=client.options.fov().get();int target=Math.min(oldFov,LeafSettings.zoomFov);if(current!=target)client.options.fov().set(LeafSettings.reducedMotion?target:current+Integer.signum(target-current)*Math.min(6,Math.abs(target-current)));}else if(oldFov!=null){int current=client.options.fov().get(),target=oldFov;if(client.player==null||client.gui.screen()!=null||LeafSettings.reducedMotion){client.options.fov().set(target);oldFov=null;}else if(current==target){oldFov=null;}else client.options.fov().set(current+Integer.signum(target-current)*Math.min(6,Math.abs(target-current)));}
   if(LeafSettings.bright&&client.player!=null){if(oldGamma==null)oldGamma=client.options.gamma().get();if(client.options.gamma().get()!=1.0)client.options.gamma().set(1.0);}else if(oldGamma!=null){client.options.gamma().set(oldGamma);oldGamma=null;}
   boolean down = GLFW.glfwGetKey(client.getWindow().handle(), LeafSettings.menuKey) == GLFW.GLFW_PRESS;
   if (down && !held && (client.gui.screen() == null || client.gui.screen() instanceof TitleScreen || client.gui.screen() instanceof LeafHomeScreen)) client.gui.setScreen(new LeafScreen(client.gui.screen()));
   held = down;
   if (client.player != null && client.gui.screen() == null && LeafSettings.sprint && client.player.zza > 0 && !client.player.isShiftKeyDown()) client.player.setSprinting(true);
  });
 }
}
