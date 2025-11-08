package com.comp.payment;

sealed interface Payment permits CreditCardPayment, CashPayment {
    void process(double amount);
}

