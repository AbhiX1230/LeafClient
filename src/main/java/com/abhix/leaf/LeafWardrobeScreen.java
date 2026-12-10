package com.abhix.leaf;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
public final class LeafWardrobeScreen extends Screen {
 private static final String[] CAPES={"None","Emerald / Leaf","Glacier / Summit","Amethyst / Moon","Amber / Solar"};
 private final Screen parent;private double angle=.25;private boolean dragging;
 public LeafWardrobeScreen(Screen parent){super(Component.literal("Leaf Wardrobe"));this.parent=parent;}
 private int split(){return width>=340?width*2/3:width;}
 private int cx(){return split()/2;}private int cy(){return height/2-7;}
 private void block(GuiGraphicsExtractor g,int x,int y,int w,int h,int c){if(w<=0||h<=0)return;g.fill(x,y,x+w,y+h,c);g.fill(x+w-Math.min(3,w),y+1,x+w,y+h,LeafArt.mix(c,0xff0e171d,.35f));g.fill(x,y,x+w,y+1,LeafArt.mix(c,0xffffffff,.22f));}
 @Override public void extractRenderState(GuiGraphicsExtractor g,int mx,int my,float dt){LeafArt.backdrop(g,width,height);int x=cx(),y=cy(),a=LeafArt.accent();LeafArt.panel(g,8,8,width-16,height-16,LeafArt.PANEL);g.text(minecraft.font,"LEAF WARDROBE",16,17,LeafArt.WHITE,false);g.text(minecraft.font,"LOCAL COSMETICS",16,30,LeafArt.MUTED,false);double theta=angle;int face=Math.max(10,(int)(26*Math.abs(Math.cos(theta)))),body=Math.max(12,(int)(25*Math.abs(Math.cos(theta))));int shift=(int)(5*Math.sin(theta));
 LeafArt.rounded(g,x-45,y+53,90,6,0xff0b1117);
 if(LeafSettings.cape>0){int c=LeafSettings.COLORS[LeafSettings.cape-1];block(g,x-body/2-4+shift,y-10,body+8,48,LeafArt.mix(c,0xff152029,.65f));g.fill(x-body/2-3+shift,y-9,x-body/2-1+shift,y+36,c);g.fill(x+body/2+1+shift,y-9,x+body/2+3+shift,y+36,c);LeafArt.emblem(g,x-8+shift,y+3,2,1,c);}
 if(LeafSettings.wings){int c=LeafSettings.COLORS[LeafSettings.wingTheme];for(int i=7;i>=0;i--){int w=5,h=Math.max(8,35-i*3),yy=y-20+i*2;block(g,x-body/2-4-i*w,yy,w+1,h,LeafArt.mix(c,0xff10202a,i*.055f));block(g,x+body/2-1+i*w,yy,w+1,h,LeafArt.mix(c,0xff10202a,i*.055f));}}
 block(g,x-body/2-7,y-10,7,28,0xff394e58);block(g,x+body/2,y-10,7,28,0xff394e58);block(g,x-body/2,y-10,body,30,0xff405d65);block(g,x-body/2,y+21,body/2-1,28,0xff293747);block(g,x+1,y+21,body/2-1,28,0xff293747);block(g,x-face/2,y-37,face,25,0xffc7a489);g.fill(x-face/2,y-37,x+face/2,y-30,0xff39424a);if(Math.cos(theta)>0){g.fill(x-5,y-25,x-2,y-23,0xff17222a);g.fill(x+2,y-25,x+5,y-23,0xff17222a);}
 if(LeafSettings.crown){int c=LeafSettings.COLORS[LeafSettings.crownTheme];block(g,x-face/2-2,y-40,face+4,5,c);for(int i=0;i<3;i++)block(g,x-face/2+i*face/3,y-45,3,5,c);}
 if(LeafSettings.halo){int c=LeafSettings.COLORS[LeafSettings.haloTheme];g.fill(x-15,y-53,x+15,y-51,c);g.fill(x-15,y-51,x-13,y-47,c);g.fill(x+13,y-51,x+15,y-47,c);g.fill(x-13,y-47,x+13,y-45,c);}
 if(width>=340){int sx=split();g.fill(sx,42,sx+1,height-35,LeafArt.EDGE);g.text(minecraft.font,"EQUIPPED",sx+10,48,a,false);String[] labels={CAPES[LeafSettings.cape],LeafSettings.wings?"Wings / "+LeafSettings.THEMES[LeafSettings.wingTheme]:"Wings / off",LeafSettings.crown?"Crown / on":"Crown / off",LeafSettings.halo?"Halo / on":"Halo / off"};for(int i=0;i<labels.length;i++)g.text(minecraft.font,minecraft.font.plainSubstrByWidth(labels[i],width-sx-20),sx+10,66+i*15,LeafArt.WHITE,false);}
 LeafArt.centered(g,minecraft.font,"Drag to inspect",x,height-38,LeafArt.MUTED);LeafArt.rounded(g,14,height-28,65,17,LeafArt.CARD);g.text(minecraft.font,"< Back",23,height-23,LeafArt.WHITE,false);}
 @Override public boolean mouseClicked(MouseButtonEvent e,boolean d){if(e.buttonInfo().button()!=0)return false;if(e.x()<85&&e.y()>height-31){onClose();return true;}dragging=true;return true;}
 @Override public boolean mouseDragged(MouseButtonEvent e,double dx,double dy){if(!dragging)return false;angle+=dx*.04;return true;}
 @Override public boolean mouseReleased(MouseButtonEvent e){dragging=false;return true;}
 @Override public void onClose(){minecraft.gui.setScreen(parent);}
}