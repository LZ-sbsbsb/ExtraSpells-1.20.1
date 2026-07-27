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
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class SurfaceTeleport extends Spell {

    public SurfaceTeleport() {
        super();
    }

    @Override
    public boolean cast(PlayerCastContext context) {
        Level level = context.world();
        if (level.isClientSide()) {
            return true;
        }
        Player player = context.caster();
        int x = (int) Math.floor(player.getX());
        int z = (int) Math.floor(player.getZ());
        int y = level.getMaxBuildHeight() - 1;
        while (y > level.getMinBuildHeight() && level.getBlockState(new BlockPos(x, y, z)).isAir()) {
            y--;
        }
        player.teleportTo(player.getX(), y + 2, player.getZ());
        return true;
    }

    @Override
    public boolean isInstantCast() {
        return true;
    }

    @Override
    protected SpellProperties properties() {
        return SpellProperties.builder()
                .assignBaseProperties(SpellTiers.ADVANCED, Elements.SORCERY, SpellType.UTILITY, SpellAction.POINT, 75, 0, 300)
                .build();
    }
}
