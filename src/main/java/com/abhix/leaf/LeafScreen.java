package com.abhix.leaf;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
public final class LeafScreen extends Screen {
 private final Screen parent;
 public LeafScreen(Screen parent){super(Component.literal("Leaf Client"));this.parent=parent;}
 @Override protected void init(){
 int x=width/2-100,y=height/2-45;
 addRenderableWidget(Button.builder(label(), b->{LeafSettings.sprint=!LeafSettings.sprint;LeafSettings.save();b.setMessage(label());}).bounds(x,y,200,24).build());
 addRenderableWidget(Button.builder(Component.literal("Back"),b->onClose()).bounds(x,y+34,200,24).build());
 }
 private Component label(){return Component.literal("Toggle Sprint: "+(LeafSettings.sprint?"ON":"OFF"));}
 @Override public void onClose(){minecraft.gui.setScreen(parent);}
}
