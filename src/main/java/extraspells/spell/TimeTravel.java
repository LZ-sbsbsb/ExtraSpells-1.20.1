package extraspells.spell;

import com.binaris.wizardry.api.content.spell.Spell;
import com.binaris.wizardry.api.content.spell.properties.SpellProperties;
import com.binaris.wizardry.api.content.spell.SpellType;
import com.binaris.wizardry.api.content.spell.SpellAction;
import com.binaris.wizardry.api.content.spell.internal.PlayerCastContext;
import com.binaris.wizardry.setup.registries.Elements;
import com.binaris.wizardry.setup.registries.SpellTiers;
import extraspells.effect.EffectEvents;
import extraspells.effect.ModEffects;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/**
 * 时光回溯（忠实复刻原版 time_travel.json + ExtraAlchemy Recall）：
 * 施法时记录当前位置和血量，获得「召回」效果；
 * 5 秒(100t)后效果结束时，回到施法时的位置，血量也不低于当时。
 * ——真正的"时光倒流"！数值：advanced/sorcery/utility，cost=75，cd=3000。
 */
public class TimeTravel extends Spell {

    public TimeTravel() {
        super();
    }

    @Override
    public boolean cast(PlayerCastContext context) {
        Level level = context.world();
        if (level.isClientSide()) {
            return true;
        }
        Player player = context.caster();
        if (!(player instanceof ServerPlayer sp)) {
            return false;
        }
        // 快照：维度 + 位置 + 血量
        EffectEvents.RECALL_SNAPSHOTS.put(sp.getUUID(), new EffectEvents.RecallSnapshot(
                level.dimension().location().toString(), sp.position(), sp.getHealth()));
        // 原版 time_travel.json：召回 100t(5 秒)/II(str=1)
        sp.addEffect(new MobEffectInstance(ModEffects.RECALL.get(), 100, 1));
        return true;
    }

    @Override
    public boolean isInstantCast() {
        return true;
    }

    @Override
    protected SpellProperties properties() {
        return SpellProperties.builder()
                .assignBaseProperties(SpellTiers.ADVANCED, Elements.SORCERY, SpellType.UTILITY, SpellAction.POINT, 75, 0, 150)
                .build();
    }
}
