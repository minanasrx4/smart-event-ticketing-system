# OOP and SOLID

| Concept | Example in this project |
| --- | --- |
| Encapsulation | Model classes keep state in fields and validate values in constructors and setters. |
| Inheritance | Concert, Conference and SportsMatch extend Event. |
| Abstraction | Event declares calculateTicketPrice for subclasses to implement. |
| Polymorphism | BookingItem calculates a subtotal through the Event reference. |
| Single responsibility | Discount strategies calculate discounted totals, while the repository stores bookings. |
| Open/closed | New DiscountStrategy or RefundPolicy implementations can be added through their interfaces. |
| Liskov substitution | Event subclasses provide their own ticket price through the common Event contract. |
| Interface segregation | CashPayment implements Payable only, while card and wallet payments also implement Refundable. |
| Dependency inversion | BookingService receives repository, refund policy and notification abstractions. |
