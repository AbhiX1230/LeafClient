package com.abhix.leaf.mixin;
import com.abhix.leaf.LeafSettings;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.ClientAsset;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerSkin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
@Mixin(AbstractClientPlayer.class)
public class CapeMixin {
 private static final ClientAsset.ResourceTexture[] LEAF_CAPES=new ClientAsset.ResourceTexture[5];
 static {for(int i=1;i<5;i++){Identifier id=Identifier.fromNamespaceAndPath("leafclient","textures/capes/cape_"+i+".png");LEAF_CAPES[i]=new ClientAsset.ResourceTexture(id,id);}}
 @Inject(method="getSkin",at=@At("RETURN"),cancellable=true,require=0)
 private void leaf$cape(CallbackInfoReturnable<PlayerSkin> cir){
  if((Object)this!=Minecraft.getInstance().player||LeafSettings.cape==0)return;
  PlayerSkin s=cir.getReturnValue();if(s==null)return;
  cir.setReturnValue(new PlayerSkin(s.body(),LEAF_CAPES[LeafSettings.cape],s.elytra(),s.model(),s.secure()));
 }
}