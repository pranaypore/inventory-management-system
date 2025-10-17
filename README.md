# Inventory Management System

This is a simple Inventory Management System built with Java and MySQL using JDBC.

## Features

- Connects to a MySQL database using JDBC
- Manages inventory data (add, update, delete, view)
- Example database schema provided

## Project Structure

```
├── src/
│   └── InventoryManagement.java      # Main Java source file
├── bin/
│   └── InventoryManagement.class     # Compiled Java class
├── lib/
│   └── mysql-connector-j-9.4.0.jar   # MySQL JDBC driver
├── inventory_db.sql                  # SQL file for database schema
```

## Prerequisites

- Java Development Kit (JDK) installed
- MySQL server installed and running
- MySQL JDBC driver (`mysql-connector-j-9.4.0.jar`)

## Setup Instructions

1. **Clone or download the project.**

2. **Set up the database:**
   - Import the `inventory_db.sql` file into your MySQL server to create the required database and tables.

3. **Compile the Java source:**
   ```bash
   javac -cp lib\mysql-connector-j-9.4.0.jar -d bin src\InventoryManagement.java
   ```

4. **Run the application:**
   ```bash
   java -cp "bin;lib\mysql-connector-j-9.4.0.jar" InventoryManagement
   ```

## Configuration

- Update the database connection details (URL, username, password) in `InventoryManagement.java` as needed.

## License

This project is for educational purposes.