# Architecture Overview

This Project follows layered architecture:

1. Model Layer
-Account
-SavingsAccoungt
-CurrentAccount
-FixedDepositAccount

2. Factory Layer
-AccountFactory (Create amount based on type)

3. Service Layer
-BankingService(Business logic)

4. Exception Layer
-InsufficientBalanceException

5. Test Layer
-JUnit test cases