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
 private static final String[] LABEL={"Singleplayer","Multiplayer","Leaf settings","Minecraft options","Vanilla menu","Quit"};
 private static final String[] DETAIL={"Continue your adventure","Join your favorite servers","Modules, cosmetics & appearance","Video, audio & controls","",""};
 private final int[] bx=new int[6],by=new int[6],bw=new int[6],bh=new int[6];private final float[] hover=new float[6];private int focus=-1,brandX,brandY;private boolean wide;private long last;
 public LeafHomeScreen(){super(Component.literal("Leaf Client"));}
 @Override protected void init(){wide=width>=470&&height>=230;int w=Math.max(20,Math.min(226,wide?width/2-26:width-20));int gap=height<180?3:5;int reserve=wide?34:76;int h=Math.max(11,Math.min(34,(height-reserve-4*gap)/5));int x=wide?width/2+12:(width-w)/2;int total=4*(h+gap)+Math.max(10,h-4);int y=wide?(height-total)/2:Math.max(40,Math.min(height-total-16,(height-total+42)/2));
 brandX=wide?width/4:width/2;brandY=wide?height/2-45:Math.max(1,y-39);
 for(int i=0;i<4;i++){bx[i]=x;by[i]=y+i*(h+gap);bw[i]=w;bh[i]=h;}for(int i=4;i<6;i++){bx[i]=x+(i-4)*(w/2+2);by[i]=y+4*(h+gap);bw[i]=w/2-2;bh[i]=Math.max(10,h-4);}}
 private boolean hit(int i,double x,double y){return x>=bx[i]&&x<bx[i]+bw[i]&&y>=by[i]&&y<by[i]+bh[i];}
 @Override public void extractRenderState(GuiGraphicsExtractor g,int mx,int my,float dt){LeafArt.backdrop(g,width,height);int a=LeafArt.accent();long now=System.nanoTime();float t=last==0?1:Math.min(1,(now-last)/85000000f);last=now;
 if(wide){g.fill(width/2-12,25,width/2-11,height-25,LeafArt.EDGE);LeafArt.emblem(g,brandX-27,brandY-19,6,1,a);LeafArt.centered(g,minecraft.font,"L E A F   C L I E N T",brandX,brandY+39,LeafArt.WHITE);LeafArt.centered(g,minecraft.font,"A cleaner way to play.",brandX,brandY+55,LeafArt.MUTED);LeafArt.centered(g,minecraft.font,"MINECRAFT  /  26.2",brandX,brandY+73,a);}else{LeafArt.emblem(g,brandX-9,brandY,2,1,a);LeafArt.centered(g,minecraft.font,"L E A F   C L I E N T",brandX,brandY+20,LeafArt.WHITE);}
 for(int i=0;i<6;i++){boolean on=hit(i,mx,my)||focus==i;hover[i]=LeafSettings.fastUi||LeafSettings.reducedMotion?(on?1:0):hover[i]+((on?1:0)-hover[i])*t;int color=LeafArt.mix(i==0?0xff235444:LeafArt.CARD,i==0?0xff347c5d:0xff344752,hover[i]);LeafArt.panel(g,bx[i],by[i],bw[i],bh[i],color);if(i==0)g.fill(bx[i]+3,by[i]+5,bx[i]+5,by[i]+bh[i]-5,a);
 if(i<4&&bh[i]>=30){g.text(minecraft.font,LABEL[i],bx[i]+12,by[i]+6,LeafArt.WHITE,false);g.text(minecraft.font,DETAIL[i],bx[i]+12,by[i]+18,LeafArt.MUTED,false);g.text(minecraft.font,">",bx[i]+bw[i]-15,by[i]+11,a,false);}else LeafArt.centered(g,minecraft.font,LABEL[i],bx[i]+bw[i]/2,by[i]+(bh[i]-8)/2,LeafArt.WHITE);}
 g.text(minecraft.font,"LEAF  /  BETA 04",8,height-12,LeafArt.MUTED,false);String footer="AbhiX  |  26.2";g.text(minecraft.font,footer,width-minecraft.font.width(footer)-8,height-12,LeafArt.MUTED,false);}
 @Override public boolean mouseClicked(MouseButtonEvent e,boolean dbl){if(e.buttonInfo().button()!=0)return false;for(int i=0;i<6;i++)if(hit(i,e.x(),e.y())){activate(i);return true;}return false;}
 private void activate(int i){switch(i){case 0->minecraft.gui.setScreen(new SelectWorldScreen(this));case 1->minecraft.gui.setScreen(new JoinMultiplayerScreen(this));case 2->minecraft.gui.setScreen(new LeafScreen(this));case 3->minecraft.gui.setScreen(new OptionsScreen(this,minecraft.options,false));case 4->minecraft.gui.setScreen(new TitleScreen());case 5->minecraft.stop();}}
 @Override public boolean keyPressed(KeyEvent e){int k=e.key();if(k==GLFW.GLFW_KEY_DOWN||k==GLFW.GLFW_KEY_TAB){focus=(focus+1)%6;return true;}if(k==GLFW.GLFW_KEY_UP){focus=(focus+5)%6;return true;}if(k==GLFW.GLFW_KEY_ENTER){activate(Math.max(0,focus));return true;}return super.keyPressed(e);}
 @Override public boolean shouldCloseOnEsc(){return false;}
}