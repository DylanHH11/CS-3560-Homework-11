# CS-3560-Homework-11

This homework implements the State and Chain of Responsibility
design patterns for a vending machine.

The vending machine has three states: IdleState,
WaitingForMoneyState, and DispensingSnackState.

The chain of responsibility is ordered as follows:

Coke -> Pepsi -> Cheetos -> Doritos -> KitKat -> Snickers

The machine dispenses snacks when enough money is inserted and
the snack is available. If a snack is sold out, the money is
refunded.

All prices and money are in cents.

State transitions:

    Idle -> WaitingForMoney: Snack selected
    WaitingForMoney -> WaitingForMoney: Insufficient money
    WaitingForMoney -> DispensingSnack: Sufficient money
    DispensingSnack -> Idle: Snack dispensed or money refunded

Run tests:

    mvn clean test

Run test suite:

    mvn -Dtest=HomeworkSuite test

Run driver:

    mvn compile
    java -cp target/classes vending.VendingDriver
