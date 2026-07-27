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
 * 坚实核心（忠实复刻原版 solid_core.json + PotionSolidCore）：
 * 免疫击退（属性），并附带缓慢。原版仅有击退抗性，无爆炸减伤。
 * 数值：apprentice/earth/defence，cost=50，cd=800，坚实核心 300t/0 + 缓慢 300t/0。
 */
public class SolidCore extends BuffSpell {

    public SolidCore() {
        super(0.5f, 0.5f, 0.55f);
    }

    @Override
    protected boolean applyEffects(CastContext context, LivingEntity target) {
        target.addEffect(new MobEffectInstance(ModEffects.SOLID_CORE.get(), 300, 0));
        // 用户定制（2026-07-26）：缓慢降一级（原为缓慢 I，降一级即不再附带缓慢）
        return true;
    }

    @Override
    public boolean isInstantCast() {
        return true;
    }

    @Override
    protected SpellProperties properties() {
        return SpellProperties.builder()
                .assignBaseProperties(SpellTiers.APPRENTICE, Elements.EARTH, SpellType.DEFENCE, SpellAction.POINT, 50, 0, 40)
                .build();
    }
}
