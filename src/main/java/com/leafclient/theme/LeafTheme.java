package com.leafclient.theme;
public final class LeafTheme {
 public static final int PANEL=0xEE131B16,TEXT=0xFFF0F7F2,MUTED=0xFF94A89B,BORDER=0xFF345441;
 private static final int[] ACCENTS={0xFF2ECC71,0xFF4ADE80,0xFF53B7E8,0xFFE2B85C};
 private static final String[] NAMES={"Leaf green","Emerald","Sky blue","Warm gold"};
 private static int selected; private static boolean particles=true,motion=true; private static float speed=1f;
 public static int accent(){return ACCENTS[selected];}
 public static String accentName(){return NAMES[selected];}
 public static void nextAccent(){selected=(selected+1)%ACCENTS.length;}
 public static boolean particles(){return particles;}
 public static void toggleParticles(){particles=!particles;}
 public static boolean motion(){return motion;}
 public static void toggleMotion(){motion=!motion;}
 public static float speed(){return speed;}
 public static void nextSpeed(){speed=speed>=2f?0.5f:speed+0.5f;}
}