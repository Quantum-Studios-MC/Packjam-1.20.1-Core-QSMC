package net.qsmc.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.qsmc.bank.PlayerCashProvider;

public class giveMoneyCommand {
    public giveMoneyCommand(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("qsmcpj")
                .then(Commands.literal("money")
                                .then(Commands.literal("set")
                                        .then(Commands.argument("amount", IntegerArgumentType.integer(0, Integer.MAX_VALUE))
                                                .executes(this::execute))))

        );
    }

    private int execute(CommandContext<CommandSourceStack> ctx) {
        CommandSourceStack src = ctx.getSource();
        if(!src.isPlayer()) {
            return -1;
        }

        ServerPlayer player = src.getPlayer();
        player.getCapability(PlayerCashProvider.PLAYER_CASH).ifPresent(cash -> {
            player.sendSystemMessage(Component.literal("CASH: " + cash));
        });

        return 1;
    }
}
