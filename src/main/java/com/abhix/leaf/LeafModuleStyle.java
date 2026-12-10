package com.abhix.leaf;
import java.util.Properties;
public final class LeafModuleStyle {
 public static final int COUNT=24;
 public static final int[] COLORS={0xff42e5a1,0xff79baff,0xffd5a3ff,0xffffc477,0xffffffff,0xffff8c8c,0xff91a4b7};
 public static final String[] COLOR_NAMES={"Emerald","Glacier","Amethyst","Amber","White","Coral","Slate"};
 public static final boolean[] extra=new boolean[COUNT], background=new boolean[COUNT], border=new boolean[COUNT], shadow=new boolean[COUNT], label=new boolean[COUNT];
 public static final int[] opacity=new int[COUNT],accent=new int[COUNT],text=new int[COUNT],padding=new int[COUNT],refresh=new int[COUNT],format=new int[COUNT];
 public static void reset(int i){extra[i]=false;background[i]=true;border[i]=true;shadow[i]=false;label[i]=true;opacity[i]=85;accent[i]=0;text[i]=4;padding[i]=5;refresh[i]=2;format[i]=0;}
 public static void reset(){for(int i=0;i<COUNT;i++)reset(i);}
 private static int n(Properties p,String k,int d,int lo,int hi){try{return Math.max(lo,Math.min(hi,Integer.parseInt(p.getProperty(k,""+d))));}catch(NumberFormatException ex){return d;}}
 private static boolean b(Properties p,String k,boolean d){return Boolean.parseBoolean(p.getProperty(k,""+d));}
 public static void load(Properties p){for(int i=0;i<COUNT;i++){String k="module."+i+".";extra[i]=b(p,k+"enabled",false);background[i]=b(p,k+"background",true);border[i]=b(p,k+"border",true);shadow[i]=b(p,k+"shadow",false);label[i]=b(p,k+"label",true);opacity[i]=n(p,k+"opacity",LeafSettings.opacity,0,100);accent[i]=n(p,k+"accent",0,0,6);text[i]=n(p,k+"text",4,0,6);padding[i]=n(p,k+"padding",5,2,12);refresh[i]=n(p,k+"refresh",2,1,20);format[i]=n(p,k+"format",0,0,1);}}
 public static void save(Properties p){for(int i=0;i<COUNT;i++){String k="module."+i+".";p.setProperty(k+"enabled",""+extra[i]);p.setProperty(k+"background",""+background[i]);p.setProperty(k+"border",""+border[i]);p.setProperty(k+"shadow",""+shadow[i]);p.setProperty(k+"label",""+label[i]);p.setProperty(k+"opacity",""+opacity[i]);p.setProperty(k+"accent",""+accent[i]);p.setProperty(k+"text",""+text[i]);p.setProperty(k+"padding",""+padding[i]);p.setProperty(k+"refresh",""+refresh[i]);p.setProperty(k+"format",""+format[i]);}}
 public static int accent(int i){return COLORS[accent[i]];}
 public static int text(int i){return COLORS[text[i]];}
 public static int bg(int i){return (opacity[i]*255/100<<24)|0x14212a;}
}