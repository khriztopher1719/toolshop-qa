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

## SQL-002 — Filter products by price and sort the results

**Objective:** Retrieve products priced between USD 10 and USD 15, inclusive, and manually verify that the returned prices are within range and in ascending order.

### Preconditions

- The local Toolshop MariaDB service is running in Docker.
- A database client is connected to the `toolshop` database.
- The database contains products within the selected price range.

### Query

```sql
SELECT id, name, price
FROM products
WHERE price BETWEEN 10 AND 15
ORDER BY price ASC, name ASC;
```

### Expected Results

- At least one product is returned from the prepared dataset.
- Every returned price is greater than or equal to USD 10 and less than or equal to USD 15.
- Prices are displayed in ascending order.
- When prices are equal, products are ordered by name ascending.

### Execution

- **Date:** 2026-12-29.
- **Environment:** Local Toolshop MariaDB database running in Docker, accessed through the command-line client from the IntelliJ terminal.
- **Execution type:** Manual SQL query with manual result verification.
- **Actual result:** The query returned 13 products. All displayed prices were within the selected range and in ascending order, from USD 10.07 to USD 14.24.
- **Status:** Passed for the observed price-range and price-order checks.
- **Validation limits:** No products had equal prices, so name-based tie ordering was not verified. No returned prices were exactly USD 10 or USD 15, so boundary inclusion was not demonstrated by this execution.

### Evidence

![SQL-002 query execution](evidence/SQL-002-result.png)

### Query File

[SQL-002 reusable query](../sql/SQL-002-filter-products-by-price.sql)

## SQL-003 — Verify product brand and category against the web page

**Objective:** Retrieve the brand and category assigned to Combination Pliers using INNER JOIN and manually verify that they match the product page.

### Preconditions

- The local Toolshop application and MariaDB service are running in Docker.
- A database client is connected to the `toolshop` database.
- Combination Pliers exists and has an assigned brand and category.
- The product-detail page is accessible in the browser.

### Query

```sql
SELECT products.name AS product_name,
       brands.name AS brand_name,
       categories.name AS category_name
FROM products
INNER JOIN brands
ON products.brand_id = brands.id
INNER JOIN categories
ON products.category_id = categories.id
WHERE products.name = 'Combination Pliers';
```

### Manual Verification Steps

1. Execute the query against the local `toolshop` database.
2. Confirm that exactly one row is returned for Combination Pliers.
3. Record the returned brand and category names.
4. Open the local Toolshop application at http://localhost:4200.
5. Open the Combination Pliers product-detail page.
6. Compare the brand and category displayed on the page with the query result.

### Expected Results

- Exactly one row is returned for Combination Pliers.
- The returned brand is `ForgeFlex Tools`.
- The returned category is `Pliers`.
- The product page displays the same brand and category as the database query.

### Execution

- **Date:** 2026-12-30.
- **Environment:** Local Toolshop application and MariaDB running in Docker, Windows 11, Microsoft Edge, and the database command-line client accessed through the IntelliJ terminal.
- **Execution type:** Manual SQL query with manual comparison against the product page.
- **Actual result:** The query returned one row for Combination Pliers with brand `ForgeFlex Tools` and category `Pliers`. Both values matched those displayed on the product page.
- **Status:** Passed.
- **Validation scope:** This check confirms agreement between the stored relationships and the displayed values for this product. It does not independently validate the business correctness of the catalog assignments.

### Evidence

#### Database Query Result

![SQL-003 product, brand, and category query](evidence/SQL-003-result.png)

#### Product Page Comparison

![SQL-003 product page brand and category](evidence/SQL-003-product-page.png)

### Supporting Evidence

- [Product and brand JOIN](evidence/SQL-003-brand-join.png)
- [Product and category JOIN](evidence/SQL-003-category-join.png)

### Query File

[SQL-003 reusable query](../sql/SQL-003-product-brand-category.sql)