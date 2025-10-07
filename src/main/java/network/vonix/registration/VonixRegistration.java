package network.vonix.registration;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.common.NeoForge;
import network.vonix.registration.commands.RegisterCommand;
import network.vonix.registration.config.Config;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod("vonixregistration")
public class VonixRegistration {
    public static final String MOD_ID = "vonixregistration";
    private static final Logger LOGGER = LoggerFactory.getLogger(VonixRegistration.class);
    
    public VonixRegistration(IEventBus modEventBus, ModContainer modContainer) {
        // Register configuration
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC, "vonixregistration-common.toml");
        
        // Register server commands
        NeoForge.EVENT_BUS.addListener(this::onRegisterCommands);
        
        LOGGER.info("Vonix Registration Mod initialized!");
        LOGGER.info("Configuration file: config/vonixregistration-common.toml");
    }
    
    private void onRegisterCommands(RegisterCommandsEvent event) {
        RegisterCommand.register(event.getDispatcher());
        LOGGER.info("Registered /vonixregister command");
        
        // Log configuration status (without exposing the API key)
        String apiKey = Config.getApiKey();
        if (apiKey.equals("YOUR_API_KEY_HERE_GET_FROM_ADMIN_DASHBOARD")) {
            LOGGER.warn("⚠ API KEY NOT CONFIGURED! Please set your API key in config/vonixregistration-common.toml");
            LOGGER.warn("Get your API key from: {}/admin/registration", Config.getServerUrl().replace("api.", ""));
        } else {
            LOGGER.info("✓ API key configured successfully");
        }
        LOGGER.info("Registration API URL: {}", Config.getFullApiUrl());
    }
}
