
# Auto Loan Calculator

A JavaFX desktop application for calculating vehicle loan payments, managing customer and vehicle information, and generating amortization schedules.

## Features

- User registration and login.
- Customer and vehicle information management with input validation.
- Fixed-rate loan payment calculations.
- Weekly, bi-weekly, and monthly payment options.
- Saving and retrieving loan estimates.
- Amortization schedules displaying principal, interest, and remaining balance.

## Technologies

- Java
- JavaFX
- FXML

## Architecture

- **Model-View-Controller (MVC):** Separates application data, user interfaces, and controller logic.
- **Manual Dependency Injection:** Centralizes dependency initialization and provides controllers with the required services and repositories.
- **Repository Pattern:** Separates data management from application logic.
- **JavaFX Properties and Bindings:** Synchronizes model data with UI components.
- **Interfaces and Encapsulation:** Separates loan calculation logic from its implementation.

## UML Class Diagram

![UML Class Diagram](docs/uml-diagram.png)

## Screenshots

![Loan Calculator](docs/screenshots/loan-calculator.png)

## Project Background

Developed independently as part of an academic project at Seneca Polytechnic, with a focus on object-oriented programming, software architecture, and desktop application development.

## Limitations

User accounts and saved loan estimates are stored in memory and are not retained after the application closes.
