package net.ominous.tribesecho.items.custom;


import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class GirthTotem extends Item {

    public GirthTotem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (Attributes.SCALE != null) {
        if ((!level.isClientSide() && !player.isSpectator())) {
            if (player.getAttribute(Attributes.SCALE).getBaseValue() == 1.0)
                player.getAttribute(Attributes.SCALE).setBaseValue(0.25);


            else {

                player.getAttribute(Attributes.SCALE).setBaseValue(1.0);
                player.getItemInHand(hand).hurtAndBreak(1, player, hand);

                }
            }
        }


        return InteractionResult.SUCCESS;

    }
}
