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
 * 光合作用（忠实复刻原版 ExtraAlchemy Photosynthesis）：
 * 获得「光合作用」效果——白天站在阳光下持续回血。
 */
public class Photosynthesis extends BuffSpell {

    public Photosynthesis() {
        super(0.5f, 0.75f, 0.25f);
    }

    @Override
    protected boolean applyEffects(CastContext context, LivingEntity target) {
        // 原版 photosynthesis.json：光合作用 600t(30 秒)
        target.addEffect(new MobEffectInstance(ModEffects.PHOTOSYNTHESIS.get(), 600, 0));
        return true;
    }

    @Override
    public boolean isInstantCast() {
        return true;
    }

    @Override
    protected SpellProperties properties() {
        return SpellProperties.builder()
                .assignBaseProperties(SpellTiers.ADVANCED, Elements.SORCERY, SpellType.UTILITY, SpellAction.POINT, 100, 0, 300)
                .build();
    }
}
