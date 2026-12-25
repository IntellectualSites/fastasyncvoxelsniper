# FastAsyncVoxelSniper

[![Join us on Discord](https://img.shields.io/discord/268444645527126017.svg?label=&logo=discord&logoColor=ffffff&color=7389D8&labelColor=6A7EC2)](https://discord.gg/intellectualsites)
[![bStats Servers](https://img.shields.io/bstats/servers/6405)](https://bstats.org/plugin/bukkit/FastAsyncVoxelSniper/6405)
[![Crowdin](https://badges.crowdin.net/e/387f461acd0dfa902cb510bc3da3e0e3/localized.svg)](https://intellectualsites.crowdin.com/fastasyncvoxelsniper)

FastAsyncVoxelSniper is a fork of [VoxelSniper](https://github.com/TVPT/VoxelSniper). It supports newer versions of [Paper](https://papermc.io/) and keeps all features of the original plugin, with optimizations and code cleanup.

## What is FAVS and why should I use it?

FAVS is designed for efficient terrain creation.

- VoxelSniper is the premier long-range map editing tool for Minecraft. It allows you to edit any block that you can see using an arrow (for replacing) and gunpowder (for adding).
- It is best used by those with a strong attention to detail and
  fits a wide array of applications, from making detailed edits to structures with the snipe brush to making massive terraforming jobs a breeze with some earth-shattering soft selection tools.
- FastAsyncVoxelSniper allows you to perform operations asynchronously, so you can let a lot of people perform many voxel
  operations with ease and not hanging your server.
- Simple to set up and use
- Extremely configurable
- Uses minimal CPU/Memory
- Safe for many players to use
- Insanely fast when using the slowest mode
- Hooks into FAWE to utilize its async features and respects the same protection plugins like FAWE.

## Requirements

- A Paper server on 1.21.1 or newer
- [FastAsyncWorldEdit](https://modrinth.com/plugin/fastasyncworldedit)

## Support

If you have any questions or need help with something, please join our Discord server:

[![Join us on Discord](https://discordapp.com/api/guilds/268444645527126017/widget.png?style=banner2)](https://discord.gg/intellectualsites)

## Downloads

Releases are available either on Modrinth or on CurseForge:
- [Modrinth](https://modrinth.com/plugin/fastasyncvoxelsniper/)
- [CurseForge](https://www.curseforge.com/minecraft/bukkit-plugins/favs)

## Documentation

* [Wiki](https://intellectualsites.github.io/fastasyncvoxelsniper-documentation/)
* [Translations](https://intellectualsites.crowdin.com/fastasyncvoxelsniper)
* [Javadocs](https://intellectualsites.github.io/fastasyncvoxelsniper-javadocs/)

## Contributing

Found a bug or want to suggest a feature? Open an issue on the [issue tracker](https://github.com/IntellectualSites/fastasyncvoxelsniper/issues). Pull requests are welcome, please read the [contribution guidelines](https://github.com/IntellectualSites/.github/blob/main/CONTRIBUTING.md) first.

Building FastAsyncVoxelSniper requires Java 25. Run `./gradlew build`, the plugin is then located in `build/libs`.

## Maven Deployment
Releases are published to the central repository, and snapshots are published to the [Central snapshot repository](https://central.sonatype.com/repository/maven-snapshots/).

Replace `VERSION` with the version you want to use.

### Gradle
```kotlin
repositories {
    mavenCentral()
}

dependencies {
    compileOnly("com.intellectualsites.fastasyncvoxelsniper:fastasyncvoxelsniper:VERSION")
}
```

### Maven
```xml
<dependency>
    <groupId>com.intellectualsites.fastasyncvoxelsniper</groupId>
    <artifactId>fastasyncvoxelsniper</artifactId>
    <version>VERSION</version>
    <scope>provided</scope>
</dependency>
```
