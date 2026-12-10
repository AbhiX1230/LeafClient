package com.abhix.leaf;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;
import net.minecraft.network.chat.Component;
public final class LeafHomeScreen extends Screen {
 private int focus=0;private static final String[] LABELS={"Singleplayer","Multiplayer","Leaf settings","Minecraft options","Vanilla menu","Quit"};
 public LeafHomeScreen(){super(Component.literal("Leaf Client"));}
 private int left(){return (width-buttonW())/2;}
 private int step(){return Math.max(12,Math.min(22,(height-37)/6));}
 private int top(){return Math.max(16,Math.min(height-6*step()-14,(height-6*step())/2));}
 private int buttonW(){return Math.min(188,width-8);}
 @Override public void extractRenderState(GuiGraphicsExtractor g,int mx,int my,float dt){
  LeafArt.backdrop(g,width,height);int c=LeafSettings.COLORS[LeafSettings.theme],x=left(),y=top();
  LeafArt.emblem(g,width/2-43,Math.max(4,y-42),4,1,c);
  g.text(minecraft.font,"LEAF CLIENT",width/2- minecraft.font.width("LEAF CLIENT")/2,Math.max(5,y-10),0xfff0fff8,false);
  for(int i=0;i<LABELS.length;i++){int yy=y+i*step();boolean hover=mx>=x&&mx<x+buttonW()&&my>=yy&&my<yy+step()-2;LeafArt.panel(g,x,yy,buttonW(),step()-2,hover||focus==i?0xff315446:0xff152b25);g.fill(x,yy,x+2,yy+step()-2,c);g.text(minecraft.font,LABELS[i],width/2-minecraft.font.width(LABELS[i])/2,yy+Math.max(2,(step()-10)/2),0xffeaf5ef,false);}
  g.text(minecraft.font,"Minecraft 26.2  |  AbhiX",8,height-13,0xff8ca39a,false);
 }
 @Override public boolean mouseClicked(MouseButtonEvent e,boolean dbl){
  if(e.buttonInfo().button()!=0)return super.mouseClicked(e,dbl);
  if(e.x()>=left()&&e.x()<left()+buttonW()){int row=(int)(e.y()-top());if(row>=0&&row/step()<LABELS.length&&row%step()<step()-2){
   activate(row/step());return true;
  }}return super.mouseClicked(e,dbl);
 }
 private void activate(int index){switch(index){case 0->minecraft.gui.setScreen(new SelectWorldScreen(this));case 1->minecraft.gui.setScreen(new JoinMultiplayerScreen(this));case 2->minecraft.gui.setScreen(new LeafScreen(this));case 3->minecraft.gui.setScreen(new OptionsScreen(this,minecraft.options,false));case 4->minecraft.gui.setScreen(new TitleScreen());case 5->minecraft.stop();}}
 @Override public boolean keyPressed(KeyEvent e){int k=e.key();if(k==GLFW.GLFW_KEY_DOWN||k==GLFW.GLFW_KEY_TAB){focus=(focus+1)%LABELS.length;return true;}if(k==GLFW.GLFW_KEY_UP){focus=(focus+LABELS.length-1)%LABELS.length;return true;}if(k==GLFW.GLFW_KEY_ENTER){activate(focus);return true;}return super.keyPressed(e);}
 @Override public boolean shouldCloseOnEsc(){return false;}
}