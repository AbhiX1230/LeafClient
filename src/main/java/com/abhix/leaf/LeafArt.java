package com.abhix.leaf;
import net.minecraft.client.gui.GuiGraphicsExtractor;
public final class LeafArt {
 private static final String[] LEAF={"000001111","000111111","001111110","011111100","011111000","001110000","011000000","110000000"},WINGS={"100000001","110000011","111000111","111101111","011111110","001111100","000101000"},CROWN={"100010001","110111011","111111111","011111110","011111110","011111110"};
 public static void emblem(GuiGraphicsExtractor g,int x,int y,int s,int type,int color){
 String[] rows=switch(type){case 2->WINGS;case 3->CROWN;default->LEAF;};case 3->new String[]{"100010001","110111011","111111111","011111110","011111110","011111110"};default->new String[]{"000001111","000111111","001111110","011111100","011111000","001110000","011000000","110000000"};};
 for(int j=0;j<rows.length;j++)for(int i=0;i<rows[j].length();i++)if(rows[j].charAt(i)=='1'){int xx=x+i*s,yy=y+j*s;g.fill(xx,yy,xx+s,yy+s,color);if(s>=4){g.fill(xx,yy,xx+s,yy+1,0x66ffffff);g.fill(xx,yy+s-1,xx+s,yy+s,0x55000000);}}
 }
 public static void backdrop(GuiGraphicsExtractor g,int w,int h){g.fillGradient(0,0,w,h,0xff0b211b,0xff101318);long t=System.currentTimeMillis();for(int i=0;i<(LeafSettings.particles?32:0);i++){int x=(int)((i*97L+t/80)%Math.max(1,w));int y=(int)((i*53L+t/110)%Math.max(1,h));g.fill(x,y,x+2,y+2,0x5542e5a1);}}
}