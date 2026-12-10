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
 private static final Identifier[] TEXTURES=new Identifier[4], FEATHERS=new Identifier[4];
 static {for(int i=0;i<4;i++){TEXTURES[i]=Identifier.fromNamespaceAndPath("leafclient","textures/cosmetics/metal_"+(i+1)+".png");FEATHERS[i]=Identifier.fromNamespaceAndPath("leafclient","textures/cosmetics/wing_"+(i+1)+".png");}}
 public static void register(){LivingEntityRenderLayerRegistrationCallback.EVENT.register((type,renderer,helper,context)->{if(renderer instanceof AvatarRenderer<?> avatar)helper.register(new LeafWearables(avatar));});}
 private static CubeListBuilder wing(boolean mirror){
  CubeListBuilder c=CubeListBuilder.create();
  for(int i=0;i<8;i++){
   int x=mirror?-3-i*2:i*2;
   c.texOffs((i%4)*12,0).addBox(x,-7+i*.7f,0,3,13-i*.85f,1);
   c.texOffs((i%4)*12,16).addBox(x,-8+i*.7f,0,3,2,2);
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
  if(LeafSettings.hideArmor){if(!local.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST).isEmpty())wings=false;if(!local.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD).isEmpty())crownOn=false;}
  var material=RenderTypes.entityCutout(FEATHERS[LeafSettings.wingTheme]);
  if(wings){
   float flap=LeafSettings.fastUi||LeafSettings.reducedMotion||LeafSettings.animationSpeed==0?0:(float)(Math.sin(System.nanoTime()/1e9*(LeafSettings.animationSpeed+1))*12);
   pose.pushPose();getParentModel().body.translateAndRotate(pose);pose.translate(0,0.12,0.22);
   pose.pushPose();pose.mulPose(Axis.YP.rotationDegrees(25+flap));out.submitModelPart(left,pose,material,light,OverlayTexture.NO_OVERLAY,null);pose.popPose();
   pose.pushPose();pose.mulPose(Axis.YP.rotationDegrees(-25-flap));out.submitModelPart(right,pose,material,light,OverlayTexture.NO_OVERLAY,null);pose.popPose();pose.popPose();
  }if(crownOn||haloOn){pose.pushPose();getParentModel().head.translateAndRotate(pose);if(crownOn)out.submitModelPart(crown,pose,RenderTypes.entityCutout(TEXTURES[LeafSettings.crownTheme]),light,OverlayTexture.NO_OVERLAY,null);if(haloOn){pose.translate(0,-0.12,0);out.submitModelPart(halo,pose,RenderTypes.entityCutout(TEXTURES[LeafSettings.haloTheme]),light,OverlayTexture.NO_OVERLAY,null);}pose.popPose();}
 }
}