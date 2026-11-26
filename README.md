# Iran Air Reservation CLI

A command-line airline reservation and flight management application written in Java. It supports user registration and authentication, random flight schedule generation, multi-criteria flight search, and ticket booking backed by fixed-length binary records via `RandomAccessFile`.

## Features

- **User Authentication:** Sign up with username uniqueness validation and log in to an existing account.
- **Automated Schedule Generation:** Generates 20 unique domestic flights across Iranian cities (`Tehran`, `Mashhad`, `Shiraz`, `Esfahan`, `Yazd`, `Qom`) with randomized days, departure times, and flight IDs.
- **Sequential Flight Search:** Filter available flights step-by-step by origin, destination, day of week, and departure hour.
- **Ticket Booking & History:** Purchase flights with duplicate-booking prevention and view all tickets booked under the active user account.
- **Fixed-Record File Persistence:** Stores flight and user records in binary files (`All-Flights.txt` and `All-Users.txt`) using fixed-width byte offsets.
- **ANSI Colored CLI:** Uses custom terminal color formatting for menus, prompts, confirmations, and error alerts.

## Project Structure

```text
iran-air-reservation-cli/
├── .gitignore
├── README.md
└── src/
    ├── Color.java             # ANSI escape codes for terminal styling
    ├── Data.java              # Singleton managing record sizes and flight persistence
    ├── Error.java             # Centralized formatted error messages
    ├── ExistRecordsNum.java   # Helper model tracking matching search record indices
    ├── FilePath.java          # Cross-platform file path resolution
    ├── Flight.java            # Flight entity model and formatted table output
    ├── FlightGenerator.java   # Unique random flight schedule generator
    ├── Main.java              # Application entry point
    ├── Menu.java              # Interactive CLI menus, search, and file I/O logic
    ├── Message.java           # Centralized formatted status and welcome prompts
    └── User.java              # User entity model and booked flight array
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 11 or higher

### Compile and Run

```bash
javac -d out src/*.java
java -cp out Main
```

> **Note:** On first launch, `All-Flights.txt` and `All-Users.txt` are created automatically in the working directory. Start by selecting `1-Sign Up` to create a user account, then log in to search and book flights.
