# Banking Management System (Core Java + JavaFX + PostgreSQL)

Enterprise-style desktop project demonstrating Core Java depth with MVC architecture.

## Tech Stack
- Core Java
- JavaFX (FXML + Controllers)
- PostgreSQL
- JDBC

## Implemented Scope
### User roles
- Admin
- Customer

### Admin features
- Create customer account
- View all customers
- Block / activate customer account
- View transaction history of any customer

### Customer features
- Login
- View account details
- Deposit money
- Withdraw money
- Transfer money
- View transaction history
- Logout

## Core Java Concepts Demonstrated
- OOP: entity and service layers
- Collections: customer/transaction lists
- Exception handling: validation and DB failures
- Custom exception: `InsufficientBalanceException`
- Multithreading/synchronization: transfer lock for safe transfer operations
- JDBC: DAO layer with transactions and rollback
- JavaFX: FXML-driven UI and controllers
- MVC: clear package separation (`model`, `dao`, `service`, `controller`, `view`)

## Project Structure
- `/Users/amandeepsingh/Developer/git-repos/banking-system/src/com/bankingsystem/model`
- `/Users/amandeepsingh/Developer/git-repos/banking-system/src/com/bankingsystem/dao`
- `/Users/amandeepsingh/Developer/git-repos/banking-system/src/com/bankingsystem/service`
- `/Users/amandeepsingh/Developer/git-repos/banking-system/src/com/bankingsystem/controller`
- `/Users/amandeepsingh/Developer/git-repos/banking-system/src/com/bankingsystem/view`
- `/Users/amandeepsingh/Developer/git-repos/banking-system/src/sql/schema.sql`

## Database Setup
1. Create schema/tables:
   - Ensure database `institute_db` exists in PostgreSQL.
   - Run `/Users/amandeepsingh/Developer/git-repos/banking-system/src/sql/schema.sql` in PostgreSQL.
2. Update DB credentials in:
   - `/Users/amandeepsingh/Developer/git-repos/banking-system/src/com/bankingsystem/config/DatabaseConfig.java`

Default admin from script:
- Username: `admin`
- Password: `admin123`

## Dependencies Required
- JavaFX SDK (matching your JDK)
- PostgreSQL JDBC driver (`postgresql` jar)

Place jars in `/Users/amandeepsingh/Developer/git-repos/banking-system/lib` and configure classpath/module-path in VS Code launch settings.

## Run
Main class:
- `com.bankingsystem.App`

If you run via CLI, include JavaFX modules and PostgreSQL jar in classpath/module-path.

## Next Step Suggestions
- Add password hashing (BCrypt)
- Add statement download/export (CSV/PDF)
- Add JUnit tests for service layer
- Add audit logs and role-based permissions expansion
