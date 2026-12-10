package com.abhix.leaf;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Font;
public final class LeafArt {
 public static final int BG=0xff0b1015,PANEL=0xff141c24,CARD=0xff1b2630,EDGE=0xff2d3b46,WHITE=0xfff5f8fa,MUTED=0xffb2c1cb;
 private static final String[] LEAF={"000001111","000111111","001111110","011111100","011111000","001110000","011000000","110000000"},WINGS={"100000001","110000011","111000111","111101111","011111110","001111100","000101000"},CROWN={"100010001","110111011","111111111","011111110","011111110","011111110"};
 public static int accent(){return LeafSettings.COLORS[LeafSettings.theme];}
 public static int mix(int a,int b,float t){t=Math.max(0,Math.min(1,t));int v=0;for(int i=0;i<32;i+=8)v|=Math.round(((a>>>i)&255)*(1-t)+((b>>>i)&255)*t)<<i;return v;}
 public static void rounded(GuiGraphicsExtractor g,int x,int y,int w,int h,int c){if(w<6||h<6||LeafSettings.fastUi){if(w>0&&h>0)g.fill(x,y,x+w,y+h,c);return;}g.fill(x+2,y,x+w-2,y+h,c);g.fill(x,y+2,x+2,y+h-2,c);g.fill(x+w-2,y+2,x+w,y+h-2,c);}
 public static void panel(GuiGraphicsExtractor g,int x,int y,int w,int h,int c){rounded(g,x,y,w,h,EDGE);rounded(g,x+1,y+1,w-2,h-2,c);}
 public static void centered(GuiGraphicsExtractor g,Font f,String text,int cx,int y,int c){g.text(f,text,cx-f.width(text)/2,y,c,false);}
 public static void emblem(GuiGraphicsExtractor g,int x,int y,int s,int type,int color){String[] rows=switch(type){case 2->WINGS;case 3->CROWN;default->LEAF;};for(int j=0;j<rows.length;j++){String row=rows[j];int i=0;while(i<row.length()){if(row.charAt(i)=='0'){i++;continue;}int start=i;while(i<row.length()&&row.charAt(i)=='1')i++;g.fill(x+start*s,y+j*s,x+i*s,y+(j+1)*s,mix(color,0xff154333,j*.045f));}}}
 public static void backdrop(GuiGraphicsExtractor g,int w,int h){g.fillGradient(0,0,w,h,0xff14232c,BG);if(LeafSettings.fastUi)return;int a=accent();g.fillGradient(0,0,w,Math.max(1,h/2),mix(0xff14232c,a,.12f),0x0014232c);if(!LeafSettings.particles||LeafSettings.reducedMotion)return;double t=System.nanoTime()/1e9;for(int i=0;i<12;i++){int x=(int)((i*97+t*(3+i%3))%Math.max(1,w)),y=(int)((i*53+t*2)%Math.max(1,h));g.fill(x,y,x+1,y+1,(a&0xffffff)|0x45000000);}}
}