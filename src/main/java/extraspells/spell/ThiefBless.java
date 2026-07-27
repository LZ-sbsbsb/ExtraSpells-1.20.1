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
 * 盗贼祝福（忠实复刻原版：速度 + 夜视 + 力量）。
 */
public class ThiefBless extends BuffSpell {

    public ThiefBless() {
        super(0.1f, 0.4f, 0.6f); // 原版粒子颜色
    }

    @Override
    protected boolean applyEffects(CastContext context, LivingEntity target) {
        // 原版 thief_bless.json：速度 IV(str=3) + 夜视 I(str=0) + 力量 II(str=1)，各 1200t
        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 3));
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
