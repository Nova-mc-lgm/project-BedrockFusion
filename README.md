# Bedrock Fusion — Android starter

Prototype 0.1.0 for an Android Bedrock companion launcher.

## What works in this starter

- Native Android app shell built with Kotlin and Jetpack Compose.
- Detects the standard Minecraft Bedrock Android package `com.mojang.minecraftpe`.
- Launches Minecraft through Android's public package-launch intent when installed.
- Displays planned FPS, shader, and extension modules.

## What does not work yet

- It does not modify Minecraft or inject code into it.
- It does not replace RenderDragon or change Minecraft's renderer.
- It does not load Java Iris shader packs yet.
- It does not load arbitrary `.so`, `.mcmod`, or `.levimod` files.
- It does not promise support for unofficial/repackaged APKs.
- Vulkan/OpenGL are not wired into Minecraft by this launcher.

## Build

1. Install Android Studio with Android SDK 35 and JDK 17.
2. Open this folder in Android Studio.
3. Let Gradle sync.
4. Build > Build Bundle(s) / APK(s) > Build APK(s).

The resulting debug APK is under `app/build/outputs/apk/debug/`.

## Download a built APK

The GitHub Actions workflow builds the debug APK on pushes to `main` and can also
be started manually from the repository's **Actions** tab. After a successful
run, open the run summary and download the `Bedrock-Fusion-debug-apk` artifact.
The artifact is a debug build for testing, not a Play Store release.

## Package detection

The starter checks the standard Android package name. Some modified distributions use a different package ID, so they will not be detected by this initial build.

## Next engineering milestones

1. Add a device capability screen (GPU, Vulkan support, GLES version, ABI).
2. Add a shader ZIP importer and metadata inspector only.
3. Define a safe plugin manifest and permission model.
4. Build a standalone shader compatibility research module.
5. Investigate supported, lawful integration points before attempting any game-renderer integration.
