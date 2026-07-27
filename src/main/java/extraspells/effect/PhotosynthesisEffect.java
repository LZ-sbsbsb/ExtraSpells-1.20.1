package extraspells.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/**
 * 光合作用（复刻 ExtraAlchemy 的 PotionPhotosynthesis 字节码逻辑）：
 * 玩家白天暴露在阳光下（露天、非下雨）时，持续恢复饱食度。
 * 用户定制（2026-07-26）：每秒恢复半格（1点）饱食度；等级 II+ 每秒恢复 1 格（2点）。
 */
public class PhotosynthesisEffect extends MobEffect {

    public PhotosynthesisEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x7FBF3F);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        // 原版仅对非旁观玩家生效，恢复饱食度而非生命
        if (!(entity instanceof Player player)) return;
        if (player.level().isClientSide() || player.isSpectator()) return;
        Level level = player.level();
        boolean active = level.canSeeSky(player.blockPosition())
                && level.isDay()
                && !level.isRaining();
        if (active) {
            // I 级每秒半格（1点），II 级及以上每秒 1 格（2点）
            player.getFoodData().eat(amplifier > 0 ? 2 : 1, 0.0f);
        }
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        // 用户定制：每 20tick（1秒）触发一次
        return duration % 20 == 1;
    }
}
