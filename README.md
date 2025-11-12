#  Java 17 Sealed Interface Demo — Payment System

This project demonstrates the **Java 17 sealed interface** feature using a simple payment system example.

## Features Demonstrated
- **Sealed interfaces**: Restrict which classes can implement an interface.
- **`permits` clause**: Explicitly lists allowed subclasses.
- **`final` and `non-sealed` classes**: Control subclassing behavior.
- Uses standard **Java 17** syntax — no frameworks needed.

---

## 📁 Folder Structure

```bash
java17-sealed-payment/
├── README.md
└── src/
    └── com/
        └── comp/
            └── payment/
                ├── Payment.java
                ├── CreditCardPayment.java
                ├── CashPayment.java
                └── PaymentSystem.java

```
