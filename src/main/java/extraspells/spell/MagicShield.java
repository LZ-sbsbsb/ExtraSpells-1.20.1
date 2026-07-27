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
 * 魔法护盾（忠实复刻原版 magic_shield.json + SpellMagicShield 字节码）：
 * 原版为蓄力咒语（AbstractSpellChargable tickLimit=60），蓄满 3 秒后给自身
 * 「魔法护盾 III」300t —— 魔法伤害减免 48%（4×3/25）。
 * 数值：apprentice/sorcery/defence，cost=30，cd=900，chargeup=60。
 */
public class MagicShield extends BuffSpell {

    public MagicShield() {
        super(0.25f, 0.4f, 0.9f);
    }

    @Override
    protected boolean applyEffects(CastContext context, LivingEntity target) {
        // 原版蓄满后施「魔法护盾 III」(amplifier=2) 300t
        target.addEffect(new MobEffectInstance(ModEffects.MAGIC_SHIELD.get(), 300, 2));
        return true;
    }

    @Override
    public boolean isInstantCast() {
        return false; // 蓄力咒语，非瞬发
    }

    @Override
    protected SpellProperties properties() {
        return SpellProperties.builder()
                .assignBaseProperties(SpellTiers.APPRENTICE, Elements.SORCERY, SpellType.DEFENCE, SpellAction.POINT, 30, 60, 45)
                .build();
    }
}
