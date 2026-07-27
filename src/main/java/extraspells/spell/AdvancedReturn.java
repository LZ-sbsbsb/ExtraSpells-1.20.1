package extraspells.spell;

import com.binaris.wizardry.api.content.spell.Spell;
import com.binaris.wizardry.api.content.spell.properties.SpellProperties;
import com.binaris.wizardry.api.content.spell.SpellType;
import com.binaris.wizardry.api.content.spell.SpellAction;
import com.binaris.wizardry.api.content.spell.internal.PlayerCastContext;
import com.binaris.wizardry.content.spell.DefaultProperties;
import com.binaris.wizardry.setup.registries.Elements;
import com.binaris.wizardry.setup.registries.SpellTiers;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class AdvancedReturn extends Spell {

    public AdvancedReturn() {
        super();
    }

    @Override
    public boolean cast(PlayerCastContext context) {
        Level level = context.world();
        if (level.isClientSide()) {
            return true;
        }
        Player player = context.caster();
        // 1) 回满血
        player.heal(player.getMaxHealth() - player.getHealth());
        // 2) 清除所有负面效果（先收集再删除，避免 ConcurrentModificationException）
        java.util.List<net.minecraft.world.effect.MobEffect> toRemove = new java.util.ArrayList<>();
        for (MobEffectInstance e : player.getActiveEffects()) {
            if (!e.getEffect().isBeneficial()) {
                toRemove.add(e.getEffect());
            }
        }
        for (net.minecraft.world.effect.MobEffect eff : toRemove) {
            player.removeEffect(eff);
        }
        // 3) 传送到床；没有床则回退到世界出生点（保证一定有效果）
        BlockPos dest = ((ServerPlayer) player).getRespawnPosition();
        if (dest == null) {
            dest = ((ServerLevel) level).getSharedSpawnPos();
        }
        player.teleportTo(dest.getX() + 0.5, dest.getY() + 1, dest.getZ() + 0.5);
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
