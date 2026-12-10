# Bank Branch System

A Java Data Structures project for managing bank accounts and teller requests. The application uses four manually implemented structures: a singly linked list, a circular queue, an array stack, and a fixed-size transaction array.

## Features

- Open, view, and close customer accounts.
- Add deposit and withdrawal requests to the teller queue and serve the next request.
- Check account balances and search transactions by account or transaction number.
- Undo the latest transaction and keep reversed transactions in the log.
- Use the dashboard to review branch totals, the waiting line, and recent transactions.
- Run either the console menu or the Swing graphical interface.

The graphical interface is written with Java Swing and calls the existing `Bank` methods. The linked list, queue, stack, and transaction log remain the project's own data structures. The interface does not use JavaFX or external GUI libraries.

## Run

Install a JDK, then open a terminal in the folder containing the Java files:

```text
javac *.java
java BankGUI
```

To run the console menu instead, use `java Main`.

In Apache NetBeans, create a **Java Project with Existing Sources**, select this folder as the source folder, then choose `BankGUI` as the main class. `Main` remains available for the console version.

## Project files

The Java classes are kept together in the default package so the project opens and runs easily in NetBeans without adding package or build-system concepts to the course work.

| File | Responsibility |
| --- | --- |
| `Bank.java` | Connects account, queue, stack, and transaction operations. |
| `Account.java`, `AccountNode.java`, `AccountList.java` | Account data and the linked list. |
| `Request.java`, `TellerQueue.java` | Customer requests and the circular teller queue. |
| `Transaction.java`, `UndoStack.java` | Transaction data and undo history. |
| `TransactionLog.java` | Fixed-size transaction history and searches. |
| `Main.java`, `AdminMenu.java`, `CustomerMenu.java`, `FindTransactionMenu.java`, `Input.java` | Console menus and input. |
| `BankGUI.java` | Swing dashboard. |
| `Config.java` | Capacities and starting numbers. |

## Before final submission

The seven team-member names and IDs in the Java-file comments are intentionally pending. The separate two-page complexity report is also pending and will be added later.

