package aspen.trowels.item;

import net.minecraft.block.Block;
import net.minecraft.block.SlabBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

public class TrowelItem extends Item {

    public TrowelItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        return convert(world, user, hand);
    }

    @Override
    public ActionResult useOnBlock(
            net.minecraft.item.ItemUsageContext context) {

        return convert(
                context.getWorld(),
                context.getPlayer(),
                context.getHand()
        );
    }

    private ActionResult convert(
            World world,
            PlayerEntity player,
            Hand hand) {

        if (player == null ||
                hand != Hand.MAIN_HAND ||
                !player.isSneaking()) {
            return ActionResult.PASS;
        }

        ItemStack offhand = player.getOffHandStack();

        if (!(offhand.getItem() instanceof BlockItem blockItem)) {
            return ActionResult.PASS;
        }

        Block inputBlock = blockItem.getBlock();

        Identifier blockId = Registries.BLOCK.getId(inputBlock);

        Identifier slabId = Identifier.of(
                blockId.getNamespace(),
                blockId.getPath() + "_slab"
        );

        Block slabBlock = Registries.BLOCK.get(slabId);

        if (!(slabBlock instanceof SlabBlock)) {
            return ActionResult.PASS;
        }

        if (!world.isClient()) {

            if (!player.getAbilities().creativeMode) {
                offhand.decrement(1);
            }

            ItemStack slabs = new ItemStack(slabBlock, 2);
            player.giveItemStack(slabs);
        }

        return ActionResult.SUCCESS;
    }
}
