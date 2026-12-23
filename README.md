# 🎉 Creeper Confetti

A Minecraft Fabric mod that turns creeper explosions into a party. Instead of blowing up your house, a creeper spins, floats into the air, screams like a goat and bursts into fireworks.

## Features

- No block damage from creeper explosions
- Spinning, floating animation with sparks
- Colorful firework burst
- Screaming goat sound

## Requirements

| Item | Version |
|---|---|
| Minecraft (Java Edition) | 26.3 |
| Fabric Loader | For 26.3 |
| Fabric API | For 26.3 |
| Java | 25 |

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/) for Minecraft 26.3.
2. Download [Fabric API](https://modrinth.com/mod/fabric-api).
3. Download the Creeper Confetti `.jar` from this repository's **Releases** page.
4. Put both files in your `mods` folder (on Windows: `%appdata%\.minecraft\mods`).
5. Start the game with the Fabric profile.

## How to use

Meet a creeper in Survival mode and let it get close. Then enjoy the show.

## Building from source

You need JDK 25. In the project folder, run:

```
.\gradlew build
```

On Mac or Linux, use `./gradlew build`. The jar is created in `build/libs` (use the one without `-sources`).

To start a test game:

```
.\gradlew runClient
```

## Customizing

Edit `CreeperMixin.java`:

| Change | What to edit |
|---|---|
| Animation length | `30` (20 ticks = 1 second) |
| Spin speed | `35` |
| Float speed | `0.12` |
| Burst shape | `LARGE_BALL` |
| Colors | The `colors` list |
| Sound | `GOAT_SCREAMING_AMBIENT` |

## License

See the [LICENSE](LICENSE) file.
