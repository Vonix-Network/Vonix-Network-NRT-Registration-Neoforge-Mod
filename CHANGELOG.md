# Changelog

All notable changes to the Vonix Registration Mod will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [2.0.0] - 2025-01-07

### ⚠️ Breaking Changes
- **API Key Required**: All registration requests now require API key authentication
- Configuration migrated from hardcoded constants to TOML file
- Mod no longer works with Vonix platforms older than v2.1.0

### Added
- **API Key Authentication**: Secure authentication prevents unauthorized registration code generation
- **TOML Configuration**: Full configuration support via `config/vonixregistration-common.toml`
  - Configurable API key
  - Configurable server URL
  - Configurable registration page URL
- **Enhanced Error Messages**: Specific error messages for different failure scenarios
  - 401: Authentication required
  - 403: Invalid API key
  - 400: Invalid request format
  - Network errors with detailed messages
- **Configuration Validation**: Server logs warn if API key is not configured
- **Status Logging**: Clear logging of configuration status on server start

### Changed
- Updated to NeoForge 1.21.1
- Improved HTTP client with better timeout handling
- User-Agent updated to `VonixRegistration/2.0`
- Enhanced security with X-API-Key header
- Better error handling and user feedback

### Fixed
- Improved thread safety for async API calls
- Better handling of network timeouts
- More reliable UUID formatting

### Security
- Prevents brute-force registration code generation
- API key never logged or exposed in error messages
- Rate limiting enforced server-side
- Secure HTTPS communication

### Documentation
- Complete README overhaul with installation guide
- Configuration examples for production, custom domains, and development
- Troubleshooting section
- API integration documentation
- CHANGELOG.md added

## [1.0.0] - 2024-12-01

### Added
- Initial release
- `/vonixregister` command
- Basic registration code generation
- Clickable links in chat
- Beautiful formatted messages
- UUID-based account linking
- 10-minute code expiration
- Integration with Vonix.Network platform

### Features
- Player registration from in-game
- Automatic Minecraft avatar linking
- Simple command interface
- Colored chat messages
- Error handling

---

## Upgrade Guide

### From v1.0.0 to v2.0.0

1. **Get your API key**:
   - Login to Vonix admin dashboard
   - Navigate to `/admin/registration`
   - Copy the Registration API Key

2. **Update the mod**:
   - Replace the old JAR with v2.0.0
   - Start server once to generate config

3. **Configure**:
   - Edit `config/vonixregistration-common.toml`
   - Set your API key in the `apiKey` field
   - Update `serverUrl` if using custom domain

4. **Restart server**

5. **Verify**:
   - Check logs for: `✓ API key configured successfully`
   - Test `/vonixregister` command

### Migration Notes

- **No data migration needed**: Player accounts are unaffected
- **Configuration**: Old hardcoded values moved to TOML file
- **Compatibility**: Requires Vonix platform v2.1.0 or newer
- **Backward compatibility**: Not compatible with older Vonix platforms (missing API key support)

---

## Support

- **Issues**: [GitHub Issues](../../issues)
- **Documentation**: [README.md](README.md)
