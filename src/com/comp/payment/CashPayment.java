package com.comp.payment;

non-sealed class CashPayment implements Payment {
    @Override
    public void process(double amount) {
        System.out.println("Received cash payment of INR " + amount);
    }
}

