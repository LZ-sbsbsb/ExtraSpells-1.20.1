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
 * 和平主义（忠实复刻原版 ExtraAlchemy Pacifism）：
 * 「和平主义」——持续期间怪物不会主动攻击你。
 */
public class Pacifism extends BuffSpell {

    public Pacifism() {
        super(1.0f, 0.98f, 0.8f);
    }

    @Override
    protected boolean applyEffects(CastContext context, LivingEntity target) {
        // 原版 pacifism.json：和平主义 600t(30 秒)
        target.addEffect(new MobEffectInstance(ModEffects.PACIFISM.get(), 600, 0));
        return true;
    }

    @Override
    public boolean isInstantCast() {
        return true;
    }

    @Override
    protected SpellProperties properties() {
        return SpellProperties.builder()
                .assignBaseProperties(SpellTiers.APPRENTICE, Elements.SORCERY, SpellType.UTILITY, SpellAction.POINT, 50, 0, 300)
                .build();
    }
}
