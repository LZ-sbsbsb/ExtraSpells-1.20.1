package extraspells.spell;

import com.binaris.wizardry.api.content.spell.Spell;
import com.binaris.wizardry.api.content.spell.properties.SpellProperties;
import com.binaris.wizardry.api.content.spell.SpellType;
import com.binaris.wizardry.api.content.spell.SpellAction;
import com.binaris.wizardry.api.content.spell.internal.PlayerCastContext;
import com.binaris.wizardry.setup.registries.Elements;
import com.binaris.wizardry.setup.registries.SpellTiers;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

/**
 * 时间操纵者（忠实复刻原版字节码）：
 * 白天施法 → 变成夜晚；夜晚施法 → 变成白天。
 * （原版仅主世界可用，且按 1000/13000 两个时间点切换）
 */
public class TimeManipulator extends Spell {

    public TimeManipulator() {
        super();
    }

    @Override
    public boolean cast(PlayerCastContext context) {
        Level level = context.world();
        if (level.isClientSide()) {
            return true;
        }
        // 原版限制：仅主世界（overworld）有效
        if (level.dimension() != Level.OVERWORLD) {
            return false;
        }
        ServerLevel serverLevel = (ServerLevel) level;
        long t = serverLevel.getDayTime() % 24000L;
        long base = serverLevel.getDayTime() - t;
        if (t > 1000L && t < 13000L) {
            // 现在是白天 → 跳到夜晚
            serverLevel.setDayTime(base + 13000L);
        } else {
            // 现在是夜晚 → 跳到白天（下一个 1000）
            serverLevel.setDayTime(base + (t >= 13000L ? 24000L : 0L) + 1000L);
        }
        return true;
    }

    @Override
    public boolean isInstantCast() {
        return true;
    }

    @Override
    protected SpellProperties properties() {
        return SpellProperties.builder()
                .assignBaseProperties(SpellTiers.APPRENTICE, Elements.SORCERY, SpellType.UTILITY, SpellAction.POINT, 120, 0, 1200)
                .build();
    }
}
