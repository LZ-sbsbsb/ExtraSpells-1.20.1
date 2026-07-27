package extraspells.core;

import com.binaris.wizardry.api.content.spell.Spell;
import com.binaris.wizardry.core.registry.EBRegistries;
import extraspells.spell.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;

@Mod.EventBusSubscriber(modid = "extraspells", bus = Mod.EventBusSubscriber.Bus.MOD)
public class SpellRegistration {

    @SubscribeEvent
    public static void registerSpells(RegisterEvent event) {
        if (event.getRegistryKey().equals(EBRegistries.SPELL)) {
            reg(event, "vampirism", new Vampirism());
            reg(event, "chargable_strike", new ChargableStrike());
            reg(event, "armor_piercing_missile", new ArmorPiercingMissile());
            reg(event, "super_jump", new SuperJump());
            reg(event, "thief_bless", new ThiefBless());
            reg(event, "tribal_bless", new TribalBless());
            reg(event, "scale_bless", new ScaleBless());
            reg(event, "hunters_revenge", new HuntersRevenge());
            reg(event, "magical_offence", new MagicalOffence());
            reg(event, "solid_core", new SolidCore());
            reg(event, "magic_shield", new MagicShield());
            reg(event, "pacifism", new Pacifism());
            reg(event, "time_manipulator", new TimeManipulator());
            reg(event, "photosynthesis", new Photosynthesis());
            reg(event, "return_spell", new ReturnSpell());
            reg(event, "advanced_return", new AdvancedReturn());
            reg(event, "surface_teleport", new SurfaceTeleport());
            reg(event, "time_travel", new TimeTravel());
        }
    }

    private static void reg(RegisterEvent event, String name, Spell spell) {
        event.register(EBRegistries.SPELL, ResourceLocation.fromNamespaceAndPath("extraspells", name), () -> spell);
    }
}
