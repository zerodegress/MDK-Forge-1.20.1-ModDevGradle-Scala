
Installation information
=======

This template repository provides a **Scala 3** mod development environment for **Minecraft Forge 1.20.1** using [ModDevGradle Legacy](https://github.com/neoforged/ModDevGradle).

Simply create a new repository from this template by following the instructions provided by [GitHub](https://docs.github.com/en/repositories/creating-and-managing-repositories/creating-a-repository-from-a-template).

Once you have your clone, open the repository in IntelliJ IDEA (recommended) with the Scala plugin installed.

If at any point you are missing libraries in your IDE, or you've run into problems, run `./gradlew --refresh-dependencies` to refresh the local cache, or `./gradlew clean` to reset everything (this does not affect your code).

Scala Setup
===========

This template uses:
- **Scala 3.3.1** with [ScalaFmt](https://scalameta.org/scalafmt/) for code formatting
- **[Cats](https://typelevel.org/cats/)** (2.10.0-kotori) for functional programming - compile-time only
- **[ScalableCatsForce](https://www.curseforge.com/minecraft/mc-mods/scalable-cats-force)** (3.3.1-build-0) as the Scala language provider - runtime dependency

Note: The `@Mod` annotation on Scala classes is supported by ScalableCatsForce, which provides the `kotori_scala` language provider at runtime.

Mapping Names
============
The MDK is configured to use Parchment mappings for human-readable parameter names. See [ParchmentMC](https://parchmentmc.org/) for details.

MDG Legacy
==========
This template uses [ModDevGradle Legacy](https://github.com/neoforged/ModDevGradle). Documentation can be found [here](https://github.com/neoforged/ModDevGradle/blob/main/LEGACY.md).

Additional Resources
==========
- Community Documentation: https://docs.neoforged.net/
- Forge 1.20.1 Docs: https://docs.minecraftforge.net/en/1.20.1/
- NeoForged Discord: https://discord.neoforged.net/
- Scala Language Provider (SLP): https://github.com/Kotori316/SLP
