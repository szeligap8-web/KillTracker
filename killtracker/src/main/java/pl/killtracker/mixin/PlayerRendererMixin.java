package pl.killtracker.mixin;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.killtracker.Tracker;
@Mixin(PlayerEntityRenderer.class)
public class PlayerRendererMixin {
 @Inject(method="renderLabelIfPresent(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",at=@At("TAIL"))
 private void tracker$label(PlayerEntityRenderState state, MatrixStack matrices, OrderedRenderCommandQueue queue, CameraRenderState camera, CallbackInfo ci){
  if(!Tracker.enabled||state.playerName==null||state.nameLabelPos==null||state.invisible) return;
  String time=Tracker.remaining(state.playerName.getString());if(time==null)return;
  queue.submitLabel(matrices,state.nameLabelPos.add(0,0.65,0),0,Text.literal(time).styled(s->s.withColor(0xff5555)),false,0xF000F0,state.squaredDistanceToCamera,camera);
 }
}
