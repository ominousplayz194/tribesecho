package net.ominous.tutorialmod.items.custom;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import javax.swing.*;

public class FlightFeather extends Item {

    public FlightFeather(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {

        ItemStack itemStack = player.getItemInHand(hand);
        if ((!level.isClientSide() && !player.isCreative() && !player.isSpectator()))
         if (!player.getAbilities().mayfly) {
             player.getAbilities().mayfly = true;
             player.onUpdateAbilities();
         }


            else {
                player.getItemInHand(hand).hurtAndBreak(1, player, hand);
             player.getAbilities().mayfly = false;
             player.getAbilities().flying = false;
             player.onUpdateAbilities();
         }

        return InteractionResult.SUCCESS;
    }
}




