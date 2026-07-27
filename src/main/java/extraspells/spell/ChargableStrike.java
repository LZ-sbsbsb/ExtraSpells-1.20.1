package extraspells.spell;

import com.binaris.wizardry.api.content.spell.SpellAction;
import com.binaris.wizardry.api.content.spell.SpellType;
import com.binaris.wizardry.api.content.spell.properties.SpellProperties;
import com.binaris.wizardry.content.spell.DefaultProperties;
import com.binaris.wizardry.content.spell.abstr.ArrowSpell;
import com.binaris.wizardry.setup.registries.Elements;
import com.binaris.wizardry.setup.registries.SpellTiers;
import extraspells.entity.projectile.ChargableStrikeEntity;

/**
 * 蓄能打击（忠实复刻 1.12.2 chargable_strike.json + SpellChargableStrike）：
 * - 蓄力咒语：AbstractSpellChargable tickLimit=60 → 蓄满 3 秒后发射弹射物。
 * - 发射 ChargableStrikeEntity（无重力直线飞行，40t 存活，命中点燃 3 秒 + 魔法伤害 15×威力=基础5×倍率3）。
 * - 数值：master/lightning/attack，cost=15，cd=1000，chargeup=60，RANGE=32（=0.8×40，还原原版飞行速度）。
 */
public class ChargableStrike extends ArrowSpell<ChargableStrikeEntity> {

    public ChargableStrike() {
        super(ChargableStrikeEntity::new);
    }

    // ⚠ assignBaseProperties 数值参数真实顺序（字节码确认）：第5参=消耗cost，第6参=蓄力chargeup，第7参=冷却cooldown！
    // （方法内部先写 COOLDOWN=iload_7 再写 CHARGEUP=iload_6，与直觉顺序相反，千万别按 cost,cooldown,chargeup 写）
    // 蓄力由 chargeup=60 控制（按住蓄满3秒后发射一次）。
    // 绝不能重写 isInstantCast()=false —— 那会让 redux 把它当「持续施法」，永远发不出来。

    @Override
    protected SpellProperties properties() {
        return SpellProperties.builder()
                .assignBaseProperties(SpellTiers.MASTER, Elements.LIGHTNING, SpellType.PROJECTILE, SpellAction.POINT, 15, 60, 50)
                .add(DefaultProperties.RANGE, 32.0f)
                .add(DefaultProperties.DAMAGE, 15.0f)
                .build();
    }
}
