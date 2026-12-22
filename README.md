# Smart Event Ticketing & Reservation System

SETS is a Java console demonstration of event ticket pricing and booking workflows using object-oriented programming and SOLID principles. It includes in-memory booking storage, interchangeable discounts and refund policies, and simulated payment and notification channels.

## Features

- Concert, conference and sports match ticket pricing
- Booking creation, item quantities and percentage or fixed discounts
- Cash, card and wallet payment implementations
- Full and half refund policies
- Console-based email and SMS notifications
- Booking lookup and cancellation

Payment and notification implementations are demonstrations. They do not connect to external payment or messaging services.

## Project structure

```text
src/
  Main.java
  model/          Events, customers and bookings
  discount/       Discount strategies
  payment/        Payment and refund interfaces and implementations
  refund/         Refund policies
  notification/   Console notification channels
  repository/     In-memory booking storage
  service/        Booking workflow coordination
  exception/      Booking and payment exceptions
docs/
  OOP_AND_SOLID.md
```

## Build and run

Install a Java Development Kit (JDK) and ensure `javac` and `java` are on your PATH. From the repository root, use the following commands in Bash.

```bash
mkdir -p out
javac -d out $(find src -name '*.java')
java -cp out Main
```

On Windows PowerShell

```powershell
New-Item -ItemType Directory -Force out | Out-Null
$files = Get-ChildItem src -Recurse -Filter *.java | Select-Object -ExpandProperty FullName
javac -d out $files
java -cp out Main
```

## Demonstration scenarios

The main class runs three console scenarios.

1. A normal booking with a percentage discount, card payment and full refund.
2. A booking using a wallet, SMS notifications and a half refund.
3. A payment declined because the wallet balance is insufficient.

These scenarios print their outcomes to the console. They are demonstrations rather than automated unit tests.

## Design

The project uses abstract classes, interfaces, inheritance and polymorphism. See [OOP and SOLID](docs/OOP_AND_SOLID.md) for examples from the implementation.

## Contributors

- Noor Ahmed
- Mina Nasr
- Mina Medhat
- Nabil Adel
- Nasser Mostafa

## License

This project is licensed under the [MIT License](LICENSE).
