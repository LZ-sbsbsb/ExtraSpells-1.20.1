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
 * 魔法攻势（忠实复刻原版 PotionCore MagicFocus + Vulnerable）：
 * 「法术专注」——你的魔法伤害大幅提升；
 * 代价是「易伤」——你受到的所有伤害也会提升。
 */
public class MagicalOffence extends BuffSpell {

    public MagicalOffence() {
        super(0.6f, 0.2f, 0.8f);
    }

    @Override
    protected boolean applyEffects(CastContext context, LivingEntity target) {
        // 用户定制（2026-07-26）：法术专注 300t/I + 易伤 300t/I（各 15 秒）
        target.addEffect(new MobEffectInstance(ModEffects.MAGIC_FOCUS.get(), 300, 0));
        target.addEffect(new MobEffectInstance(ModEffects.VULNERABLE.get(), 300, 0));
        return true;
    }

    @Override
    public boolean isInstantCast() {
        return true;
    }

    @Override
    protected SpellProperties properties() {
        return SpellProperties.builder()
                .assignBaseProperties(SpellTiers.MASTER, Elements.SORCERY, SpellType.ATTACK, SpellAction.POINT, 100, 0, 40)
                .build();
    }
}
