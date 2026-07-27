package extraspells.entity.projectile;

import com.binaris.wizardry.api.content.entity.projectile.MagicArrowEntity;
import extraspells.effect.ModEffects;
import extraspells.entity.ModEntities;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

/**
 * 破甲飞弹弹射物（忠实复刻 1.12.2 EntityArmorPiercingMissile）：
 * - 原版 getDamage()=3.0，SpellArmorPiercingMissile 继承电铁 SpellArrow，无额外倍率
 *   → 有效伤害 = 3.0 × potency，redux 直接令 getDamage()=3.0 即可。
 * - 命中生物：附加「破甲」300t I 级（原版 broken_armor 300t amp=0），再结算魔法伤害。
 * - 真·穿甲（用户定制）：不走 redux SORCERY 伤害（受护甲减免），改用原版 indirect_magic
 *   伤害源（bypasses_armor，与药水伤害同类）→ 固定 getDamage()×威力 无视护甲直接扣血。
 */
public class ArmorPiercingMissileEntity extends MagicArrowEntity {

    public ArmorPiercingMissileEntity(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
        // 原版 doGravity=false，直线飞行
        this.setNoGravity(true);
    }

    public ArmorPiercingMissileEntity(Level level) {
        this(ModEntities.ARMOR_PIERCING_MISSILE.get(), level);
    }

    @Override
    public double getDamage() {
        return 5.0d; // 基础伤害 5.0（用户定制，原版为 3.0）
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
        return new ResourceLocation("extraspells", "textures/entity/armor_piercing_missile.png");
    }

    @Override
    protected ItemStack getPickupItem() {
        return ItemStack.EMPTY; // 魔法弹射物不可拾取
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        // 真·穿甲：不走基类的 SORCERY 伤害（受护甲减免），
        // 改用原版 indirect_magic 伤害源（带 bypasses_armor 标签，与药水伤害同类，无视护甲/附魔保护）。
        if (!this.level().isClientSide && hitResult.getEntity() instanceof LivingEntity target) {
            // 命中附加破甲 300t I 级（供后续普攻/弓箭受益）
            target.addEffect(new MobEffectInstance(ModEffects.BROKEN_ARMOR.get(), 300, 0));
            // 无视护甲结算：伤害 = getDamage() × 威力倍率（与基类公式一致，仅换伤害源）
            target.hurt(this.level().damageSources().indirectMagic(this, this.getOwner()),
                    (float) (this.getDamage() * this.damageMultiplier));
        }
        this.discard(); // 命中后销毁飞弹（复刻基类行为）
    }
}
