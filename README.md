h# Fireclient

Fireclient — lightweight Minecraft client mod for 1.21 inspired by Lunar and Feather. Provides a small HUD, keybinds, and a simple capes store UI. This initial version is client-side only and explicitly excludes any cheat or exploit features.

Installation

1. Install a Fabric-compatible Minecraft 1.21 client.
2. Copy the built `fireclient-0.1.0.jar` into your `mods` folder.

Building

On macOS with JDK 17 installed, run:

```bash
./gradlew build
```

If `./gradlew` is not executable or the wrapper JAR is missing, generate the wrapper locally (requires Gradle installed once):

```bash
# install gradle (if needed)
brew install gradle
# generate wrapper JAR
gradle wrapper
./gradlew build
```

CI and publishing

This repository contains a GitHub Actions workflow `.github/workflows/ci.yml` that builds the mod and deploys the `site/` folder to `gh-pages` on pushes to `main`.

To push the current folder to GitHub from your machine, run:

```bash
chmod +x scripts/push_to_github.sh
./scripts/push_to_github.sh git@github.com:Hajazmuslimmc/Fireclient.git main
```

On GitHub, ensure the repository's Pages settings serve from the `gh-pages` branch (or the workflow's deployment will create the branch automatically).

License

MIT — see `LICENSE`.
