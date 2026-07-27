package extraspells.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

/**
 * 吸血鬼状态（复刻原版 PotionVampirism 字节码逻辑）：
 * - 夜晚（12517~23450）：获得「汲取」+ 速度。
 * - 白天且暴露在阳光下：着火！
 */
public class VampirismEffect extends MobEffect {

    public VampirismEffect() {
        super(MobEffectCategory.NEUTRAL, 0x8B0000);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        if (entity.level().isClientSide()) return;
        long t = entity.level().getDayTime() % 24000L;
        boolean night = t >= 12517L && t <= 23450L;
        if (night) {
            // 夜晚：固定给「汲取 II」+「速度 II」各 40tick（原版 PotionVampirism 逐 tick 续期，与吸血鬼等级无关）
            entity.addEffect(new MobEffectInstance(ModEffects.LEECHING.get(), 40, 1));
            entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1));
        } else {
            // 白天露天：着火 2 秒（原版 setFire(2)）
            if (entity.level().canSeeSky(entity.blockPosition().above())) {
                entity.setSecondsOnFire(2);
            }
        }
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true; // 原版 func_76397_a 恒为 true —— 每 tick 判定
    }
}
