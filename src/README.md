# NoFallDamagePlugin

A PaperMC plugin that cancels fall damage for players, except in disabled worlds.

## Features
- Cancels fall damage for all players by default.
- Players with the `nofalldamage.bypass` permission still take fall damage.
- Disable the plugin in specific worlds via `config.yml`.
- Reload the configuration without restarting the server.

## Installation
1. Compile the plugin or download the JAR.
2. Place it in your server's `plugins` folder.
3. Configure `config.yml` if needed.
4. Start the server.

## Configuration (`config.yml`)
```yaml
enabled: true
disabled-worlds:
  - world_nether
  - world_the_end
