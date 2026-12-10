package com.abhix.leaf;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
public final class LeafHud {
 public static final String[] NAMES={"FPS","CPS","Coordinates","Ping","Armor","Effects","Keystrokes","Badge","Held item","Health","Hunger","Experience","Direction","Movement speed","Session time","Local clock","Memory usage","Biome","Day & time","Sprint status","Air","Armor durability","Main hand count","Frame time"};
 private static final int COUNT=LeafModuleStyle.COUNT;
 private static final ArrayDeque<Long> left=new ArrayDeque<>(),right=new ArrayDeque<>();
 private static final String[] EMPTY=new String[0];
 private static final String[][] display=new String[COUNT][];
 private static final int[] measured=new int[COUNT], heights=new int[COUNT];
 private static int ticks;private static long joined;
 private static double lastX,lastZ,speed;private static boolean tracking;
 static{java.util.Arrays.fill(display,EMPTY);}
 public static void register(){HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT,Identifier.fromNamespaceAndPath("leafclient","hud"),(g,d)->draw(g));}
 public static synchronized void click(int b){if(b==0)left.addLast(System.nanoTime());else if(b==1)right.addLast(System.nanoTime());}
 private static void trim(ArrayDeque<Long> q,long now){while(!q.isEmpty()&&now-q.peekFirst()>1000000000L)q.removeFirst();}
 private static synchronized String cps(int mode){long n=System.nanoTime();trim(left,n);trim(right,n);return mode==1?""+(left.size()+right.size()):left.size()+" / "+right.size();}
 public static boolean enabled(int i){return switch(i){case 0->LeafSettings.fps;case 1->LeafSettings.cps;case 2->LeafSettings.coords;case 3->LeafSettings.ping;case 4->LeafSettings.armor;case 5->LeafSettings.potions;case 6->LeafSettings.keys;case 7->LeafSettings.cosmetic>0;case 8->LeafSettings.durability;default->LeafModuleStyle.extra[i];};}
 public static void toggle(int i){switch(i){case 0->LeafSettings.fps=!LeafSettings.fps;case 1->LeafSettings.cps=!LeafSettings.cps;case 2->LeafSettings.coords=!LeafSettings.coords;case 3->LeafSettings.ping=!LeafSettings.ping;case 4->LeafSettings.armor=!LeafSettings.armor;case 5->LeafSettings.potions=!LeafSettings.potions;case 6->LeafSettings.keys=!LeafSettings.keys;case 7->LeafSettings.cosmetic=LeafSettings.cosmetic>0?0:1;case 8->LeafSettings.durability=!LeafSettings.durability;default->LeafModuleStyle.extra[i]=!LeafModuleStyle.extra[i];}display[i]=EMPTY;}
 private static String decimal(double n){return String.format(Locale.ROOT,"%.1f",n);}
 private static String time(long seconds){return String.format(Locale.ROOT,"%02d:%02d:%02d",seconds/3600,seconds/60%60,seconds%60);}
 private static String tagged(int i,String v){return LeafModuleStyle.label[i]?NAMES[i]+": "+v:v;}
 private static String[] one(int i,String v){return new String[]{tagged(i,v)};}
 private static String[] values(int i,Minecraft m){
  var p=m.player;if(p==null)return EMPTY;boolean compact=LeafModuleStyle.format[i]==1;
  return switch(i){
   case 0->one(i,m.getFps()+" FPS");
   case 1->one(i,cps(compact?1:0)+" CPS");
   case 2->one(i,compact?p.getBlockX()+", "+p.getBlockZ():p.getBlockX()+" / "+p.getBlockY()+" / "+p.getBlockZ());
   case 3->{var info=m.getConnection()==null?null:m.getConnection().getPlayerInfo(p.getUUID());yield one(i,info==null?"Local":info.getLatency()+" ms");}
   case 4->one(i,compact?(p.getArmorValue()*5)+"%":p.getArmorValue()+" / 20");
   case 5->{List<String> a=new ArrayList<>();for(var e:p.getActiveEffects()){if(a.size()>=6)break;a.add(e.getEffect().value().getDisplayName().getString()+" "+(compact?"":e.getDuration()/20+"s"));}yield a.toArray(String[]::new);}
   case 8->{var held=p.getMainHandItem();yield held.isDamageableItem()?one(i,(compact?"":held.getHoverName().getString()+" ")+(held.getMaxDamage()-held.getDamageValue())+"/"+held.getMaxDamage()):EMPTY;}
   case 9->one(i,compact?Math.round(100*p.getHealth()/Math.max(1,p.getMaxHealth()))+"%":decimal(p.getHealth())+" / "+decimal(p.getMaxHealth()));
   case 10->one(i,compact?p.getFoodData().getFoodLevel()*5+"%":p.getFoodData().getFoodLevel()+" / 20");
   case 11->one(i,compact?"Lv "+p.experienceLevel:"Lv "+p.experienceLevel+" / "+Math.round(p.experienceProgress*100)+"%");
   case 12->one(i,compact?Math.round(p.getYRot())+"°":p.getDirection().getName().toUpperCase(Locale.ROOT)+" "+Math.round(p.getYRot())+"°");
   case 13->one(i,decimal(speed*(compact?3.6:1))+(compact?" km/h":" b/s"));
   case 14->one(i,time(Math.max(0,(System.nanoTime()-joined)/1000000000L)));
   case 15->one(i,java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern(compact?"h:mm a":"HH:mm:ss")));
   case 16->{Runtime rt=Runtime.getRuntime();long used=rt.totalMemory()-rt.freeMemory();yield one(i,compact?Math.round(100.0*used/rt.maxMemory())+"%":used/1048576+" MB");}
   case 17->one(i,p.level().getBiome(p.blockPosition()).unwrapKey().map(k->compact?k.identifier().getPath():k.identifier().toString()).orElse("Unknown"));
   case 18->{long d=p.level().getOverworldClockTime();yield one(i,compact?"Day "+(d/24000+1):"Day "+(d/24000+1)+" / "+String.format(Locale.ROOT,"%02d:%02d",Math.floorMod(d+6000,24000)/1000,Math.floorMod(d+6000,1000)*60/1000));}
   case 19->one(i,p.isSprinting()?"Sprinting":"Walking");
   case 20->one(i,compact?Math.round(100.0*p.getAirSupply()/Math.max(1,p.getMaxAirSupply()))+"%":p.getAirSupply()+" / "+p.getMaxAirSupply());
   case 21->{List<String> a=new ArrayList<>();for(EquipmentSlot slot:new EquipmentSlot[]{EquipmentSlot.HEAD,EquipmentSlot.CHEST,EquipmentSlot.LEGS,EquipmentSlot.FEET}){var item=p.getItemBySlot(slot);if(item.isDamageableItem()){int left=item.getMaxDamage()-item.getDamageValue();a.add(slot.getName()+": "+(compact?Math.round(100.0*left/item.getMaxDamage())+"%":left+"/"+item.getMaxDamage()));}}yield a.toArray(String[]::new);}
   case 22->one(i,(compact?"":p.getMainHandItem().getHoverName().getString()+" x")+p.getMainHandItem().getCount());
   case 23->one(i,m.getFps()>0?decimal(1000.0/m.getFps())+" ms avg":"--");
   default->EMPTY;
  };
 }
 public static void tick(Minecraft m){ticks++;if(m.player==null){if(tracking){synchronized(LeafHud.class){left.clear();right.clear();}java.util.Arrays.fill(display,EMPTY);}tracking=false;joined=0;speed=0;return;}
  var p=m.player;if(!tracking){tracking=true;joined=System.nanoTime();lastX=p.getX();lastZ=p.getZ();}double dx=p.getX()-lastX,dz=p.getZ()-lastZ;double distance=Math.sqrt(dx*dx+dz*dz);speed=distance>16?0:speed*.65+distance*20*.35;lastX=p.getX();lastZ=p.getZ();
  for(int i=0;i<COUNT;i++){if(!enabled(i)||i==6||i==7){display[i]=EMPTY;continue;}if(ticks%Math.max(LeafSettings.fastUi?4:1,LeafModuleStyle.refresh[i])!=0)continue;String[] next=values(i,m);int pad=LeafModuleStyle.padding[i],w=44;for(int j=0;j<next.length;j++){next[j]=m.font.plainSubstrByWidth(next[j],196-pad*2);w=Math.max(w,m.font.width(next[j])+pad*2);}measured[i]=w;heights[i]=Math.max(15,9+pad*2);display[i]=next;}
 }
 public static int boxWidth(int i,Minecraft m,boolean preview){if(i==6)return 76+LeafModuleStyle.padding[i]*2;if(i==7)return 22+LeafModuleStyle.padding[i]*2;return Math.max(preview?m.font.width(NAMES[i])+LeafModuleStyle.padding[i]*2:44,measured[i]);}
 public static int boxHeight(int i,Minecraft m,boolean preview){if(i==6)return 65+LeafModuleStyle.padding[i]*2;if(i==7)return 20+LeafModuleStyle.padding[i]*2;return Math.max(1,display[i].length)*(Math.max(15,9+LeafModuleStyle.padding[i]*2)+2);}
 public static int x(int i,int w,Minecraft m,boolean preview){return Math.max(0,Math.min(LeafSettings.moduleX[i],w-boxWidth(i,m,preview)));}
 public static int y(int i,int h,Minecraft m,boolean preview){return Math.max(0,Math.min(LeafSettings.moduleY[i],h-boxHeight(i,m,preview)));}
 private static void tile(GuiGraphicsExtractor g,Minecraft m,int i,int x,int y,int w,int h,String t,boolean on){if(on||LeafModuleStyle.background[i])g.fill(x,y,x+w,y+h,on?LeafModuleStyle.accent(i):LeafModuleStyle.bg(i));g.text(m.font,t,x+(w-m.font.width(t))/2,y+(h-8)/2,on?0xff101820:LeafModuleStyle.text(i),LeafModuleStyle.shadow[i]);}
 public static void render(int i,GuiGraphicsExtractor g,Minecraft m,int x,int y,boolean preview){int pad=LeafModuleStyle.padding[i],w=boxWidth(i,m,preview);
  if(i==6){var o=m.options;int xx=x+pad,yy=y+pad;if(LeafModuleStyle.background[i])g.fill(x,y,x+w,y+65+2*pad,LeafModuleStyle.bg(i));tile(g,m,i,xx+26,yy,24,18,"W",o.keyUp.isDown());tile(g,m,i,xx,yy+20,24,18,"A",o.keyLeft.isDown());tile(g,m,i,xx+26,yy+20,24,18,"S",o.keyDown.isDown());tile(g,m,i,xx+52,yy+20,24,18,"D",o.keyRight.isDown());tile(g,m,i,xx,yy+40,37,12,"LMB",o.keyAttack.isDown());tile(g,m,i,xx+39,yy+40,37,12,"RMB",o.keyUse.isDown());tile(g,m,i,xx,yy+54,76,11,"SPACE",o.keyJump.isDown());if(LeafModuleStyle.border[i])g.fill(x,y,x+1,y+65+2*pad,LeafModuleStyle.accent(i));return;}
  if(i==7){if(LeafModuleStyle.background[i])g.fill(x,y,x+w,y+20+2*pad,LeafModuleStyle.bg(i));LeafArt.emblem(g,x+pad,y+pad,2,Math.max(1,LeafSettings.cosmetic),LeafModuleStyle.accent(i));return;}
  String[] lines=display[i];int h=Math.max(15,9+pad*2);
  if(lines.length==0){if(!preview)return;drawLine(i,g,m,NAMES[i],x,y,w,h,pad);return;}
  for(String line:lines){drawLine(i,g,m,line,x,y,w,h,pad);y+=h+2;}
 }
 private static void drawLine(int i,GuiGraphicsExtractor g,Minecraft m,String line,int x,int y,int w,int h,int pad){if(LeafModuleStyle.background[i])g.fill(x,y,x+w,y+h,LeafModuleStyle.bg(i));if(LeafModuleStyle.border[i])g.fill(x,y,x+2,y+h,LeafModuleStyle.accent(i));g.text(m.font,line,x+pad,y+(h-8)/2,LeafModuleStyle.text(i),LeafModuleStyle.shadow[i]);}
 private static void draw(GuiGraphicsExtractor g){Minecraft m=Minecraft.getInstance();if(m.player==null||m.gui.screen()!=null)return;for(int i=0;i<COUNT;i++)if(enabled(i))render(i,g,m,x(i,g.guiWidth(),m,false),y(i,g.guiHeight(),m,false),false);
  if(LeafSettings.crosshair){int cx=g.guiWidth()/2,cy=g.guiHeight()/2,c=LeafSettings.COLORS[LeafSettings.crossTheme],s=LeafSettings.crossSize,k=LeafSettings.crossGap,t=LeafSettings.crossThickness,o=t/2;g.fill(cx-k-s,cy-o,cx-k,cy-o+t,c);g.fill(cx+k+1,cy-o,cx+k+s+1,cy-o+t,c);g.fill(cx-o,cy-k-s,cx-o+t,cy-k,c);g.fill(cx-o,cy+k+1,cx-o+t,cy+k+s+1,c);}
 }
}