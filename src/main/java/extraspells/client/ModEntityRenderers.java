package extraspells.client;

import com.binaris.wizardry.client.renderer.entity.MagicArrowRenderer;
import extraspells.entity.ModEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * 客户端渲染注册：两个自定义弹射物直接复用巫术学 redux 的通用
 * MagicArrowRenderer（贴图由实体 getTexture() 提供）。
 */
@Mod.EventBusSubscriber(modid = "extraspells", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEntityRenderers {

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.CHARGABLE_STRIKE.get(), MagicArrowRenderer::new);
        event.registerEntityRenderer(ModEntities.ARMOR_PIERCING_MISSILE.get(), MagicArrowRenderer::new);
    }
}
