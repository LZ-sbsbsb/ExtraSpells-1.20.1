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
 * 部落祝福（忠实复刻原版：跳跃提升 + 夜视 + 力量）。
 */
public class TribalBless extends BuffSpell {

    public TribalBless() {
        super(0.1f, 0.1f, 0.3f); // 原版粒子颜色
    }

    @Override
    protected boolean applyEffects(CastContext context, LivingEntity target) {
        // 原版 tribal_bless.json：跳跃 III(str=2) + 夜视 I(str=0) + 力量 II(str=1)，各 1200t
        target.addEffect(new MobEffectInstance(MobEffects.JUMP, 1200, 2));
        target.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 1200, 0));
        target.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1200, 1));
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
