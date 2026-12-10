package com.abhix.leaf;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
public final class LeafLayoutScreen extends Screen {
 private final Screen parent;private int drag=-1,dx,dy;
 public LeafLayoutScreen(Screen parent){super(Component.literal("Leaf HUD editor"));this.parent=parent;}
 private int area(){return Math.max(0,height-25);}
 @Override public void extractRenderState(GuiGraphicsExtractor g,int mx,int my,float dt){LeafArt.backdrop(g,width,height);int a=LeafSettings.COLORS[LeafSettings.theme];for(int x=0;x<width;x+=16)g.fill(x,0,x+1,area(),0x1833aa88);for(int y=0;y<area();y+=16)g.fill(0,y,width,y+1,0x1833aa88);
  for(int i=0;i<LeafModuleStyle.COUNT;i++){if(!LeafHud.enabled(i))continue;int x=LeafHud.x(i,width,minecraft,true),y=LeafHud.y(i,area(),minecraft,true);LeafHud.render(i,g,minecraft,x,y,true);if(drag==i){g.fill(x,y,x+LeafHud.boxWidth(i,minecraft,true),y+1,a);}}
  g.fill(0,area(),width,height,0xff111d19);g.text(minecraft.font,"Drag modules / 4px snap",4,area()+8,0xffffffff,false);g.text(minecraft.font,"Reset",width-94,area()+8,a,false);g.text(minecraft.font,"Done",width-35,area()+8,a,false);
 }
 @Override public boolean mouseClicked(MouseButtonEvent e,boolean dbl){if(e.buttonInfo().button()!=0)return false;if(e.y()>=area()){if(e.x()>=width-45)onClose();else if(e.x()>=width-105){LeafSettings.resetLayout();LeafSettings.save();}return true;}
  for(int i=LeafModuleStyle.COUNT-1;i>=0;i--){if(!LeafHud.enabled(i))continue;int x=LeafHud.x(i,width,minecraft,true),y=LeafHud.y(i,area(),minecraft,true);if(e.x()>=x&&e.x()<x+LeafHud.boxWidth(i,minecraft,true)&&e.y()>=y&&e.y()<y+LeafHud.boxHeight(i,minecraft,true)){drag=i;dx=(int)e.x()-x;dy=(int)e.y()-y;return true;}}return false;}
 @Override public boolean mouseDragged(MouseButtonEvent e,double vx,double vy){if(drag<0)return false;LeafSettings.moduleX[drag]=Math.max(0,Math.min(width-LeafHud.boxWidth(drag,minecraft,true),Math.round(((float)e.x()-dx)/4)*4));LeafSettings.moduleY[drag]=Math.max(0,Math.min(area()-LeafHud.boxHeight(drag,minecraft,true),Math.round(((float)e.y()-dy)/4)*4));return true;}
 @Override public boolean mouseReleased(MouseButtonEvent e){if(drag<0)return false;drag=-1;LeafSettings.save();return true;}
 @Override public void onClose(){LeafSettings.save();minecraft.gui.setScreen(parent);}
}