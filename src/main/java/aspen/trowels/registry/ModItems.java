package aspen.trowels.registry;

import aspen.trowels.Trowels;
import aspen.trowels.item.TrowelItem;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.*;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.function.Function;

public class ModItems {

    public static final Item IRON_TROWEL = registerItem(
            "iron_trowel",
            settings -> new TrowelItem(settings.rarity(Rarity.UNCOMMON))
    );


    private static Item registerItem(String name, Function<Item.Settings, Item> function) {
        return Registry.register(Registries.ITEM, Identifier.of(Trowels.MOD_ID, name),
                function.apply(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Trowels.MOD_ID, name)))));
    }
    public static void registerModItems() {

    }
}
