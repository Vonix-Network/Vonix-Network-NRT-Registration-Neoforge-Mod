# Quick Start Guide

Get the Vonix Registration Mod up and running in 5 minutes!

## For Server Administrators

### Step 1: Install the Mod

1. Download `vonixregistration-2.0.0.jar` from the [Releases](../../releases) page
2. Place it in your server's `mods/` folder
3. Start the server (it will generate a config file and stop)

### Step 2: Get Your API Key

1. Open your web browser
2. Go to your Vonix admin dashboard
3. Navigate to **Admin → Registration** (or visit `/admin/registration`)
4. Copy the **Registration API Key** (looks like a long random string)

### Step 3: Configure the Mod

1. Open `config/vonixregistration-common.toml` in a text editor
2. Find the line: `apiKey = "YOUR_API_KEY_HERE_GET_FROM_ADMIN_DASHBOARD"`
3. Replace it with: `apiKey = "your-actual-api-key-from-step-2"`
4. **Optional**: Update `serverUrl` if using a custom domain

**Example:**
```toml
[registration]
    apiKey = "a1b2c3d4e5f6g7h8i9j0k1l2m3n4o5p6q7r8s9t0u1v2w3x4y5z6a7b8c9d0e1f2"
    serverUrl = "https://api.vonix.network"
    registerUrl = "https://vonix.network/register"
```

### Step 4: Restart and Test

1. **Restart the server**
2. Check the console/logs for:
   - `✓ API key configured successfully`
   - `Registered /vonixregister command`
3. **Join the server** as a player
4. Type `/vonixregister`
5. You should see a code and a clickable link!

---

## For Players

### How to Register

1. **Join the Minecraft server**
2. **Type**: `/vonixregister`
3. **Copy the 6-character code** shown in chat
4. **Click the blue link** or visit the website
5. **Enter the code** and create a password
6. **Done!** Your account is created and linked to Minecraft

### Example Chat Message

```
══════════════════════════════════
  🎮 Vonix.Network Registration
══════════════════════════════════

Your registration code is:
  ABC123

Click here to register ➜

⏱ Code expires in 10 minutes
══════════════════════════════════
```

---

## Common Issues

### ⚠️ "API KEY NOT CONFIGURED" in logs

**Fix:** Edit `config/vonixregistration-common.toml` and set your API key

### ❌ "Authentication failed" when using command

**Fix:** 
1. Double-check API key in config matches admin dashboard
2. Restart server after editing config
3. If still failing, regenerate key in admin dashboard

### ⚠️ "Unknown command" error

**Fix:** 
1. Ensure mod is in `mods/` folder
2. Restart server
3. Check server supports NeoForge 1.21.1

### ⏰ "Code not found or expired"

**Fix:**
1. Codes expire after 10 minutes - generate a new one
2. Each code can only be used once
3. Run `/vonixregister` again

---

## Pro Tips

### For Multi-Server Networks

If you run multiple Minecraft servers, install the mod on all of them using the **same API key**. This way players can register from any server!

**Example Setup:**
```
Survival Server → vonixregistration-2.0.0.jar → Same API Key
Creative Server → vonixregistration-2.0.0.jar → Same API Key  
Minigames Server → vonixregistration-2.0.0.jar → Same API Key
```

### Security Best Practices

1. ✅ **Never share your API key publicly**
2. ✅ **Add config to `.gitignore`** if version controlling
3. ✅ **Regenerate key if compromised**
4. ✅ **Use HTTPS in production** (already default)
5. ✅ **Monitor registration statistics** in admin dashboard

### Custom Branding

Edit the registration URL to match your brand:

```toml
[registration]
    registerUrl = "https://yourdomain.com/register"
```

Players will be directed to your custom URL instead of the default.

---

## Next Steps

- 📖 Read the full [README](README.md) for advanced configuration
- 🔧 Check [Troubleshooting](README.md#-troubleshooting) for solutions
- 📊 View registration stats in admin dashboard
- 🔐 Learn about [security features](README.md#-security)
- 📝 Review the [CHANGELOG](CHANGELOG.md) for version history

---

## Support

- **Issues**: [GitHub Issues](../../issues)
- **Documentation**: [Full README](README.md)

**Happy registering!** 🎮✨
