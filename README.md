# Java_Calculator_GUI

A simple calculator in Java, with a GUI. Type two numbers, choose an operation and read the result.

| Dark theme | Light theme | Errors |
|---|---|---|
| ![Calculator in the dark theme showing 12 + 30 = 42](docs/screenshots/dark.png) | ![Calculator in the light theme showing 7.5 × 6 = 45](docs/screenshots/light.png) | ![Calculator with error messages next to two invalid fields](docs/screenshots/errors.png) |

The interface is in Italian.

## Features

- Addition, subtraction, multiplication and division
- Exact decimal arithmetic: `0.1 + 0.2` is `0.3`
- Dot or comma as decimal separator, and scientific notation such as `1e6`
- Error messages next to the field to correct
- Dark and light themes

## Requirements

- Java 21 or later (Java 25, the latest LTS release, is recommended)
- [Maven](https://maven.apache.org/) 3.9 or later, only to build

## Build and run

```bash
mvn package
java -jar target/calculator.jar
```

The jar contains everything it needs and can be copied elsewhere.

In IntelliJ IDEA, open the folder as a Maven project and run `Main`.

## Usage

1. Type the two numbers. Thousands separators are not accepted.
2. Click `+`, `−`, `×` or `÷`.
3. Press Enter to repeat the highlighted operation, for example after changing a number.

**Copia** copies the result. The button at the top right switches theme; the application always starts with the dark one.

Results that are not whole numbers are rounded to 16 significant digits, whole numbers to 34.

## Development

```bash
mvn test
```

| File | Purpose |
|---|---|
| `Operation` | The four operations |
| `DecimalText` | Reads and formats numbers |
| `CalculatorPanel`, `NumberField` | The interface |
| `CalculatorFrame`, `Main` | The window and the entry point |
| `Theme` and `themes/*.properties` | The two themes and their colors |

Built with Swing, [FlatLaf](https://www.formdev.com/flatlaf/) and [JUnit](https://junit.org/).
