package com.abhix.leaf.mixin;
import com.abhix.leaf.LeafHomeScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(TitleScreen.class)
public abstract class TitleMixin extends Screen {
 protected TitleMixin(Component title){super(title);}
 @Inject(method="init",at=@At("TAIL"))
 private void leaf$init(CallbackInfo ci){
 addRenderableWidget(Button.builder(Component.literal("Leaf Client"),b->minecraft.gui.setScreen(new LeafHomeScreen())).bounds(8,8,110,20).build());
 }
}
