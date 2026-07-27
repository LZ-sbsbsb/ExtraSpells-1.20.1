package extraspells.spell;

import com.binaris.wizardry.api.content.spell.SpellAction;
import com.binaris.wizardry.api.content.spell.SpellType;
import com.binaris.wizardry.api.content.spell.properties.SpellProperties;
import com.binaris.wizardry.content.spell.DefaultProperties;
import com.binaris.wizardry.content.spell.abstr.ArrowSpell;
import com.binaris.wizardry.setup.registries.Elements;
import com.binaris.wizardry.setup.registries.SpellTiers;
import extraspells.entity.projectile.ArmorPiercingMissileEntity;

/**
 * 破甲飞弹（忠实复刻 1.12.2 armor_piercing_missile.json + SpellArmorPiercingMissile）：
 * - 瞬发弹射物咒语（电铁 SpellArrow）：发射 ArmorPiercingMissileEntity
 *   （无重力直线飞行，40t 存活，命中附加破甲 300t I 级 + 魔法伤害 3×威力）。
 * - 数值：advanced/earth/attack，cost=100，cd=1200，RANGE=50（还原 JSON range=50）。
 */
public class ArmorPiercingMissile extends ArrowSpell<ArmorPiercingMissileEntity> {

    public ArmorPiercingMissile() {
        super(ArmorPiercingMissileEntity::new);
    }

    @Override
    protected SpellProperties properties() {
        return SpellProperties.builder()
                .assignBaseProperties(SpellTiers.ADVANCED, Elements.EARTH, SpellType.PROJECTILE, SpellAction.POINT, 100, 0, 60)
                .add(DefaultProperties.RANGE, 50.0f)
                .add(DefaultProperties.DAMAGE, 5.0f)
                .build();
    }
}
