package com.abhix.leaf;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
/** Stylized rotating cosmetic preview, usable before a world is loaded. */
public final class LeafWardrobeScreen extends Screen {
 private final Screen parent;private double angle=0;private boolean dragging;
 public LeafWardrobeScreen(Screen parent){super(Component.literal("Leaf Wardrobe"));this.parent=parent;}
 private int cx(){return width/2;}private int cy(){return height/2-8;}
 private void block(GuiGraphicsExtractor g,int x,int y,int w,int h,int c){g.fill(x,y,x+w,y+h,c);g.fill(x+w-3,y+2,x+w,y+h,LeafArt.mix(c,0xff10161a,.35f));g.fill(x,y,x+w,y+2,LeafArt.mix(c,0xffffffff,.22f));}
 @Override public void extractRenderState(GuiGraphicsExtractor g,int mx,int my,float dt){LeafArt.backdrop(g,width,height);int x=cx(),y=cy(),a=LeafSettings.COLORS[LeafSettings.theme];LeafArt.panel(g,8,8,width-16,height-16,0xd9142027);g.text(minecraft.font,"WARDROBE  /  LOCAL COSMETICS",16,16,a,false);double theta=angle+(LeafSettings.reducedMotion?0:Math.sin(System.nanoTime()/2e9)*.25);int face=Math.max(6,(int)(24*Math.abs(Math.cos(theta))));int body=Math.max(6,(int)(23*Math.abs(Math.cos(theta))));if(LeafSettings.cape>0)block(g,x-body/2-3,y-10,body+6,46,LeafSettings.COLORS[LeafSettings.cape-1]);if(LeafSettings.wings){int wing=LeafSettings.COLORS[LeafSettings.wingTheme];for(int i=0;i<9;i++){int w=5;block(g,x-body/2-5-i*w,y-15+i*2,w,Math.max(5,32-i*3),wing);block(g,x+body/2+i*w,y-15+i*2,w,Math.max(5,32-i*3),wing);}}block(g,x-body/2,y-10,body,30,0xff2a766c);block(g,x-face/2,y-36,face,24,0xffc49a76);block(g,x-body/2,y+21,body/2-1,25,0xff384859);block(g,x+1,y+21,body/2-1,25,0xff384859);if(LeafSettings.crown){int c=LeafSettings.COLORS[LeafSettings.crownTheme];block(g,x-face/2-2,y-40,face+4,5,c);for(int i=0;i<3;i++)block(g,x-face/2+i*face/3,y-44,3,5,c);}if(LeafSettings.halo){int c=LeafSettings.COLORS[LeafSettings.haloTheme];g.fill(x-16,y-51,x+16,y-48,c);g.fill(x-16,y-48,x-13,y-44,c);g.fill(x+13,y-48,x+16,y-44,c);g.fill(x-13,y-46,x+13,y-44,c);}g.text(minecraft.font,"Drag to rotate stylized preview",Math.max(12,x-80),height-36,0xffb9c7ca,false);g.text(minecraft.font,"Back",16,height-20,a,false);}
 @Override public boolean mouseClicked(MouseButtonEvent e,boolean d){if(e.buttonInfo().button()!=0)return false;if(e.y()>height-28){onClose();return true;}dragging=true;return true;}
 @Override public boolean mouseDragged(MouseButtonEvent e,double dx,double dy){if(!dragging)return false;angle+=dx*.04;return true;}
 @Override public boolean mouseReleased(MouseButtonEvent e){dragging=false;return true;}
 @Override public void onClose(){minecraft.gui.setScreen(parent);}
}