package network.vonix.registration.network;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import network.vonix.registration.config.Config;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class ApiClient {
    private static final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();
    
    private static final Gson gson = new Gson();
    
    public static class RegistrationResponse {
        public String code;
        public int expires_in;
        public String minecraft_username;
        public String error;
        
        public boolean isSuccess() {
            return code != null && !code.isEmpty();
        }
    }
    
    /**
     * Generate a registration code by sending Minecraft credentials to the server.
     * This allows the server to link the Minecraft UUID to the user's account,
     * enabling Minecraft avatar display in the web chat.
     * 
     * @param minecraftUsername The player's Minecraft username
     * @param minecraftUuid The player's Minecraft UUID (with dashes)
     * @return RegistrationResponse containing the code or error message
     */
    public static RegistrationResponse generateRegistrationCode(String minecraftUsername, String minecraftUuid) {
        try {
            // Create request body with Minecraft credentials
            // The UUID is used to generate the player's avatar in the web chat
            JsonObject requestBody = new JsonObject();
            requestBody.addProperty("minecraft_username", minecraftUsername);
            requestBody.addProperty("minecraft_uuid", minecraftUuid);
            
            // Build HTTP request with API key authentication
            String apiKey = Config.getApiKey();
            String apiUrl = Config.getFullApiUrl();
            
            HttpRequest.Builder requestBuilder = HttpRequest.newBuilder()
                    .uri(URI.create(apiUrl))
                    .header("Content-Type", "application/json")
                    .header("User-Agent", "VonixRegistration/2.0")
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody.toString()))
                    .timeout(Duration.ofSeconds(10));
            
            // Add API key header if configured
            if (apiKey != null && !apiKey.isEmpty() && !apiKey.equals("YOUR_API_KEY_HERE_GET_FROM_ADMIN_DASHBOARD")) {
                requestBuilder.header("X-API-Key", apiKey);
            }
            
            HttpRequest request = requestBuilder.build();
            
            // Send request
            HttpResponse<String> response = httpClient.send(request, 
                    HttpResponse.BodyHandlers.ofString());
            
            // Parse response
            RegistrationResponse registrationResponse = gson.fromJson(
                    response.body(), 
                    RegistrationResponse.class
            );
            
            // Handle error responses
            if (response.statusCode() != 200) {
                if (registrationResponse == null) {
                    registrationResponse = new RegistrationResponse();
                }
                if (registrationResponse.error == null) {
                    // Provide helpful error messages based on status code
                    if (response.statusCode() == 401) {
                        registrationResponse.error = "Authentication failed: API key required or invalid";
                    } else if (response.statusCode() == 403) {
                        registrationResponse.error = "Access forbidden: Invalid API key";
                    } else if (response.statusCode() == 400) {
                        registrationResponse.error = "Invalid request: " + (registrationResponse.error != null ? registrationResponse.error : "Check username/UUID format");
                    } else {
                        registrationResponse.error = "Server error (" + response.statusCode() + "): " + (registrationResponse.error != null ? registrationResponse.error : "Please contact an admin");
                    }
                }
            }
            
            return registrationResponse;
            
        } catch (IOException e) {
            RegistrationResponse error = new RegistrationResponse();
            error.error = "Network error: " + e.getMessage();
            return error;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            RegistrationResponse error = new RegistrationResponse();
            error.error = "Request interrupted";
            return error;
        } catch (Exception e) {
            RegistrationResponse error = new RegistrationResponse();
            error.error = "Unexpected error: " + e.getMessage();
            return error;
        }
    }
}
