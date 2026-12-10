package com.abhix.leaf;
import java.nio.file.*;import java.util.Properties;import net.fabricmc.loader.api.FabricLoader;
public final class LeafSettings {
 public static boolean sprint=false,fps=true,coords=true,keys=true,cps=true,crosshair=false;
 public static int theme=0, cosmetic=0, hudX=8,hudY=8;
 public static final int[] COLORS={0xff42e5a1,0xff79baff,0xffd5a3ff,0xffffc477};
 public static final String[] THEMES={"Emerald","Glacier","Amethyst","Amber"}, COSMETICS={"None","Leaf","Wings","Crown"};
 private static final Path FILE=FabricLoader.getInstance().getConfigDir().resolve("leafclient.properties");
 private static int num(Properties p,String k,int d,int max){try{return Math.max(0,Math.min(max,Integer.parseInt(p.getProperty(k,""+d))));}catch(NumberFormatException e){return d;}}
 public static void load(){Properties p=new Properties();try(var in=Files.newInputStream(FILE)){p.load(in);}catch(java.io.IOException ignored){}
 sprint=Boolean.parseBoolean(p.getProperty("sprint","false"));fps=Boolean.parseBoolean(p.getProperty("fps","true"));coords=Boolean.parseBoolean(p.getProperty("coords","true"));keys=Boolean.parseBoolean(p.getProperty("keys","true"));cps=Boolean.parseBoolean(p.getProperty("cps","true"));crosshair=Boolean.parseBoolean(p.getProperty("crosshair","false"));theme=num(p,"theme",0,3);cosmetic=num(p,"cosmetic",0,3);hudX=num(p,"hudX",8,2000);hudY=num(p,"hudY",8,2000);}
 public static void save(){Properties p=new Properties();p.setProperty("sprint",""+sprint);p.setProperty("fps",""+fps);p.setProperty("coords",""+coords);p.setProperty("keys",""+keys);p.setProperty("cps",""+cps);p.setProperty("crosshair",""+crosshair);p.setProperty("theme",""+theme);p.setProperty("cosmetic",""+cosmetic);p.setProperty("hudX",""+hudX);p.setProperty("hudY",""+hudY);try{Files.createDirectories(FILE.getParent());try(var out=Files.newOutputStream(FILE)){p.store(out,"Leaf Client");}}catch(java.io.IOException e){System.err.println(e);}}
}