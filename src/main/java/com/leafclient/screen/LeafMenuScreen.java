package com.leafclient.screen;
import com.leafclient.animation.AnimationUtil;
import com.leafclient.render.Render2DUtil;
import com.leafclient.theme.LeafTheme;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
public final class LeafMenuScreen extends Screen {
 private final Screen parent; private int tab; private final long openedAt=System.nanoTime();
 private Button accent,particles,motion,speed;
 public LeafMenuScreen(Screen parent){super(Component.literal("Leaf Client"));this.parent=parent;}
 public Screen parentScreen(){return parent;}
 protected void init(){
 int w=Math.min(420,width-24),h=Math.min(270,height-24),x=(width-w)/2,y=(height-h)/2,s=Math.min(132,w/3);
 addRenderableWidget(Button.builder(Component.literal("X"),b->onClose()).bounds(x+w-25,y+10,16,17).build());
 String[] labels={"UI Showcase","Theme Accent","Animation Tuning"};
 for(int i=0;i<3;i++){final int index=i;addRenderableWidget(Button.builder(Component.literal(labels[i]),b->{tab=index;refresh();}).bounds(x+10,y+50+i*29,s-16,23).build());}
 int cx=x+s+22,cw=w-s-44;
 accent=addRenderableWidget(Button.builder(Component.literal("Accent"),b->{LeafTheme.nextAccent();refresh();}).bounds(cx,y+91,cw,20).build());
 particles=addRenderableWidget(Button.builder(Component.literal("Particles"),b->{LeafTheme.toggleParticles();refresh();}).bounds(cx,y+119,cw,20).build());
 motion=addRenderableWidget(Button.builder(Component.literal("Motion"),b->{LeafTheme.toggleMotion();refresh();}).bounds(cx,y+147,cw,20).build());
 speed=addRenderableWidget(Button.builder(Component.literal("Speed"),b->{LeafTheme.nextSpeed();refresh();}).bounds(cx,y+175,cw,20).build());refresh();
 }
 private void refresh(){
 accent.visible=tab==0||tab==1;particles.visible=tab==0;motion.visible=tab==0||tab==2;speed.visible=tab==2;
 accent.setMessage(Component.literal("Theme: "+LeafTheme.accentName()));
 particles.setMessage(Component.literal("Floating leaves: "+(LeafTheme.particles()?"ON":"OFF")));
 motion.setMessage(Component.literal("Smooth animations: "+(LeafTheme.motion()?"ON":"OFF")));
 speed.setMessage(Component.literal("Animation speed: "+LeafTheme.speed()+"x"));
 }
 public void render(GuiGraphics g,int mx,int my,float delta){
 g.fill(0,0,width,height,0x99070F0A);
 int w=Math.min(420,width-24),h=Math.min(270,height-24),x=(width-w)/2,y=(height-h)/2,s=Math.min(132,w/3);
 float elapsed=(System.nanoTime()-openedAt)/1_000_000_000f;
 int rise=LeafTheme.motion()?Math.round((1-AnimationUtil.easeOutCubic(elapsed*4*LeafTheme.speed()))*15):0;
 Render2DUtil.roundedRect(g,x+3,y+6,w,h,11,0x66000000);
 Render2DUtil.roundedRect(g,x,y-rise,w,h,11,LeafTheme.PANEL);
 g.fill(x+s,y+35-rise,x+s+1,y+h-10-rise,LeafTheme.BORDER);
 Render2DUtil.leafMark(g,x+12,y+9-rise,20,LeafTheme.accent());
 g.drawString(font,"LEAF CLIENT",x+42,y+16-rise,LeafTheme.TEXT,true);
 String[] headings={"UI Showcase","Theme Accent","Animation Tuning"};
 g.drawString(font,headings[tab],x+s+18,y+52-rise,LeafTheme.TEXT,true);
 g.drawString(font,"Customize the look, not gameplay.",x+s+18,y+68-rise,LeafTheme.MUTED,false);
 if(LeafTheme.particles())for(int i=0;i<7;i++){int px=x+12+(i*73+(int)(elapsed*8))%Math.max(20,w-24),py=y+40+i*31%Math.max(24,h-60);g.fill(px,py,px+2,py+3,0x552ECC71);}
 super.render(g,mx,my,delta);
 }
 public void onClose(){if(minecraft!=null)minecraft.setScreen(parent);}
}