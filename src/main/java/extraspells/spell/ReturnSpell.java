package extraspells.spell;

import com.binaris.wizardry.api.content.spell.Spell;
import com.binaris.wizardry.api.content.spell.properties.SpellProperties;
import com.binaris.wizardry.api.content.spell.SpellType;
import com.binaris.wizardry.api.content.spell.SpellAction;
import com.binaris.wizardry.api.content.spell.internal.PlayerCastContext;
import com.binaris.wizardry.setup.registries.Elements;
import com.binaris.wizardry.setup.registries.SpellTiers;
import extraspells.effect.ModEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/**
 * 回归（忠实复刻原版 return.json + PotionCore TeleportSpawn 药水机制）：
 * 获得「回归」效果，15 秒(300t)倒计时结束时传送回床（没有床则回世界出生点）。
 * ——和原版一样是"延迟传送"，不是瞬移。数值：advanced/sorcery/utility，cost=100，cd=6000。
 */
public class ReturnSpell extends Spell {

    public ReturnSpell() {
        super();
    }

    @Override
    public boolean cast(PlayerCastContext context) {
        Level level = context.world();
        if (level.isClientSide()) {
            return true;
        }
        Player player = context.caster();
        player.addEffect(new MobEffectInstance(ModEffects.RETURNING.get(), 300, 0));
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
