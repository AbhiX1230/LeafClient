package com.abhix.leaf;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;
public final class LeafModuleScreen extends Screen {
 private final Screen parent;private int module,page;private final List<Option> options=new ArrayList<>();
 private record Option(String title,String value,Runnable action){}
 public LeafModuleScreen(Screen parent,int i){super(Component.literal("Module customization"));this.parent=parent;module=Math.max(0,Math.min(LeafModuleStyle.COUNT-1,i));}
 private int left(){return Math.max(6,(width-360)/2);}private int w(){return width-2*left();}private int top(){return height<180?47:76;}private int rows(){return Math.max(1,(height-top()-32)/25);}private int cols(){return w()>250?2:1;}private int per(){return rows()*cols();}
 private void add(String n,String v,Runnable r){options.add(new Option(n,v,r));}private String on(boolean b){return b?"On":"Off";}
 private void populate(){int i=module;options.clear();
 add("Module",LeafHud.NAMES[i],()->{module=(module+1)%LeafModuleStyle.COUNT;page=0;});
 add("Enabled",on(LeafHud.enabled(i)),()->LeafHud.toggle(i));
 add("Background",on(LeafModuleStyle.background[i]),()->LeafModuleStyle.background[i]=!LeafModuleStyle.background[i]);
 add("Background opacity",LeafModuleStyle.opacity[i]+"%",()->LeafModuleStyle.opacity[i]=LeafModuleStyle.opacity[i]>=100?0:Math.min(100,LeafModuleStyle.opacity[i]+10));
 add("Accent strip",on(LeafModuleStyle.border[i]),()->LeafModuleStyle.border[i]=!LeafModuleStyle.border[i]);
 add("Accent color",LeafModuleStyle.COLOR_NAMES[LeafModuleStyle.accent[i]],()->LeafModuleStyle.accent[i]=(LeafModuleStyle.accent[i]+1)%7);
 if(i!=7){add("Text color",LeafModuleStyle.COLOR_NAMES[LeafModuleStyle.text[i]],()->LeafModuleStyle.text[i]=(LeafModuleStyle.text[i]+1)%7);add("Text shadow",on(LeafModuleStyle.shadow[i]),()->LeafModuleStyle.shadow[i]=!LeafModuleStyle.shadow[i]);}
 add("Padding",LeafModuleStyle.padding[i]+" px",()->LeafModuleStyle.padding[i]=LeafModuleStyle.padding[i]>=12?2:LeafModuleStyle.padding[i]+2);
 if(i!=6&&i!=7){add("Show name",on(LeafModuleStyle.label[i]),()->LeafModuleStyle.label[i]=!LeafModuleStyle.label[i]);add("Update interval",LeafModuleStyle.refresh[i]+" ticks",()->LeafModuleStyle.refresh[i]=switch(LeafModuleStyle.refresh[i]){case 1->2;case 2->5;case 5->10;case 10->20;default->1;});if(i!=0&&i!=3&&i!=14&&i!=19&&i!=23)add("Display format",LeafModuleStyle.format[i]==0?"Detailed":"Compact",()->LeafModuleStyle.format[i]^=1);}
 add("Position / X",LeafSettings.moduleX[i]+" px",()->LeafSettings.moduleX[i]=(LeafSettings.moduleX[i]+8)%Math.max(8,width-40));
 add("Position / Y",LeafSettings.moduleY[i]+" px",()->LeafSettings.moduleY[i]=(LeafSettings.moduleY[i]+8)%Math.max(8,height-30));
 add("Drag HUD modules","Open editor",()->minecraft.gui.setScreen(new LeafLayoutScreen(this)));
 add("Reset this style","Defaults",()->LeafModuleStyle.reset(i));page=Math.min(page,Math.max(0,(options.size()-1)/per()));}
 @Override protected void init(){populate();}
 @Override public void extractRenderState(GuiGraphicsExtractor g,int mx,int my,float dt){LeafArt.backdrop(g,width,height);int x=left(),w=w(),a=LeafArt.accent();LeafArt.panel(g,x,5,w,height-10,LeafArt.PANEL);g.text(minecraft.font,"MODULE STUDIO",x+9,12,a,false);g.text(minecraft.font,LeafHud.NAMES[module]+"  /  "+(module+1)+" of "+LeafModuleStyle.COUNT,x+9,25,LeafArt.WHITE,false);
 if(height>=180){int mw=LeafHud.boxWidth(module,minecraft,true);LeafHud.render(module,g,minecraft,x+(w-mw)/2,39,true);}
 for(int j=0;j<per();j++){int i=page*per()+j;if(i>=options.size())break;Option o=options.get(i);int c=j%cols(),l=x+c*w/cols()+4,r=x+(c+1)*w/cols()-4,y=top()+j/cols()*25;boolean over=mx>=l&&mx<r&&my>=y&&my<y+23;LeafArt.rounded(g,l,y,r-l,23,over?0xff344752:LeafArt.CARD);g.text(minecraft.font,minecraft.font.plainSubstrByWidth(o.title,r-l-10),l+5,y+3,LeafArt.WHITE,false);g.text(minecraft.font,minecraft.font.plainSubstrByWidth(o.value,r-l-10),l+5,y+13,a,false);}
 LeafArt.centered(g,minecraft.font,"< Prev",x+w/6,height-19,LeafArt.MUTED);LeafArt.centered(g,minecraft.font,"Next >",x+w/2,height-19,a);LeafArt.centered(g,minecraft.font,"Done",x+w*5/6,height-19,LeafArt.WHITE);}
 @Override public boolean mouseClicked(MouseButtonEvent e,boolean dbl){if(e.buttonInfo().button()!=0)return false;int x=left(),w=w(),mx=(int)e.x(),y=(int)e.y();if(mx<x||mx>=x+w)return false;if(y>=height-28){if(mx<x+w/3)page=Math.max(0,page-1);else if(mx<x+w*2/3)page=Math.min(Math.max(0,(options.size()-1)/per()),page+1);else onClose();return true;}if(y>=top()){int row=(y-top())/25,c=Math.min(cols()-1,(mx-x)*cols()/w),i=page*per()+row*cols()+c;if(row<rows()&&i<options.size()){options.get(i).action.run();LeafSettings.save();populate();return true;}}return false;}
 @Override public boolean keyPressed(KeyEvent e){if(e.key()==GLFW.GLFW_KEY_ESCAPE){onClose();return true;}if(e.key()==GLFW.GLFW_KEY_RIGHT||e.key()==GLFW.GLFW_KEY_LEFT){module=(module+(e.key()==GLFW.GLFW_KEY_RIGHT?1:LeafModuleStyle.COUNT-1))%LeafModuleStyle.COUNT;page=0;populate();return true;}return super.keyPressed(e);}
 @Override public void onClose(){LeafSettings.save();minecraft.gui.setScreen(parent);}
}