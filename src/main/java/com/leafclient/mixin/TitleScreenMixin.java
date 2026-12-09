package com.leafclient.mixin;
import com.leafclient.LeafClient;
import com.leafclient.render.Render2DUtil;
import com.leafclient.theme.LeafTheme;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {
 protected TitleScreenMixin(Component title){super(title);}
 @Inject(method="init",at=@At("TAIL"))
 private void leaf$addButton(CallbackInfo ci){addRenderableWidget(Button.builder(Component.literal("Leaf Menu"),b->LeafClient.openMenu()).bounds(width-118,28,108,20).build());}
 @Inject(method="render",at=@At("TAIL"))
 private void leaf$renderBadge(GuiGraphics gui,int mouseX,int mouseY,float delta,CallbackInfo ci){int x=width-118;Render2DUtil.roundedRect(gui,x,5,108,19,5,0xCC131B16);Render2DUtil.leafMark(gui,x+4,7,11,LeafTheme.accent());gui.drawString(font,"LEAF CLIENT",x+21,10,LeafTheme.TEXT,true);}
}