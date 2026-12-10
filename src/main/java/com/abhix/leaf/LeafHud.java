package com.abhix.leaf;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import org.lwjgl.glfw.GLFW;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class LeafHud {
 public static final String[] NAMES={"FPS","CPS","Coordinates","Ping","Armor","Effects","Keystrokes","Badge"};
 private static final ArrayDeque<Long> left=new ArrayDeque<>(),right=new ArrayDeque<>();
 private static String[] cached=new String[6];
 public static void register(){HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT,Identifier.fromNamespaceAndPath("leafclient","hud"),(g,d)->draw(g));}
 public static synchronized void click(int button){if(button==0)left.addLast(System.nanoTime());else if(button==1)right.addLast(System.nanoTime());}
 private static void trim(ArrayDeque<Long> q,long now){while(!q.isEmpty()&&now-q.peekFirst()>1000000000L)q.removeFirst();}
 private static synchronized String cps(){long n=System.nanoTime();trim(left,n);trim(right,n);return left.size()+" / "+right.size()+" CPS";}
 public static void tick(Minecraft m){
  if(m.player==null){synchronized(LeafHud.class){left.clear();right.clear();}cached=new String[6];return;}
  cached[2]=m.player.getBlockX()+" / "+m.player.getBlockY()+" / "+m.player.getBlockZ();
  var info=m.getConnection()==null?null:m.getConnection().getPlayerInfo(m.player.getUUID());cached[3]=info==null?"Local world":info.getLatency()+" ms";
  cached[4]="Armor "+m.player.getArmorValue()+" / 20";
 }
 public static boolean enabled(int i){return switch(i){case 0->LeafSettings.fps;case 1->LeafSettings.cps;case 2->LeafSettings.coords;case 3->LeafSettings.ping;case 4->LeafSettings.armor;case 5->LeafSettings.potions;case 6->LeafSettings.keys;case 7->LeafSettings.cosmetic>0;default->false;};}
 public static List<String> lines(int i,Minecraft m,boolean preview){
  if(i==0)return List.of(m.getFps()+" FPS");
  if(i==1)return List.of(cps());
  if(i>=2&&i<=4)return List.of(cached[i]==null?NAMES[i]:cached[i]);
  if(i==5){List<String> a=new ArrayList<>();if(m.player!=null)for(var e:m.player.getActiveEffects()){if(a.size()>=6)break;a.add(e.getEffect().value().getDisplayName().getString()+" "+(e.getDuration()/20)+"s");}if(a.isEmpty()&&preview)a.add("Effects (none)");return a;}
  return List.of();
 }
 public static int boxWidth(int i,Minecraft m,boolean preview){if(i==6)return 76;if(i==7)return 22;int w=64;for(String t:lines(i,m,preview))w=Math.max(w,m.font.width(t)+12);return Math.min(200,w);}
 public static int boxHeight(int i,Minecraft m,boolean preview){return i==6?65:i==7?20:Math.max(17,lines(i,m,preview).size()*19);}
 public static int x(int i,int w,Minecraft m,boolean preview){return Math.max(0,Math.min(LeafSettings.moduleX[i],w-boxWidth(i,m,preview)));}
 public static int y(int i,int h,Minecraft m,boolean preview){return Math.max(0,Math.min(LeafSettings.moduleY[i],h-boxHeight(i,m,preview)));}
 private static int bg(){return ((LeafSettings.opacity*255/100)<<24)|0x152420;}
 private static void tile(GuiGraphicsExtractor g,Minecraft m,int x,int y,int w,int h,String t,boolean on){g.fill(x,y,x+w,y+h,on?LeafSettings.COLORS[LeafSettings.theme]:bg());g.text(m.font,t,x+(w-m.font.width(t))/2,y+(h-8)/2,on?0xff0d1b16:0xffffffff,false);}
 public static void render(int i,GuiGraphicsExtractor g,Minecraft m,int x,int y,boolean preview){
  int color=LeafSettings.COLORS[LeafSettings.theme];if(i==6){
   var o=m.options;
   tile(g,m,x+26,y,24,18,"W",o.keyUp.isDown());tile(g,m,x,y+20,24,18,"A",o.keyLeft.isDown());tile(g,m,x+26,y+20,24,18,"S",o.keyDown.isDown());tile(g,m,x+52,y+20,24,18,"D",o.keyRight.isDown());
   tile(g,m,x,y+40,37,12,"LMB",o.keyAttack.isDown());tile(g,m,x+39,y+40,37,12,"RMB",o.keyUse.isDown());tile(g,m,x,y+54,76,11,"SPACE",o.keyJump.isDown());return;}
  if(i==7){LeafArt.emblem(g,x,y,2,Math.max(1,LeafSettings.cosmetic),color);return;}
  int w=boxWidth(i,m,preview);for(String t:lines(i,m,preview)){g.fill(x,y,x+w,y+17,bg());g.fill(x,y,x+2,y+17,color);g.text(m.font,m.font.plainSubstrByWidth(t,w-10),x+5,y+4,0xffffffff,false);y+=19;}
 }
 private static void draw(GuiGraphicsExtractor g){Minecraft m=Minecraft.getInstance();if(m.player==null||m.gui.screen()!=null)return;
  for(int i=0;i<8;i++)if(enabled(i))render(i,g,m,x(i,g.guiWidth(),m,false),y(i,g.guiHeight(),m,false),false);
  if(LeafSettings.crosshair){int cx=g.guiWidth()/2,cy=g.guiHeight()/2,c=LeafSettings.COLORS[LeafSettings.theme],s=LeafSettings.crossSize,k=LeafSettings.crossGap;g.fill(cx-k-s,cy,cx-k,cy+1,c);g.fill(cx+k+1,cy,cx+k+s+1,cy+1,c);g.fill(cx,cy-k-s,cx+1,cy-k,c);g.fill(cx,cy+k+1,cx+1,cy+k+s+1,c);}
 }
}