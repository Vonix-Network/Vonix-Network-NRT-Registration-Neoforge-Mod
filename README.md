# Vonix Registration Mod

A Minecraft NeoForge 1.21.1 mod that enables seamless player registration for the Vonix.Network community platform directly from in-game.

## 🎮 Features

- **In-Game Registration**: Players can register accounts without leaving Minecraft
- **Secure API Key Authentication**: Prevents unauthorized registration code generation
- **Beautiful UI**: Formatted messages with clickable links
- **Configurable**: TOML configuration file for easy server-specific setup
- **Automatic Account Linking**: Links Minecraft UUID to web account for avatar display and permissions

## 📋 Requirements

- **Minecraft**: 1.21.1
- **Mod Loader**: NeoForge 21.1.x
- **Server**: Vonix.Network platform or compatible registration API server
- **API Key**: Required from Vonix admin dashboard

## 🚀 Installation

### For Server Administrators

1. **Download the mod**:
   - Get the latest `.jar` from the [Releases](../../releases) page
   - Place in your server's `mods` folder

2. **Start the server once** to generate the config file

3. **Get your API key**:
   - Login to your Vonix admin dashboard
   - Navigate to `/admin/registration`
   - Copy your Registration API Key

4. **Configure the mod**:
   - Open `config/vonixregistration-common.toml`
   - Paste your API key:
   ```toml
   [registration]
       # API Key for registration requests.
       # Get this from your Vonix admin dashboard at: /admin/registration
       # Required for security - prevents unauthorized registration code generation
       apiKey = "your-64-character-api-key-here"
       
       # Base URL of your Vonix API server.
       # Default: https://api.vonix.network
       serverUrl = "https://api.vonix.network"
       
       # Website URL where players complete registration.
       # This is shown as a clickable link when code is generated.
       registerUrl = "https://vonix.network/register"
   ```

5. **Restart the server**

6. **Verify installation**:
   - Check server logs for: `✓ API key configured successfully`
   - If you see a warning, double-check your API key

## 🎯 Usage

### For Players

1. Join the Minecraft server
2. Run the command: `/vonixregister`
3. A 6-character code will be displayed
4. Click the link or visit the registration URL
5. Enter the code and create your password
6. Account created and linked!

### Command

```
/vonixregister - Generate a registration code
```

**No permissions required** - any player can use this command.

## ⚙️ Configuration

Configuration file: `config/vonixregistration-common.toml`

### Available Options

| Option | Description | Default |
|--------|-------------|---------|
| `apiKey` | Your Vonix API key (required) | `YOUR_API_KEY_HERE_GET_FROM_ADMIN_DASHBOARD` |
| `serverUrl` | Base URL of your Vonix API | `https://api.vonix.network` |
| `apiEndpoint` | API endpoint path (don't change) | `/api/registration/generate-code` |
| `registerUrl` | Website registration page URL | `https://vonix.network/register` |

### Example Configuration

**Production Setup:**
```toml
[registration]
    apiKey = "a1b2c3d4e5f6g7h8i9j0k1l2m3n4o5p6q7r8s9t0u1v2w3x4y5z6a7b8c9d0e1f2"
    serverUrl = "https://api.vonix.network"
    registerUrl = "https://vonix.network/register"
```

**Custom Domain:**
```toml
[registration]
    apiKey = "your-api-key-here"
    serverUrl = "https://api.yourserver.com"
    registerUrl = "https://yourserver.com/register"
```

**Local Development:**
```toml
[registration]
    apiKey = "dev-key-from-localhost-dashboard"
    serverUrl = "http://localhost:5000"
    registerUrl = "http://localhost:3000/register"
```

## 🔒 Security

- **API Key Required**: All registration requests must include a valid API key
- **Rate Limited**: Server-side rate limiting prevents abuse
- **Time-Limited Codes**: Registration codes expire after 10 minutes
- **One-Time Use**: Each code can only be used once
- **UUID Validation**: Prevents duplicate accounts per Minecraft account

## 🛠️ Building from Source

### Prerequisites

- JDK 21
- Gradle (included via wrapper)

### Build Steps

```bash
# Clone the repository
git clone <repository-url>
cd vonix-register-mod

# Build the mod
./gradlew build

# Output: build/libs/vonixregistration-1.0.0.jar
```

## 🐛 Troubleshooting

### "API KEY NOT CONFIGURED" Warning

**Problem**: You see this in server logs  
**Solution**: Edit `config/vonixregistration-common.toml` and set your API key

### "Authentication failed: API key required or invalid"

**Problem**: Players get this error when using `/vonixregister`  
**Solution**: 
1. Verify API key in config matches dashboard
2. Restart server after config changes
3. Regenerate API key in dashboard if needed

### "Network error" Messages

**Problem**: Unable to connect to API  
**Solution**:
1. Verify `serverUrl` in config is correct
2. Check server firewall allows outbound HTTPS
3. Verify Vonix platform is running and accessible

### Code Not Working on Website

**Problem**: Player enters code but it's invalid  
**Solution**:
1. Codes expire after 10 minutes
2. Each code is one-time use
3. Generate a new code with `/vonixregister`

## 📚 API Integration

This mod communicates with the Vonix.Network platform API:

**Endpoint**: `POST /api/registration/generate-code`

**Headers**:
```http
Content-Type: application/json
X-API-Key: your-api-key-here
User-Agent: VonixRegistration/2.0
```

**Request Body**:
```json
{
  "minecraft_username": "PlayerName",
  "minecraft_uuid": "12345678-1234-1234-1234-123456789abc"
}
```

**Response** (Success - 200):
```json
{
  "code": "ABC123",
  "expires_in": 600,
  "minecraft_username": "PlayerName"
}
```

**Response** (Error - 401/403):
```json
{
  "error": "Invalid API key"
}
```

For full API documentation, see [SERVER_SIDE_VERIFICATION.md](SERVER_SIDE_VERIFICATION.md)

## 🤝 Contributing

Contributions are welcome! Please:

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## 📄 License

This mod is part of the Vonix.Network project.  
See [LICENSE](LICENSE) for details.

## 🔗 Links

- **Issues**: [Report Bugs](../../issues)
- **Releases**: [Download Latest Version](../../releases)
- **Documentation**: See the docs folder for detailed guides

## 📊 Version History

### v2.0.0 (Latest)
- ✅ Added API key authentication
- ✅ TOML configuration support
- ✅ Improved error messages
- ✅ Enhanced security
- ✅ NeoForge 1.21.1 compatibility

### v1.0.0
- Initial release
- Basic registration functionality

---

Made with ❤️ for the Vonix.Network community
