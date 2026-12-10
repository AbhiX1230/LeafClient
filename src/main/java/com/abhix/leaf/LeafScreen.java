package com.abhix.leaf;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

/** Custom rendered dashboard: no vanilla button textures. */
public final class LeafScreen extends Screen {
 private final Screen parent;
 private final List<Card> cards=new ArrayList<>();
 private int tab,dragX,dragY;
 private boolean dragging;
 private record Card(int x,int y,int w,int h,String title,String detail,boolean active,Runnable action){
  boolean hit(double mx,double my){return mx>=x&&mx<x+w&&my>=y&&my<y+h;}
 }
 public LeafScreen(Screen parent){super(Component.literal("Leaf Client"));this.parent=parent;}
 private void add(int x,int y,int w,int h,String t,String d,boolean a,Runnable r){cards.add(new Card(x,y,w,h,t,d,a,r));}
 private void toggle(int x,int y,int w,String t,boolean on,Runnable r){add(x,y,w,32,t,on?"ENABLED":"DISABLED",on,r);}
 private void layout(){
  cards.clear();int w=Math.min(390,width-16),x=(width-w)/2,y=Math.max(6,(height-210)/2),side=82,b=x+side+8,c=w-side-17,half=(c-6)/2;
  String[] tabs={"Modules","Cosmetics","HUD layout","Settings"};
  for(int i=0;i<4;i++){final int k=i;add(x+5,y+36+i*29,side-9,25,tabs[i],"",tab==i,()->{tab=k;dragging=false;});}
  add(x+5,y+174,side-9,23,"Done","",false,this::onClose);
  if(tab==0){
   toggle(b,y+34,half,"Toggle Sprint",LeafSettings.sprint,()->LeafSettings.sprint=!LeafSettings.sprint);
   toggle(b+half+6,y+34,half,"FPS",LeafSettings.fps,()->LeafSettings.fps=!LeafSettings.fps);
   toggle(b,y+70,half,"Coordinates",LeafSettings.coords,()->LeafSettings.coords=!LeafSettings.coords);
   toggle(b+half+6,y+70,half,"Keystrokes",LeafSettings.keys,()->LeafSettings.keys=!LeafSettings.keys);
   toggle(b,y+106,half,"Clicks / sec",LeafSettings.cps,()->LeafSettings.cps=!LeafSettings.cps);
   toggle(b+half+6,y+106,half,"Crosshair",LeafSettings.crosshair,()->LeafSettings.crosshair=!LeafSettings.crosshair);
   toggle(b,y+142,half,"Ping",LeafSettings.ping,()->LeafSettings.ping=!LeafSettings.ping);
   toggle(b+half+6,y+142,half,"Armor",LeafSettings.armor,()->LeafSettings.armor=!LeafSettings.armor);
   toggle(b,y+178,half,"Effects",LeafSettings.potions,()->LeafSettings.potions=!LeafSettings.potions);
   toggle(b+half+6,y+178,half,"Zoom (C)",LeafSettings.zoom,()->LeafSettings.zoom=!LeafSettings.zoom);
  }else if(tab==1){
   String[] capes={"None","Emerald","Glacier","Amethyst","Amber"};
   add(b,y+34,c,30,"Cape: "+capes[LeafSettings.cape],"CLICK TO CYCLE",LeafSettings.cape>0,()->LeafSettings.cape=(LeafSettings.cape+1)%5);
   String[] wear={"None","Animated wings","Crown","Halo"};
   for(int i=0;i<wear.length;i++){final int k=i;add(b,y+68+i*30,c,26,wear[i],i==0?"":"LOCAL 3D COSMETIC",LeafSettings.wearable==i,()->LeafSettings.wearable=k);}
  }else if(tab==2){
   add(b,y+34,c,30,"Reset HUD position","",false,()->{LeafSettings.hudX=8;LeafSettings.hudY=8;});
   add(b,y+68,c,30,"Move HUD to top right","",false,()->{LeafSettings.hudX=Math.max(0,width-140);LeafSettings.hudY=8;});
  }else{
   toggle(b,y+34,half,"Brightness",LeafSettings.bright,()->LeafSettings.bright=!LeafSettings.bright);
   toggle(b+half+6,y+34,half,"Particles",LeafSettings.particles,()->LeafSettings.particles=!LeafSettings.particles);
   add(b,y+70,c,30,"Theme: "+LeafSettings.THEMES[LeafSettings.theme],"CLICK TO CYCLE",true,()->LeafSettings.theme=(LeafSettings.theme+1)%4);
   add(b,y+104,c,30,"Zoom: "+LeafSettings.zoomFov+" FOV","CLICK TO CYCLE",false,()->LeafSettings.zoomFov=LeafSettings.zoomFov==20?30:LeafSettings.zoomFov==30?40:20);
   add(b,y+138,c,30,"Badge: "+LeafSettings.COSMETICS[LeafSettings.cosmetic],"CLICK TO CYCLE",false,()->LeafSettings.cosmetic=(LeafSettings.cosmetic+1)%4);
   add(b,y+172,c,30,"Reset settings","",false,LeafSettings::reset);
  }
 }
 @Override protected void init(){layout();}
 private int hx(){return Math.min(LeafSettings.hudX,Math.max(0,width-125));}
 private int hy(){return Math.min(LeafSettings.hudY,Math.max(0,height-90));}
 @Override public boolean mouseClicked(MouseButtonEvent e,boolean dbl){
  if(e.buttonInfo().button()!=0)return super.mouseClicked(e,dbl);
  if(tab==2&&e.x()>=hx()&&e.x()<hx()+125&&e.y()>=hy()&&e.y()<hy()+85){dragging=true;dragX=(int)e.x()-hx();dragY=(int)e.y()-hy();return true;}
  for(Card c:List.copyOf(cards))if(c.hit(e.x(),e.y())){c.action.run();LeafSettings.save();layout();return true;}
  return super.mouseClicked(e,dbl);
 }
 @Override public boolean mouseDragged(MouseButtonEvent e,double dx,double dy){if(!dragging)return super.mouseDragged(e,dx,dy);LeafSettings.hudX=Math.max(0,Math.min(width-125,(int)e.x()-dragX));LeafSettings.hudY=Math.max(0,Math.min(height-90,(int)e.y()-dragY));return true;}
 @Override public boolean mouseReleased(MouseButtonEvent e){if(dragging){dragging=false;LeafSettings.save();return true;}return super.mouseReleased(e);}
 @Override public void extractRenderState(GuiGraphicsExtractor g,int mx,int my,float dt){
  LeafArt.backdrop(g,width,height);
  int w=Math.min(390,width-16),x=(width-w)/2,y=Math.max(6,(height-210)/2),a=LeafSettings.COLORS[LeafSettings.theme];
  g.fill(x+3,y+3,x+w+3,y+216,0x66000000);g.fill(x,y,x+w,y+213,0xff111b19);g.fill(x,y,x+w,y+2,a);g.fill(x,y+29,x+82,y+213,0xff0b1513);
  LeafArt.emblem(g,x+8,y+6,2,1,a);g.text(minecraft.font,"LEAF / CLIENT",x+32,y+10,0xffe7f4ed,false);g.text(minecraft.font,"26.2",x+w-30,y+10,0xff8ca39a,false);
  for(Card c:cards){boolean hover=c.hit(mx,my);g.fill(c.x,c.y,c.x+c.w,c.y+c.h,hover?0xff30483e:c.active?0xff203b30:0xff192725);if(c.active)g.fill(c.x,c.y,c.x+2,c.y+c.h,a);g.text(minecraft.font,c.title,c.x+5,c.y+(c.detail.isEmpty()?8:4),0xfff0f6f2,false);if(!c.detail.isEmpty())g.text(minecraft.font,c.detail,c.x+5,c.y+14,c.active?a:0xff91a39a,false);}
  if(tab==2){int px=hx(),py=hy();g.fill(px,py,px+125,py+85,0xee152820);g.fill(px,py,px+125,py+2,a);g.text(minecraft.font,"DRAG HUD GROUP",px+5,py+6,a,false);g.text(minecraft.font,"144 FPS   25 ms",px+5,py+22,0xffffffff,false);g.text(minecraft.font,"0 / 64 / 0",px+5,py+36,0xffffffff,false);g.text(minecraft.font,"W  A  S  D",px+5,py+50,0xffffffff,false);g.text(minecraft.font,"Release to save",px+5,py+69,0xffa8bcb2,false);}
 }
 @Override public void onClose(){LeafSettings.save();minecraft.gui.setScreen(parent);}
}