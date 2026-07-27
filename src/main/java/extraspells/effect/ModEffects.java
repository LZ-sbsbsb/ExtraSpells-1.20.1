package extraspells.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * ExtraSpells 自定义药水效果注册（复刻 1.12.2 原版 PotionCore / ExtraAlchemy / mod 自带药水）。
 */
public class ModEffects {

    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, "extraspells");

    // ===== mod 自带药水（原版 6 个） =====

    /** 吸血鬼状态：夜晚汲取+速度，白天露天着火 */
    public static final RegistryObject<MobEffect> VAMPIRISM =
            EFFECTS.register("vampirism", VampirismEffect::new);

    /** 汲取：攻击敌人时给自己回血（事件实现） */
    public static final RegistryObject<MobEffect> LEECHING =
            EFFECTS.register("leeching", () -> new SimpleEffect(MobEffectCategory.BENEFICIAL, 0xB03060));

    // ===== PotionCore 系（各咒语专属效果） =====

    /** 弓术（猎人复仇）：远程/弹射物伤害提升（事件实现） */
    public static final RegistryObject<MobEffect> ARCHERY =
            EFFECTS.register("archery", () -> new SimpleEffect(MobEffectCategory.BENEFICIAL, 0x2E8B57));

    /** 法术专注（魔法攻势）：魔法伤害提升（事件实现） */
    public static final RegistryObject<MobEffect> MAGIC_FOCUS =
            EFFECTS.register("magic_focus", () -> new SimpleEffect(MobEffectCategory.BENEFICIAL, 0x9932CC));

    /** 易伤（魔法攻势副作用）：受到的所有伤害提升（事件实现） */
    public static final RegistryObject<MobEffect> VULNERABLE =
            EFFECTS.register("vulnerable", () -> new SimpleEffect(MobEffectCategory.HARMFUL, 0xCD5C5C));

    /** 坚实核心（原版 PotionSolidCore）：仅提供击退抗性 +1.0（属性实现，无爆炸减伤） */
    public static final RegistryObject<MobEffect> SOLID_CORE =
            EFFECTS.register("solid_core", () -> new SimpleEffect(MobEffectCategory.BENEFICIAL, 0x708090)
                    .addAttributeModifier(Attributes.KNOCKBACK_RESISTANCE,
                            "c2a3d1e4-5b6f-4a70-9c81-d2e3f4a5b6c7", 1.0d,
                            AttributeModifier.Operation.ADDITION));

    /** 魔法护盾：抵挡魔法伤害（事件实现） */
    public static final RegistryObject<MobEffect> MAGIC_SHIELD =
            EFFECTS.register("magic_shield", () -> new SimpleEffect(MobEffectCategory.BENEFICIAL, 0x4169E1));

    /** 破甲（原版 PotionBrokenArmor）：护甲值 -20%/级（ARMOR 属性 MULTIPLY_TOTAL -0.20/级） */
    public static final RegistryObject<MobEffect> BROKEN_ARMOR =
            EFFECTS.register("broken_armor", () -> new SimpleEffect(MobEffectCategory.HARMFUL, 0x8B4513)
                    .addAttributeModifier(Attributes.ARMOR,
                            "a1b2c3d4-e5f6-4789-8abc-def012345678", -0.20d,
                            AttributeModifier.Operation.MULTIPLY_TOTAL));

    // ===== ExtraAlchemy 系 =====

    /** 和平主义：怪物不会主动攻击你（事件实现） */
    public static final RegistryObject<MobEffect> PACIFISM =
            EFFECTS.register("pacifism", () -> new SimpleEffect(MobEffectCategory.BENEFICIAL, 0xFFFACD));

    /** 光合作用：阳光下持续回血（tick 实现） */
    public static final RegistryObject<MobEffect> PHOTOSYNTHESIS =
            EFFECTS.register("photosynthesis", PhotosynthesisEffect::new);

    /** 回归：效果结束时传送回床/出生点（事件实现） */
    public static final RegistryObject<MobEffect> RETURNING =
            EFFECTS.register("returning", () -> new SimpleEffect(MobEffectCategory.BENEFICIAL, 0x87CEEB));

    /** 召回（时光回溯）：效果结束时回到施法时的位置并恢复施法时的血量（事件实现） */
    public static final RegistryObject<MobEffect> RECALL =
            EFFECTS.register("recall", () -> new SimpleEffect(MobEffectCategory.BENEFICIAL, 0xDDA0DD));

    public static void register(IEventBus modBus) {
        EFFECTS.register(modBus);
    }
}
