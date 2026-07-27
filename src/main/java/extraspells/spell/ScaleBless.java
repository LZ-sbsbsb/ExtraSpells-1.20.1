package extraspells.spell;

import com.binaris.wizardry.api.content.spell.properties.SpellProperties;
import com.binaris.wizardry.api.content.spell.SpellType;
import com.binaris.wizardry.api.content.spell.SpellAction;
import com.binaris.wizardry.api.content.spell.internal.CastContext;
import com.binaris.wizardry.content.spell.abstr.BuffSpell;
import com.binaris.wizardry.setup.registries.Elements;
import com.binaris.wizardry.setup.registries.SpellTiers;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

/**
 * 鳞甲祝福（忠实复刻原版：防火 + 抗性提升 + 力量）。
 */
public class ScaleBless extends BuffSpell {

    public ScaleBless() {
        super(1.0f, 0.1f, 0.05f); // 原版粒子颜色
    }

    @Override
    protected boolean applyEffects(CastContext context, LivingEntity target) {
        // 原版 scale_bless.json：力量 II(str=1) + 抗性 I(str=0) + 防火 I(str=0)，各 1200t
        target.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1200, 1));
        target.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1200, 0));
        target.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1200, 0));
        return true;
    }

    @Override
    public boolean isInstantCast() {
        return true;
    }

    @Override
    protected SpellProperties properties() {
        return SpellProperties.builder()
                .assignBaseProperties(SpellTiers.MASTER, Elements.SORCERY, SpellType.UTILITY, SpellAction.POINT, 200, 0, 300)
                .build();
    }
}
