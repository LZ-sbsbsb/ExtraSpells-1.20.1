package extraspells.entity;

import extraspells.entity.projectile.ArmorPiercingMissileEntity;
import extraspells.entity.projectile.ChargableStrikeEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * ExtraSpells 自定义弹射物实体注册。
 * 尺寸 0.5×0.5、clientTrackingRange=64、updateInterval=10 —— 与巫术学 redux
 * EBEntities.MagicType.PROJECTILE 的配置保持一致。
 */
public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "extraspells");

    public static final RegistryObject<EntityType<ChargableStrikeEntity>> CHARGABLE_STRIKE =
            ENTITIES.register("chargable_strike",
                    () -> EntityType.Builder.<ChargableStrikeEntity>of(ChargableStrikeEntity::new, MobCategory.MISC)
                            .sized(0.5f, 0.5f)
                            .clientTrackingRange(64)
                            .updateInterval(10)
                            .build("chargable_strike"));

    public static final RegistryObject<EntityType<ArmorPiercingMissileEntity>> ARMOR_PIERCING_MISSILE =
            ENTITIES.register("armor_piercing_missile",
                    () -> EntityType.Builder.<ArmorPiercingMissileEntity>of(ArmorPiercingMissileEntity::new, MobCategory.MISC)
                            .sized(0.5f, 0.5f)
                            .clientTrackingRange(64)
                            .updateInterval(10)
                            .build("armor_piercing_missile"));

    public static void register(IEventBus modBus) {
        ENTITIES.register(modBus);
    }
}
