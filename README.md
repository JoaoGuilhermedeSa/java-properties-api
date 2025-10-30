# Game Settings API

A simple Java project that demonstrates how to use the `java.util.Properties` API to manage game settings.

## Features

*   Create, read, and store game settings (difficulty, volume, resolution).
*   Read system properties.
*   The location of the settings file is configurable.

## How to Run

This project uses Maven for dependency management and building.

### Prerequisites

*   Java 17 or higher
*   Maven

### Compilation

To compile the project, run the following command in the project's root directory:

```bash
mvn clean install
```

### Execution

To run the application, use the following command:

```bash
java -cp target/game-settings-api-1.0-SNAPSHOT.jar com.gamesettings.api.Main
```

By default, the application will create a `settings.properties` file in the project's root directory.

To specify a different location for the settings file, you can use the `game.settings.dir` system property. For example:

```bash
java -Dgame.settings.dir=/path/to/your/config -cp target/game-settings-api-1.0-SNAPSHOT.jar com.gamesettings.api.Main
```

## How to Test

To run the unit tests, use the following command:

```bash
mvn test
```
