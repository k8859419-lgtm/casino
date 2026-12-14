package com.casino.mod;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.Commands;
import net.minecraftforge.event.RegisterCommandsEvent;

public class CasinoCommands {

    public static void register(RegisterCommandsEvent event) {
        event.getDispatcher().register(
                Commands.literal("casino")
                        .then(Commands.literal("balance")
                                .executes(ctx -> {
                                    Economy.showBalance(ctx.getSource().getPlayerOrException());
                                    return 1;
                                }))
                        .then(Commands.literal("bet")
                                .then(Commands.argument("amount", IntegerArgumentType.integer(1))
                                        .executes(ctx -> {
                                            Economy.coinflip(ctx.getSource().getPlayerOrException(),
                                                    IntegerArgumentType.getInteger(ctx, "amount"));
                                            return 1;
                                        })))
        );
    }
}
