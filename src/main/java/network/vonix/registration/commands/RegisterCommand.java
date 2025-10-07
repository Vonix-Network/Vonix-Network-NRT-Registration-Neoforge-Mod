package network.vonix.registration.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerPlayer;
import network.vonix.registration.config.Config;
import network.vonix.registration.network.ApiClient;

public class RegisterCommand {
    
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
            Commands.literal("vonixregister")
                .executes(RegisterCommand::executeRegister)
        );
    }
    
    private static int executeRegister(CommandContext<CommandSourceStack> context) {
        CommandSourceStack source = context.getSource();
        
        // Check if command was executed by a player
        if (!(source.getEntity() instanceof ServerPlayer)) {
            source.sendFailure(Component.literal("This command can only be used by players"));
            return 0;
        }
        
        ServerPlayer player = (ServerPlayer) source.getEntity();
        String username = player.getName().getString();
        String uuid = player.getUUID().toString();
        
        // Send loading message
        player.sendSystemMessage(
            Component.literal("⏳ Generating registration code...")
                .setStyle(Style.EMPTY.withColor(0xFBBF24))
        );
        
        // Send request in separate thread to avoid blocking server
        new Thread(() -> {
            try {
                ApiClient.RegistrationResponse response = 
                    ApiClient.generateRegistrationCode(username, uuid);
                
                // Execute on server thread
                player.server.execute(() -> {
                    if (response.isSuccess()) {
                        displaySuccessMessage(player, response.code);
                    } else {
                        displayErrorMessage(player, response.error);
                    }
                });
                
            } catch (Exception e) {
                player.server.execute(() -> displayErrorMessage(player, 
                    "Unexpected error: " + e.getMessage()));
            }
        }, "Vonix-Registration-Thread").start();
        
        return 1;
    }
    
    private static void displaySuccessMessage(ServerPlayer player, String code) {
        // Beautiful formatted message
        player.sendSystemMessage(Component.literal(""));
        player.sendSystemMessage(
            Component.literal("══════════════════════════════════")
                .setStyle(Style.EMPTY.withColor(0x6366F1))
        );
        player.sendSystemMessage(
            Component.literal("  🎮 Vonix.Network Registration")
                .setStyle(Style.EMPTY.withColor(0xFFFFFF).withBold(true))
        );
        player.sendSystemMessage(
            Component.literal("══════════════════════════════════")
                .setStyle(Style.EMPTY.withColor(0x6366F1))
        );
        player.sendSystemMessage(Component.literal(""));
        player.sendSystemMessage(
            Component.literal("Your registration code is:")
                .setStyle(Style.EMPTY.withColor(0xD1D5DB))
        );
        player.sendSystemMessage(
            Component.literal("  " + code)
                .setStyle(Style.EMPTY.withColor(0x10B981).withBold(true))
        );
        player.sendSystemMessage(Component.literal(""));
        player.sendSystemMessage(
            Component.literal("Click here to register ➜")
                .setStyle(Style.EMPTY
                    .withColor(0x6366F1)
                    .withUnderlined(true)
                    .withClickEvent(new ClickEvent(
                        ClickEvent.Action.OPEN_URL, 
                        Config.getRegisterUrl()
                    ))
                )
        );
        player.sendSystemMessage(Component.literal(""));
        player.sendSystemMessage(
            Component.literal("⏱ Code expires in 10 minutes")
                .setStyle(Style.EMPTY.withColor(0xFBBF24))
        );
        player.sendSystemMessage(
            Component.literal("══════════════════════════════════")
                .setStyle(Style.EMPTY.withColor(0x6366F1))
        );
        player.sendSystemMessage(Component.literal(""));
    }
    
    private static void displayErrorMessage(ServerPlayer player, String errorMessage) {
        player.sendSystemMessage(Component.literal(""));
        player.sendSystemMessage(
            Component.literal("══════════════════════════════════")
                .setStyle(Style.EMPTY.withColor(0xEF4444))
        );
        player.sendSystemMessage(
            Component.literal("  ❌ Registration Error")
                .setStyle(Style.EMPTY.withColor(0xFFFFFF).withBold(true))
        );
        player.sendSystemMessage(
            Component.literal("══════════════════════════════════")
                .setStyle(Style.EMPTY.withColor(0xEF4444))
        );
        player.sendSystemMessage(Component.literal(""));
        player.sendSystemMessage(
            Component.literal(errorMessage != null ? errorMessage : "Unknown error occurred")
                .setStyle(Style.EMPTY.withColor(0xFCA5A5))
        );
        player.sendSystemMessage(Component.literal(""));
        player.sendSystemMessage(
            Component.literal("══════════════════════════════════")
                .setStyle(Style.EMPTY.withColor(0xEF4444))
        );
        player.sendSystemMessage(Component.literal(""));
    }
}
