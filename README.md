# Java-Day-91-Payment-Gateway-Strategy
# Java Day 91 – Strategy-Based Payment Gateway

## Description
A Java application that simulates a payment gateway using the Strategy Design Pattern. It supports UPI, credit card, and wallet payment methods.

## File
- `Main.java`

## Concepts Used
- Strategy Design Pattern
- Interfaces
- Polymorphism
- Encapsulation
- Object-Oriented Programming

## Features
- Supports multiple payment strategies.
- Processes UPI payments.
- Simulates credit card payments.
- Checks wallet balance.
- Rejects payments with insufficient wallet balance.
- Confirms successful orders.

## How to Compile
```bash
javac Main.java
```

## How to Run
```bash
java Main
```

## Learning Outcome
Learned how the Strategy Design Pattern makes it possible to switch between different payment methods without changing the checkout logic.

## Note
This is an educational payment simulation. It does not connect to real banking services or process actual transactions. Production financial applications should use BigDecimal for monetary calculations.
