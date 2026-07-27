package extraspells.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

/**
 * 通用效果类：本身不做逐 tick 逻辑，具体行为由事件处理器(EffectEvents)实现。
 * 因为 MobEffect 的构造器是 protected，必须有子类才能实例化。
 */
public class SimpleEffect extends MobEffect {

    public SimpleEffect(MobEffectCategory category, int color) {
        super(category, color);
    }
}
