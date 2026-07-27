package extraspells.entity.projectile;

import com.binaris.wizardry.api.content.entity.projectile.MagicArrowEntity;
import extraspells.entity.ModEntities;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

/**
 * 蓄能打击弹射物（忠实复刻 1.12.2 EntityChargableStrike）：
 * - 用户定制（2026-07-26）：基础伤害 5 × 倍率 3 = 15 折进 getDamage()；
 *   redux 的 damageMultiplier 只等于 potency，故最终伤害 = 15.0 × potency。
 * - 原版 doGravity=false / doDeceleration=false / getLifetime=40（2 秒）。
 * - 命中生物：点燃 3 秒（原版 func_70015_d(3)），再由基类结算魔法伤害。
 */
public class ChargableStrikeEntity extends MagicArrowEntity {

    public ChargableStrikeEntity(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
        // 原版无重力直线飞行
        this.setNoGravity(true);
    }

    public ChargableStrikeEntity(Level level) {
        this(ModEntities.CHARGABLE_STRIKE.get(), level);
    }

    @Override
    public double getDamage() {
        return 15.0d; // 用户定制：基础 5 × 倍率 3 = 15
    }

    @Override
    public int getLifetime() {
        return 40; // 原版存活 40 tick
    }

    @Override
    public boolean doDeceleration() {
        return false; // 原版不减速
    }

    @Override
    public ResourceLocation getTexture() {
        return new ResourceLocation("extraspells", "textures/entity/chargable_strike_missile.png");
    }

    @Override
    protected ItemStack getPickupItem() {
        return ItemStack.EMPTY; // 魔法弹射物不可拾取
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        if (!this.level().isClientSide && hitResult.getEntity() instanceof LivingEntity) {
            // 原版命中点燃 3 秒
            hitResult.getEntity().setSecondsOnFire(3);
        }
        super.onHitEntity(hitResult); // 基类结算 getDamage()×damageMultiplier 魔法伤害
    }
}
