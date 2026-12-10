package com.abhix.leaf.mixin;
import com.abhix.leaf.LeafHud;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(MouseHandler.class)
public class MouseMixin {
 @Inject(method="onButton",at=@At("HEAD"),require=0)
 private void leaf$click(long window,MouseButtonInfo info,int action,CallbackInfo ci){
  Minecraft m=Minecraft.getInstance();
  if(action==GLFW.GLFW_PRESS&&m.player!=null&&m.gui.screen()==null)LeafHud.click(info.button());
 }
}