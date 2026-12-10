package com.abhix.leaf;
import java.nio.file.*;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;
public final class LeafSettings {
 public static boolean sprint=false;
 private static final Path FILE=FabricLoader.getInstance().getConfigDir().resolve("leafclient.properties");
 public static void load(){ Properties p=new Properties(); try(var in=Files.newInputStream(FILE)){p.load(in); sprint=Boolean.parseBoolean(p.getProperty("sprint","false"));}catch(java.io.IOException ignored){} }
 public static void save(){ Properties p=new Properties();p.setProperty("sprint",Boolean.toString(sprint));try{Files.createDirectories(FILE.getParent());try(var out=Files.newOutputStream(FILE)){p.store(out,"Leaf Client");}}catch(java.io.IOException e){System.err.println("Leaf settings: "+e);}}
}
