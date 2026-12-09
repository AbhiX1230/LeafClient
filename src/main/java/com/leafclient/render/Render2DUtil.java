package com.leafclient.render;
import net.minecraft.client.gui.GuiGraphics;
public final class Render2DUtil {
 public static void roundedRect(GuiGraphics g,int x,int y,int w,int h,int r,int c){
 if(w<=0||h<=0)return; r=Math.max(0,Math.min(r,Math.min(w,h)/2));
 for(int i=0;i<h;i++){double d=i<r?r-i-0.5:i>=h-r?i-(h-r)+0.5:0;int inset=(int)Math.ceil(r-Math.sqrt(Math.max(0,r*r-d*d)));g.fill(x+inset,y+i,x+w-inset,y+i+1,c);}
 }
 public static void leafMark(GuiGraphics g,int x,int y,int s,int c){
 for(int i=0;i<s;i++){float t=(i+0.5f)/s;int half=Math.max(1,Math.round((float)Math.sin(Math.PI*t)*s*0.18f));int center=x+s/2+Math.round((0.5f-t)*s*0.30f);g.fill(center-half,y+i,center+half+1,y+i+1,c);}
 }
}