# Calculator

![Java](https://img.shields.io/badge/Java-21+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/Status-In%20Progress-yellow?style=for-the-badge)
![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=for-the-badge)

A Java-based calculator application designed to perform basic arithmetic operations and advanced mathematical calculations.

This project is part of my [Java Projects](../../README.md) repository, where I develop applications to strengthen my programming skills and explore Java development.

---

## Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Supported Operations](#supported-operations)
- [Technologies](#technologies)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Concepts Practiced](#concepts-practiced)
- [Future Improvements](#future-improvements)
- [Author](#author)
- [License](#license)

---

## Overview

The Calculator is a beginner-friendly Java application that allows users to perform mathematical operations through an interactive interface.

The project starts with basic arithmetic operations and progressively introduces more advanced mathematical functionalities.

Its main purpose is to practice Java fundamentals, improve problem-solving skills, and understand how to organize a Java application using multiple classes.

---

## Features

- Perform basic arithmetic calculations.
- Execute advanced mathematical operations.
- Handle user input.
- Validate mathematical expressions and inputs.
- Handle invalid operations and division by zero.
- Display calculation results.
- Interactive menu-based interface.
- Store previous calculation and results

---

## Supported Operations

### Basic Operations

| Operation | Symbol | Description |
|---|---|---|
| Addition | `+` | Adds two numbers. |
| Subtraction | `-` | Subtracts two numbers. |
| Multiplication | `*` | Multiplies two numbers. |
| Division | `/` | Divides two numbers. |
| Modulo | `%` | Returns the remainder of a division. |

### Advanced Operations

| Operation | Symbol | Description |
|---|---|---|
| Power | `^` | Calculates the power of a number. |
| Square | `²` | Calculates the square power of a number. |
| Cubic | `³` | Calculates the cubic power of a number. |
| Square Root | `√` | Calculates the square root. |
| Absolute Value | `abs()` | Returns the absolute value. |
| Factorial | `!` | Calculates the factorial of a number. |
| Exponential | `e` | Exponential of a number. |
| Logarithm | `ln()` | Logarithm of a number. |
| GCD | `GCD()` | Great Common Divider of two numbers. |
| LCM | `LCM()` | Least Common Multiple of two numbers. |
| Permutation | `P` | Permutation of two numbers. |
| Combination | `C` | Combination of two numbers. |

### Trigonometric Operations

| Operation | Function | Description |
|---|---|---|
| Sine | `sin(x)` | Calculates the sine. |
| Cosine | `cos(x)` | Calculates the cosine. |
| Tangent | `tan(x)` | Calculates the tangent. |
| Secant | `sec(x)` | Calculates the secant. |
| Cosecant | `csc(x)` | Calculates the cosecant. |
| Cotangent | `cot(x)` | Calculates the cotangent. |
| Arcsine | `arcsin(x)` | Calculates the inverse of sine. |
| Arccosine | `arccos(x)` | Calculates the inverse of cosine. |
| Arcctangent | `arctan(x)` | Calculates the inverse of tangent. |
| Arcsecant | `arcsec(x)` | Calculates the inverse of secant. |
| Arccosecant | `arccsc(x)` | Calculates the inverse of cosecant. |
| Arccotangent | `arccot(x)` | Calculates the inverse ofs cotangent. |

*Note: Operations will be implemented progressively as the project develops.*

---

## Technologies

| Technology | Purpose |
|---|---|
| Java 21+ | Main programming language. |
| IntelliJ IDEA | Development environment. |
| Git | Version control. |
| GitHub | Source code hosting. |

---

## Project Structure

```text
01-Calculator/
│
├── src/
│   └── main/
│       └── java/
│           ├── Main.java
│           ├── Calculator.java
│           ├── BasicOperations.java
│           ├── AdvancedOperations.java
│           ├── TrigonometricOperations.java
│           └── CalculationHistory.java
│
└── README.md
```

### Class Responsibilities

| Class | Responsibility |
|---|---|
| `Main.java` | Application entry point and user interaction. |
| `Calculator.java` | Coordinates calculator operations. |
| `BasicOperations.java` | Implements basic arithmetic operations. |
| `AdvancedOperations.java` | Implements advanced mathematical operations. |
| `TrigonometricOperations.java` | Implements trigonometric functions. |
| `CalculationHistory.java` | Create a history for previous operations. |

---

## Getting Started

### Prerequisites

Before running the application, make sure you have:

- Java Development Kit (JDK) 21 or newer.
- IntelliJ IDEA or another Java IDE.
- Git (optional, for cloning the repository).

### Clone the Repository

```bash
git clone https://github.com/abdourhd/Java-Projects.git
```

Navigate to the Calculator directory:

```bash
cd "java-projects/Easy Projects/01-Calculator"
```

### Run the Application

**Using IntelliJ IDEA:**

1. Open the `01-Calculator` directory in IntelliJ IDEA.
2. Locate `Main.java`.
3. Open the file.
4. Click the green Run button next to the `main()` method.

**Using the Terminal:**

Compile the source files:

```bash
javac -d out src/main/java/*.java
```

Run the application:

```bash
java -cp out Main
```

---

## Concepts Practiced

This project helps practice the following Java concepts:

- Variables and Data Types.
- Operators and Expressions.
- Conditional Statements (`if`, `switch`).
- Loops (`for`, `while`).
- Methods and Parameters.
- Classes and Objects.
- Encapsulation.
- Static Methods.
- Exception Handling.
- User Input with `Scanner`.
- Mathematical Functions using `Math`.

---

## Future Improvements

Planned improvements for this project:

- [x] Implement basic arithmetic operations.
- [x] Implement advanced mathematical operations.
- [x] Add trigonometric functions.
- [x] Implement input validation.
- [x] Handle mathematical exceptions.
- [x] Add calculation history.
- [x] Allow users to perform multiple calculations without restarting.
- [ ] Implement expression parsing (e.g., `5 + 3 * 2`).
- [ ] Develop a graphical user interface using JavaFX.
- [ ] Add unit tests using JUnit.

---

## Author

**Abdou**

Computer Science Student | Aspiring Software Engineer

- GitHub: [@abdourhd](https://github.com/abdourhd)
- Main Repository: [Java Projects](../../README.md)

---

## License

This project is licensed under the MIT License. See the [LICENSE](../../LICENSE) file for details.

---

⭐ If you find this project interesting, consider giving the repository a star!

*One project at a time, one concept at a time.*