# Krazy Pugilists

A 2D fighting game for two players sharing one keyboard. Pick a fighter, then
move, block and attack until one player's health runs out.

Original version: [Java-OOP-PC-Fighting-Game](https://github.com/stelmirachi/Java-OOP-PC-Fighting-Game)

## Status 

In development. The features above describe the game I'm building towards; the
current version is the project foundation.

This is a from-scratch rebuild of a university group project, where I wrote most
of the original JavaFX code. I'm rebuilding it in libGDX to fix its design
problems, such as movement speed that depended on frame rate, and to make it
playable in the browser as well as on desktop

## Tech stack

- Java 17
- libGDX (desktop: LWJGL3, web: TeaVM)
- Gradle

## How to run

Requires JDK 21.

Desktop:

```
./gradlew lwjgl3:run
```

Browser, then open http://localhost:8080:

```
./gradlew teavm:gdx_teavm_web_js_run
```

On Windows, use `.\gradlew.bat` instead of `./gradlew`.

## Project structure

- `core`: game logic and rendering shared by every platform
- `lwjgl3`: desktop launcher for Windows, macOS and Linux
- `teavm`: web launcher that compiles the game to run in the browser