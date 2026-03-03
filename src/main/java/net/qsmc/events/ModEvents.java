package net.qsmc.events;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.server.command.ConfigCommand;
import net.qsmc.bank.PlayerCash;
import net.qsmc.bank.PlayerCashProvider;
import net.qsmc.commands.giveMoneyCommand;
import net.qsmc.packjam_core;

@Mod.EventBusSubscriber(modid = packjam_core.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ModEvents {

    @SubscribeEvent
    public static void onCommandsRegister(RegisterCommandsEvent event) {
        new giveMoneyCommand(event.getDispatcher());

        ConfigCommand.register(event.getDispatcher());
    }

    @SubscribeEvent
    public static void onAttachCapabilitiesPlayer(AttachCapabilitiesEvent<Entity> event) {
        if(event.getObject() instanceof Player)
        {
            if(!event.getObject().getCapability(PlayerCashProvider.PLAYER_CASH).isPresent()){
                event.addCapability(new ResourceLocation(packjam_core.MODID, "properties"), new PlayerCashProvider());
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerCloned(PlayerEvent.Clone event) {
        if(event.isWasDeath()){
            event.getOriginal().getCapability(PlayerCashProvider.PLAYER_CASH).ifPresent(cash -> {
                event.getOriginal().getCapability(PlayerCashProvider.PLAYER_CASH).ifPresent(cash2 -> {
                    cash2.copyFrom(cash);
                });
            });
        }
    }

    @SubscribeEvent
    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event) {
        event.register(PlayerCash.class);
    }

}
