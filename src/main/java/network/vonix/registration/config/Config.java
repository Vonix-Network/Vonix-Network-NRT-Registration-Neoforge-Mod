package network.vonix.registration.config;

import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec SPEC;
    
    public static final ModConfigSpec.ConfigValue<String> API_KEY;
    public static final ModConfigSpec.ConfigValue<String> SERVER_URL;
    public static final ModConfigSpec.ConfigValue<String> API_ENDPOINT;
    public static final ModConfigSpec.ConfigValue<String> REGISTER_URL;
    
    static {
        BUILDER.comment("Vonix Registration Configuration").push("registration");
        
        API_KEY = BUILDER
                .comment(
                    "API Key for registration requests.",
                    "Get this from your Vonix admin dashboard at: /admin/registration",
                    "Required for security - prevents unauthorized registration code generation"
                )
                .define("apiKey", "YOUR_API_KEY_HERE_GET_FROM_ADMIN_DASHBOARD");
        
        SERVER_URL = BUILDER
                .comment(
                    "Base URL of your Vonix API server.",
                    "Default: https://api.vonix.network"
                )
                .define("serverUrl", "https://api.vonix.network");
        
        API_ENDPOINT = BUILDER
                .comment(
                    "API endpoint for code generation.",
                    "Do not change unless you modified the server code."
                )
                .define("apiEndpoint", "/api/registration/generate-code");
        
        REGISTER_URL = BUILDER
                .comment(
                    "Website URL where players complete registration.",
                    "This is shown as a clickable link when code is generated."
                )
                .define("registerUrl", "https://vonix.network/register");
        
        BUILDER.pop();
        SPEC = BUILDER.build();
    }
    
    public static String getApiKey() {
        return API_KEY.get();
    }
    
    public static String getServerUrl() {
        return SERVER_URL.get();
    }
    
    public static String getApiEndpoint() {
        return API_ENDPOINT.get();
    }
    
    public static String getRegisterUrl() {
        return REGISTER_URL.get();
    }
    
    public static String getFullApiUrl() {
        return getServerUrl() + getApiEndpoint();
    }
}
