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
 public static final String[] NAMES={"FPS","CPS","Coordinates","Ping","Armor","Effects","Keystrokes","Badge","Held item"};
 private static final ArrayDeque<Long> left=new ArrayDeque<>(),right=new ArrayDeque<>();
 private static final String[] cached=new String[9]; private static List<String> effects=List.of();private static final String[] EMPTY=new String[0];private static final String[][] display=new String[9][];private static final int[] measured=new int[9];private static int ticks;static{java.util.Arrays.fill(display,EMPTY);}
 public static void register(){HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT,Identifier.fromNamespaceAndPath("leafclient","hud"),(g,d)->draw(g));}
 public static synchronized void click(int button){if(button==0)left.addLast(System.nanoTime());else if(button==1)right.addLast(System.nanoTime());}
 private static void trim(ArrayDeque<Long> q,long now){while(!q.isEmpty()&&now-q.peekFirst()>1000000000L)q.removeFirst();}
 private static synchronized String cps(){long n=System.nanoTime();trim(left,n);trim(right,n);return left.size()+" / "+right.size()+" CPS";}
 public static void tick(Minecraft m){
  if(m.player==null){synchronized(LeafHud.class){left.clear();right.clear();}java.util.Arrays.fill(cached,null);java.util.Arrays.fill(display,EMPTY);effects=List.of();return;}
  if(++ticks%2!=0)return;cached[2]=m.player.getBlockX()+" / "+m.player.getBlockY()+" / "+m.player.getBlockZ();
  var info=m.getConnection()==null?null:m.getConnection().getPlayerInfo(m.player.getUUID());cached[3]=info==null?"Local world":info.getLatency()+" ms";
  cached[4]="Armor "+m.player.getArmorValue()+" / 20";var held=m.player.getMainHandItem();cached[8]=held.isDamageableItem()?held.getHoverName().getString()+" "+(held.getMaxDamage()-held.getDamageValue())+"/"+held.getMaxDamage():null;List<String> list=new ArrayList<>();for(var e:m.player.getActiveEffects()){if(list.size()>=6)break;list.add(e.getEffect().value().getDisplayName().getString()+" "+(e.getDuration()/20)+"s");}effects=List.copyOf(list);for(int i=0;i<9;i++){if(!enabled(i)||i==6||i==7){display[i]=EMPTY;continue;}String[] values=lines(i,m,false).toArray(String[]::new);if(!java.util.Arrays.equals(display[i],values)){int w=64;for(String value:values)w=Math.max(w,m.font.width(value)+12);measured[i]=Math.min(200,w);display[i]=values;}}
 }
 public static boolean enabled(int i){return switch(i){case 0->LeafSettings.fps;case 1->LeafSettings.cps;case 2->LeafSettings.coords;case 3->LeafSettings.ping;case 4->LeafSettings.armor;case 5->LeafSettings.potions;case 6->LeafSettings.keys;case 7->LeafSettings.cosmetic>0;case 8->LeafSettings.durability;default->false;};}
 public static List<String> lines(int i,Minecraft m,boolean preview){
  if(i==0)return List.of(m.getFps()+" FPS");
  if(i==1)return List.of(cps());
  if(i>=2&&i<=4)return List.of(cached[i]==null?NAMES[i]:cached[i]);
  if(i==5)return effects.isEmpty()&&preview?List.of("Effects (none)"):effects;
  if(i==8)return cached[8]==null?(preview?List.of("Held item durability"):List.of()):List.of(cached[8]);
  return List.of();
 }
 public static int boxWidth(int i,Minecraft m,boolean preview){if(i==6)return 76;if(i==7)return 22;int w=64;for(String t:lines(i,m,preview))w=Math.max(w,m.font.width(t)+12);return Math.min(200,w);}
 public static int boxHeight(int i,Minecraft m,boolean preview){return i==6?65:i==7?20:Math.max(17,lines(i,m,preview).size()*19);}
 public static int x(int i,int w,Minecraft m,boolean preview){return Math.max(0,Math.min(LeafSettings.moduleX[i],w-boxWidth(i,m,preview)));}
 public static int y(int i,int h,Minecraft m,boolean preview){return Math.max(0,Math.min(LeafSettings.moduleY[i],h-boxHeight(i,m,preview)));}
 private static int bg(){return ((LeafSettings.opacity*255/100)<<24)|0x152420;}
 private static void tile(GuiGraphicsExtractor g,Minecraft m,int x,int y,int w,int h,String t,boolean on){LeafArt.rounded(g,x,y,w,h,on?LeafSettings.COLORS[LeafSettings.theme]:bg());g.text(m.font,t,x+(w-m.font.width(t))/2,y+(h-8)/2,on?0xff0d1b16:0xffffffff,false);}
 public static void render(int i,GuiGraphicsExtractor g,Minecraft m,int x,int y,boolean preview){
  int color=LeafSettings.COLORS[LeafSettings.theme];if(i==6){
   var o=m.options;
   tile(g,m,x+26,y,24,18,"W",o.keyUp.isDown());tile(g,m,x,y+20,24,18,"A",o.keyLeft.isDown());tile(g,m,x+26,y+20,24,18,"S",o.keyDown.isDown());tile(g,m,x+52,y+20,24,18,"D",o.keyRight.isDown());
   tile(g,m,x,y+40,37,12,"LMB",o.keyAttack.isDown());tile(g,m,x+39,y+40,37,12,"RMB",o.keyUse.isDown());tile(g,m,x,y+54,76,11,"SPACE",o.keyJump.isDown());return;}
  if(i==7){LeafArt.emblem(g,x,y,2,Math.max(1,LeafSettings.cosmetic),color);return;}
  int w=boxWidth(i,m,preview);for(String t:lines(i,m,preview)){LeafArt.rounded(g,x,y,w,17,bg());g.fill(x,y,x+2,y+17,color);g.text(m.font,m.font.plainSubstrByWidth(t,w-10),x+5,y+4,0xffffffff,false);y+=19;}
 }
 private static void draw(GuiGraphicsExtractor g){Minecraft m=Minecraft.getInstance();if(m.player==null||m.gui.screen()!=null)return;
  for(int i=0;i<9;i++)if(enabled(i)){if(i==6||i==7){render(i,g,m,x(i,g.guiWidth(),m,false),y(i,g.guiHeight(),m,false),false);continue;}String[] lines=display[i];if(lines.length==0)continue;int w=measured[i],x=Math.max(0,Math.min(LeafSettings.moduleX[i],g.guiWidth()-w)),y=Math.max(0,Math.min(LeafSettings.moduleY[i],g.guiHeight()-lines.length*19));for(String value:lines){g.fill(x,y,x+w,y+17,bg());g.fill(x,y,x+2,y+17,LeafArt.accent());g.text(m.font,value,x+5,y+4,LeafArt.WHITE,false);y+=19;}}
  if(LeafSettings.crosshair){int cx=g.guiWidth()/2,cy=g.guiHeight()/2,c=LeafSettings.COLORS[LeafSettings.crossTheme],s=LeafSettings.crossSize,k=LeafSettings.crossGap,t=LeafSettings.crossThickness,o=t/2;g.fill(cx-k-s,cy-o,cx-k,cy-o+t,c);g.fill(cx+k+1,cy-o,cx+k+s+1,cy-o+t,c);g.fill(cx-o,cy-k-s,cx-o+t,cy-k,c);g.fill(cx-o,cy+k+1,cx-o+t,cy+k+s+1,c);}
 }
}