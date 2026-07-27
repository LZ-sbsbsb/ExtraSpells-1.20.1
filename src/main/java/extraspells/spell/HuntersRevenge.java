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
 * 猎人复仇（忠实复刻原版 PotionCore Archery）：
 * 获得「弓术」——远程（箭矢等弹射物）伤害大幅提升。
 */
public class HuntersRevenge extends BuffSpell {

    public HuntersRevenge() {
        super(0.3f, 0.8f, 0.3f);
    }

    @Override
    protected boolean applyEffects(CastContext context, LivingEntity target) {
        // 用户定制（2026-07-26）：弓术 II（amp=1），360t
        target.addEffect(new MobEffectInstance(ModEffects.ARCHERY.get(), 360, 1));
        return true;
    }

    @Override
    public boolean isInstantCast() {
        return true;
    }

    @Override
    protected SpellProperties properties() {
        return SpellProperties.builder()
                .assignBaseProperties(SpellTiers.ADVANCED, Elements.EARTH, SpellType.UTILITY, SpellAction.POINT, 75, 0, 60)
                .build();
    }
}
