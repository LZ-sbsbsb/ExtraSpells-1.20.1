package extraspells.spell;

import com.binaris.wizardry.api.content.spell.Spell;
import com.binaris.wizardry.api.content.spell.properties.SpellProperties;
import com.binaris.wizardry.api.content.spell.SpellType;
import com.binaris.wizardry.api.content.spell.SpellAction;
import com.binaris.wizardry.api.content.spell.internal.PlayerCastContext;
import com.binaris.wizardry.setup.registries.Elements;
import com.binaris.wizardry.setup.registries.SpellTiers;
import net.minecraft.world.entity.player.Player;

/**
 * 超级跳跃（忠实复刻原版 super_jump.json + SpellSuperJump 字节码 motionY += 3.0）：
 * 施法瞬间把你猛地弹上高空！原版无缓降、无摔落保护。
 * 数值：apprentice/lightning/utility，cost=50，cd=1200。
 */
public class SuperJump extends Spell {

    public SuperJump() {
        super();
    }

    @Override
    public boolean cast(PlayerCastContext context) {
        Player player = context.caster();
        // 用户定制（2026-07-26）：竖直初速 +2.0（原为 3.0），无任何摔落保护
        player.setDeltaMovement(player.getDeltaMovement().add(0, 2.0, 0));
        player.hurtMarked = true; // 强制同步速度到客户端
        return true;
    }

    @Override
    public boolean isInstantCast() {
        return true;
    }

    @Override
    protected SpellProperties properties() {
        return SpellProperties.builder()
                .assignBaseProperties(SpellTiers.APPRENTICE, Elements.LIGHTNING, SpellType.UTILITY, SpellAction.POINT, 50, 0, 60)
                .build();
    }
}
