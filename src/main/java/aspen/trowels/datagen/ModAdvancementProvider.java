package aspen.trowels.datagen;

import aspen.trowels.Trowels;
import aspen.trowels.registry.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.advancement.AdvancementFrame;
import net.minecraft.advancement.AdvancementRequirements;
import net.minecraft.advancement.criterion.InventoryChangedCriterion;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

@SuppressWarnings({"removal"})
public class ModAdvancementProvider extends FabricAdvancementProvider {
    public ModAdvancementProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(output, registryLookup);
    }

    public void generateAdvancement(RegistryWrapper.WrapperLookup registryLookup, Consumer<AdvancementEntry> consumer) {
        AdvancementEntry trowel = Advancement.Builder.createUntelemetered()
                .parent(Identifier.ofVanilla("adventure/root"))
                .display(
                        ModItems.IRON_TROWEL,
                        Text.translatable("advancements.trowel.trowel.title")
                                .styled(style -> style.withColor(0x880808)),
                        Text.translatable("advancements.trowel.trowel.desc")
                                .styled(style -> style.withColor(0x880808)),
                        null,
                        AdvancementFrame.CHALLENGE,
                        true,
                        true,
                        false
                ).requirements(AdvancementRequirements.allOf(List.of("e")))
                .criteriaMerger(AdvancementRequirements.CriterionMerger.AND)
                .criterion("e", InventoryChangedCriterion.Conditions.items(
                        ModItems.IRON_TROWEL
                ))
                .build(Trowels.id("trowel"));

        consumer.accept(trowel);
    }

    public String getName() {
        return "Trowels Advancements";
    }
}
