package extraspells.spell;

import com.binaris.wizardry.api.content.spell.properties.SpellProperties;
import com.binaris.wizardry.api.content.spell.SpellType;
import com.binaris.wizardry.api.content.spell.SpellAction;
import com.binaris.wizardry.api.content.spell.internal.CastContext;
import com.binaris.wizardry.content.spell.abstr.BuffSpell;
import com.binaris.wizardry.setup.registries.Elements;
import com.binaris.wizardry.setup.registries.SpellTiers;
import extraspells.effect.ModEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;

/**
 * 吸血术（忠实复刻原版）：把自己变成吸血鬼 2 分钟——
 * 夜晚获得「汲取」（攻击回血）+ 速度；白天暴露在阳光下会着火！
 */
public class Vampirism extends BuffSpell {

    public Vampirism() {
        super(0.6f, 0.1f, 0.4f); // 原版粒子颜色
    }

    @Override
    protected boolean applyEffects(CastContext context, LivingEntity target) {
        // 原版 vampirism.json：吸血鬼状态 400t(20 秒)
        target.addEffect(new MobEffectInstance(ModEffects.VAMPIRISM.get(), 400, 0));
        return true;
    }

    @Override
    public boolean isInstantCast() {
        return true;
    }

    @Override
    protected SpellProperties properties() {
        return SpellProperties.builder()
                .assignBaseProperties(SpellTiers.ADVANCED, Elements.NECROMANCY, SpellType.UTILITY, SpellAction.POINT, 125, 0, 240)
                .build();
    }
}
