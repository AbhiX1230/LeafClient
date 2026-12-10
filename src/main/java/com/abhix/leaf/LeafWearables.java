package com.abhix.leaf;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

public final class LeafWearables extends RenderLayer<AvatarRenderState,PlayerModel> {
 private final ModelPart left,right,crown,halo;
 private static final Identifier[] TEXTURES=new Identifier[4];
 static {for(int i=0;i<4;i++)TEXTURES[i]=Identifier.fromNamespaceAndPath("leafclient","textures/capes/cape_"+(i+1)+".png");}
 public static void register(){LivingEntityRenderLayerRegistrationCallback.EVENT.register((type,renderer,helper,context)->{if(renderer instanceof AvatarRenderer<?> avatar)helper.register(new LeafWearables(avatar));});}
 private static CubeListBuilder wing(boolean mirror){
  CubeListBuilder c=CubeListBuilder.create();
  for(int i=0;i<7;i++){
   int x=mirror?-2-i*2:i*2;
   c.texOffs(0,0).addBox(x,-4+i*.6f,0,2,10-i*.7f,1);
   c.texOffs(0,0).addBox(x,-5+i*.6f,0,2,1,2);
  }
  return c;
 }
 private LeafWearables(AvatarRenderer<?> renderer){super(renderer);
  MeshDefinition m=new MeshDefinition();PartDefinition root=m.getRoot();
  root.addOrReplaceChild("left",wing(false),PartPose.ZERO);root.addOrReplaceChild("right",wing(true),PartPose.ZERO);
  CubeListBuilder c=CubeListBuilder.create().texOffs(0,0).addBox(-5,-10,-5,10,2,1).texOffs(0,0).addBox(-5,-10,4,10,2,1).texOffs(0,0).addBox(-5,-10,-4,1,2,8).texOffs(0,0).addBox(4,-10,-4,1,2,8);
  for(int x=-4;x<=4;x+=4){c.texOffs(0,0).addBox(x-1,-13,-5,2,3,1);c.texOffs(0,0).addBox(x-1,-13,4,2,3,1);}
  root.addOrReplaceChild("crown",c,PartPose.ZERO);
  CubeListBuilder h=CubeListBuilder.create().texOffs(0,0).addBox(-5,-13,-5,10,1,1).texOffs(0,0).addBox(-5,-13,4,10,1,1).texOffs(0,0).addBox(-5,-13,-4,1,1,8).texOffs(0,0).addBox(4,-13,-4,1,1,8);
  root.addOrReplaceChild("halo",h,PartPose.ZERO);ModelPart baked=LayerDefinition.create(m,64,32).bakeRoot();
  left=baked.getChild("left");right=baked.getChild("right");crown=baked.getChild("crown");halo=baked.getChild("halo");
 }
 @Override public void submit(PoseStack pose,SubmitNodeCollector out,int light,AvatarRenderState state,float yaw,float pitch){
  var local=Minecraft.getInstance().player;
  boolean wings=LeafSettings.wings, crownOn=LeafSettings.crown, haloOn=LeafSettings.halo;
  if(local==null||state.id!=local.getId()||state.isSpectator||(!wings&&!crownOn&&!haloOn))return;
  var material=RenderTypes.entityCutout(TEXTURES[LeafSettings.cosmeticTheme]);
  if(wings){
   float flap=(float)(Math.sin(System.nanoTime()/350000000.0)*14);
   pose.pushPose();getParentModel().body.translateAndRotate(pose);pose.translate(0,0.12,0.15);
   pose.pushPose();pose.mulPose(Axis.YP.rotationDegrees(25+flap));out.submitModelPart(left,pose,material,light,OverlayTexture.NO_OVERLAY,null);pose.popPose();
   pose.pushPose();pose.mulPose(Axis.YP.rotationDegrees(-25-flap));out.submitModelPart(right,pose,material,light,OverlayTexture.NO_OVERLAY,null);pose.popPose();pose.popPose();
  }if(crownOn||haloOn){pose.pushPose();getParentModel().head.translateAndRotate(pose);if(crownOn)out.submitModelPart(crown,pose,material,light,OverlayTexture.NO_OVERLAY,null);if(haloOn){pose.translate(0,-0.12,0);out.submitModelPart(halo,pose,material,light,OverlayTexture.NO_OVERLAY,null);}pose.popPose();}
 }
}