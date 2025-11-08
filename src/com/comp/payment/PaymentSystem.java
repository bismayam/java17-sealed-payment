package com.comp.payment;

public class PaymentSystem {
    public static void main(String[] args) {
        Payment credit = new CreditCardPayment("1234567812345678");
        Payment cash = new CashPayment();

        credit.process(150.00);
        cash.process(200.00);
    }
}

