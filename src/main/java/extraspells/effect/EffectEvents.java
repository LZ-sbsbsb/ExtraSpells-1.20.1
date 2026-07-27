package extraspells.effect;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 自定义药水效果的游戏逻辑（复刻 1.12.2 原版行为）。
 * 注册在 FORGE 总线（默认）。
 */
@Mod.EventBusSubscriber(modid = "extraspells")
public class EffectEvents {

    /** 召回效果的快照：施法时的维度+坐标+血量 */
    public static final Map<UUID, RecallSnapshot> RECALL_SNAPSHOTS = new HashMap<>();

    public record RecallSnapshot(String dimension, Vec3 pos, float health) {
    }

    // ===== 伤害相关（弓术 / 法术专注 / 易伤 / 魔法护盾 / 坚实核心 / 汲取） =====

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        LivingEntity victim = event.getEntity();
        if (victim.level().isClientSide()) return;

        Entity direct = event.getSource().getDirectEntity();
        Entity attackerEntity = event.getSource().getEntity();
        LivingEntity attacker = attackerEntity instanceof LivingEntity le ? le : null;
        float amount = event.getAmount();

        boolean isProjectile = direct instanceof Projectile;
        // 魔法伤害判定：原版 magic + 巫术学 redux 的全部自定义伤害类型（ebwizardry:magic/frost/shock 等）
        boolean isMagic = event.getSource().is(DamageTypes.MAGIC)
                || event.getSource().is(DamageTypes.INDIRECT_MAGIC)
                || event.getSource().typeHolder().unwrapKey()
                        .map(k -> k.location().getNamespace().equals("ebwizardry"))
                        .orElse(false);

        if (attacker != null) {
            // 弓术（用户定制 2026-07-26）：弹射物伤害 +6.0/级（固定加法）
            if (isProjectile && attacker.hasEffect(ModEffects.ARCHERY.get())) {
                int lvl = attacker.getEffect(ModEffects.ARCHERY.get()).getAmplifier() + 1;
                amount += 6.0f * lvl;
            }
            // 法术专注（原版 PotionMagicFocus）：魔法伤害 ×(1+0.75/级)（MAGIC_DAMAGE 属性 MULTIPLY_BASE 0.75）
            if (isMagic && attacker.hasEffect(ModEffects.MAGIC_FOCUS.get())) {
                int lvl = attacker.getEffect(ModEffects.MAGIC_FOCUS.get()).getAmplifier() + 1;
                amount *= 1.0f + 0.75f * lvl;
            }
        }

        // 易伤（原版 PotionVulnerable）：受到的所有伤害 ×(1+0.5/级)（DAMAGE_RESISTANCE 属性 -0.5/级）
        if (victim.hasEffect(ModEffects.VULNERABLE.get())) {
            int lvl = victim.getEffect(ModEffects.VULNERABLE.get()).getAmplifier() + 1;
            amount *= 1.0f + 0.5f * lvl;
        }
        // 魔法护盾（原版 PotionCore magic shielding）：魔法伤害 ×(1 - 4*级/25)（MAGIC_SHIELDING 属性 +4/级，cap 20）
        if (isMagic && victim.hasEffect(ModEffects.MAGIC_SHIELD.get())) {
            int lvl = victim.getEffect(ModEffects.MAGIC_SHIELD.get()).getAmplifier() + 1;
            int shielding = Math.min(20, 4 * lvl);
            amount *= Math.max(0.0f, 1.0f - shielding / 25.0f);
        }
        // 注：坚实核心（PotionSolidCore）原版只提供击退抗性，无爆炸减伤 —— 已由 ModEffects 的属性修饰符实现，此处无逻辑。

        // 和平主义（原版 PotionPacifism）：受害者带此效果被生物攻击时，反给攻击者「虚弱」200tick，等级=效果等级+1
        if (victim.hasEffect(ModEffects.PACIFISM.get()) && attacker != null) {
            int amp = victim.getEffect(ModEffects.PACIFISM.get()).getAmplifier();
            attacker.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 200, amp + 1));
        }

        if (amount <= 0.0f) {
            event.setCanceled(true);
        } else {
            event.setAmount(amount);
        }
    }

    // ===== 汲取（原版 PotionLeeching）：近战攻击敌人且血量未满时，回 (1+等级) 点血 =====

    @SubscribeEvent
    public static void onAttackEntity(AttackEntityEvent event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.hasEffect(ModEffects.LEECHING.get())
                && player.getHealth() < player.getMaxHealth()) {
            int amp = player.getEffect(ModEffects.LEECHING.get()).getAmplifier();
            player.heal(1.0f + amp);
        }
    }

    // ===== 回归 / 召回：效果结束时传送 =====

    @SubscribeEvent
    public static void onEffectExpired(MobEffectEvent.Expired event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (event.getEffectInstance() == null) return;
        var effect = event.getEffectInstance().getEffect();

        // 回归：传送回床（无床则世界出生点）
        if (effect == ModEffects.RETURNING.get()) {
            ServerLevel level = player.serverLevel();
            BlockPos dest = player.getRespawnPosition();
            if (dest == null) {
                dest = level.getSharedSpawnPos();
            }
            player.teleportTo(dest.getX() + 0.5, dest.getY() + 1, dest.getZ() + 0.5);
        }

        // 召回（时光回溯）：回到施法时的位置和血量
        if (effect == ModEffects.RECALL.get()) {
            RecallSnapshot snap = RECALL_SNAPSHOTS.remove(player.getUUID());
            if (snap != null && player.serverLevel().dimension().location().toString().equals(snap.dimension())) {
                player.teleportTo(snap.pos().x, snap.pos().y, snap.pos().z);
                if (snap.health() > player.getHealth()) {
                    player.setHealth(snap.health());
                }
            }
        }
    }
}
