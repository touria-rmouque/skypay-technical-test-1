# Skypay – Technical Test 1: Banking Service

This project is an implementation of the Technical Test 1 provided by Skypay.  
The goal is to create the core functionalities of a basic banking system:
- Deposit money  
- Withdraw money  
- Print a bank statement  

The solution strictly follows the requirements and the public interface provided in the test.

---

## Requirements Implemented
- A class `Account` that implements the interface `AccountService`
- Support for deposits and withdrawals
- Storage of operations using an internal list of transactions
- Printing the bank statement from most recent to oldest
- Handling invalid inputs (negative amounts, insufficient balance, etc.)
- No use of repositories (only in-memory lists as required)

---

## Project Structure
src
├── AccountService.java
├── Account.java
├── Transaction.java
└── Main.java

---

## Classes Description

### **`AccountService`**
Provided interface (not modified).  
Defines the required methods:
- `deposit(int amount)`
- `withdraw(int amount)`
- `printStatement()`

### **`Transaction`**
Represents a single banking operation:
- amount  
- operation date  
- resulting balance  

### **`Account`**
Implements the banking logic:
- Stores balance and transactions
- Allows setting the date for each operation
- Validates inputs
- Prints the bank statement in reverse chronological order

---

## Example Execution

In `Main.java`, the following script runs the acceptance test:

```java
account.setOperationDate(df.parse("10-01-2012"));
account.deposit(1000);

account.setOperationDate(df.parse("13-01-2012"));
account.deposit(2000);

account.setOperationDate(df.parse("14-01-2012"));
account.withdraw(500);

account.printStatement();

