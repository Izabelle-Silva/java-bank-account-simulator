## JAVA BANK ACCOUNT SIMULATOR

[English](README.md) | [Español](README.es.md)

A simple command-line bank account simulator developed in Java to practice core programming concepts and Object-Oriented Programming (OOP).

This project allows users to create a bank account, check account information, view the current balance, make deposits, withdraw money, and interact with the application through a console menu.

## FEATURES

- Create a bank account
- Store account holder information
- Store account and branch numbers
- Display account details
- Check the current balance
- Deposit money
- Withdraw money
- Prevent withdrawals greater than the available balance
- Validate invalid deposit and withdrawal amounts
- Interactive command-line menu
- Exit the application safely

## TECHNOLOGIES

- Java 21
- Object-Oriented Programming (OOP)
- Java Scanner
- Conditional Statements
- Switch Statements
- Loops
- Methods
- Constructors
- Encapsulation

## PROJECT STRUCTURE

java-bank-account-simulator/

src/

Main.java

BankAccount.java

.gitignore

README.md

README.es.md

## MAIN CONCEPTS PRACTICED

This project was created to practice fundamental Java concepts, including:

- Classes and objects
- Constructors
- Encapsulation
- Private attributes
- Methods
- Variables and data types
- Conditional logic
- Switch statements
- Do-while loops
- User input with Scanner
- Object creation
- Method calls
- Basic business rules
- Input validation

The `Main` class is responsible for interacting with the user through the command line, while the `BankAccount` class contains the account information and banking operations.

This separation helps demonstrate basic Object-Oriented Programming principles and separation of responsibilities.

## HOW TO RUN

Make sure Java 21 or later is installed on your machine.

Clone the repository:

git clone https://github.com/Izabelle-Silva/java-bank-account-simulator.git

Navigate to the project directory:

cd java-bank-account-simulator

Run the application:

java src/Main.java

## EXAMPLE

When the application starts, the user is asked to provide the account information.

Example:

Account holder name: Izabelle

Account number: 0089

Branch number: 0087

Initial balance: € 500.00

After creating the account, the following menu is displayed:

===== MENU =====

1 - Account details

2 - Check balance

3 - Deposit

4 - Withdraw

5 - Exit

Choose an option:

The user can select an option to view account details, check the current balance, make deposits, withdraw money, or exit the application.

## BUSINESS RULES

The application implements simple banking rules.

Deposits must have a value greater than zero.

Withdrawals must have a value greater than zero.

A withdrawal cannot be completed if the requested amount is greater than the available account balance.

When an invalid operation is attempted, the application displays an appropriate message without changing the account balance.

## LEARNING OBJECTIVES

The main objective of this project is to strengthen my understanding of Java fundamentals and Object-Oriented Programming through a simple practical application.

The project focuses on writing organized Java code, separating responsibilities between classes, implementing basic business rules, and creating an interactive console application.

## FUTURE IMPROVEMENTS

Possible improvements for future versions include:

- Exception handling
- Improved input validation
- Transaction history
- Multiple bank accounts
- Transfer operations between accounts
- Unit tests
- Maven project structure
- Database integration
- REST API development with Spring Boot

These improvements are intentionally not included in the current version because this project focuses on Java fundamentals and basic Object-Oriented Programming.

## PURPOSE

This project is part of my Java learning journey and was developed to strengthen my knowledge of Java fundamentals and Object-Oriented Programming.

It represents an initial step in building a Java development portfolio.

Future projects will progressively explore more advanced concepts such as Collections, exception handling, automated testing, Maven, databases, REST APIs, and Spring Boot.

## AUTHOR

Developed by Izabelle Silva.