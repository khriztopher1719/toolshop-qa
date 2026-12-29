# SQL Test Cases — Toolshop

## SQL-001 — Find a product and verify its price

**Objective:** Verify that Combination Pliers exists in the database with a price of USD 14.15, and inspect its recorded stock.

### Preconditions

- The local Toolshop MariaDB service is running in Docker.
- A database client is connected to the `toolshop` database.
- The database contains the reference product Combination Pliers.

### Query

```sql
SELECT id, name, price, stock
FROM products
WHERE name = 'Combination Pliers';
```
### Expected Results

- Exactly one row is returned for Combination Pliers.
- The product price is USD 14.15.
- The result includes the product ID, name, price, and recorded stock.

### Execution

- **Date:** 2026-12-29.
- **Environment:** Local Toolshop MariaDB database running in Docker, accessed through the command-line client from the IntelliJ terminal.
- **Execution type:** Manual SQL query with manual result verification.
- **Actual result:** One row was returned for Combination Pliers, with ID `01M98PNXJ4K799F4NDA8BWRK7G`, price `14.15`, and stock `25`.
- **Status:** Passed.
### Evidence

![SQL-001 query execution](evidence/SQL-001-result.png)

### Query File

[SQL-001 reusable query](../sql/SQL-001-find-product.sql)