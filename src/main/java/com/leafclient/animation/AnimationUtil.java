package com.leafclient.animation;
public final class AnimationUtil { public static float easeOutCubic(float t){float p=1f-Math.max(0f,Math.min(1f,t));return 1f-p*p*p;} }
