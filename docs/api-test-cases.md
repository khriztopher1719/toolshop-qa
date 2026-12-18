# API Test Cases — Toolshop

## API-001 — Retrieve the product catalog

**Objective:** Verify that the product catalog endpoint returns HTTP 200 and a non-empty product list with valid basic field types.

### Preconditions

- The local Toolshop API is running at http://localhost:8091.
- The database contains products.
- The Toolshop API Tests collection is imported into Postman.

### Request

- **Method:** GET
- **URL:** http://localhost:8091/products
- **Authentication:** None.
- **Query parameters:** None.
- **Request body:** None.

### Expected Results

- The response status is HTTP 200.
- The response body contains a non-empty `data` array.
- Each product in the returned page has:
    - A non-empty string `id`.
    - A non-empty string `name`.
    - A numeric `price`.

### Execution

- **Date:** 2026-12-17.
- **Environment:** Local Toolshop API running in Docker, Windows 11, and Postman desktop.
- **Execution type:** HTTP request with automated JavaScript assertions in Postman.
- **Actual result:** The API returned HTTP 200 and a non-empty product list. All returned products passed the ID, name, and price checks.
- **Status:** Passed — 3 of 3 Postman tests passed.

### Evidence

![API-001 passed execution](evidence/API-001-result.png)

### Endpoint Discovery and Reference

The browser's catalog request was inspected using the Network panel. The frontend sends `QUERY /products` with a request body containing pagination and filter criteria.

API-001 tests the documented `GET /products` operation without query parameters or a request body. The browser captures provide investigation context; they do not show the GET request executed by this test.

- [Browser catalog request — QUERY](evidence/API-001-network.png)
- [Browser request body](evidence/API-001-network-payload.png)
- [Swagger reference — GET /products](evidence/API-001-swagger.png)

## API-002 — Retrieve a product by ID

**Objective:** Verify that requesting an existing product by ID returns HTTP 200 and the expected product ID, name, and price.

### Preconditions

- The local Toolshop API is running at http://localhost:8091.
- The Toolshop API Tests collection is imported into Postman.
- Combination Pliers exists with ID `01M98PNXJ4K799F4NDA8BWRK7G` and a price of USD 14.15.

### Request

- **Method:** GET
- **URL:** http://localhost:8091/products/01M98PNXJ4K799F4NDA8BWRK7G
- **Authentication:** None.
- **Path parameter:** `productId` = `01M98PNXJ4K799F4NDA8BWRK7G`.
- **Query parameters:** None.
- **Request body:** None.

### Expected Results

- The response status is HTTP 200.
- The response body contains a product object with:
  - ID `01M98PNXJ4K799F4NDA8BWRK7G`.
  - Name `Combination Pliers`.
  - Numeric price `14.15`.

### Execution

- **Date:** 2026-12-18.
- **Environment:** Local Toolshop API running in Docker, Windows 11, and Postman desktop.
- **Execution type:** HTTP request with automated JavaScript assertions in Postman.
- **Actual result:** The API returned HTTP 200. The product ID, name, and price matched the expected values.
- **Status:** Passed — 3 of 3 Postman tests passed.

### Evidence

![API-002 passed execution](evidence/API-002-result.png)

### Endpoint Discovery and Reference

The browser's product-detail request was inspected using the Network panel. It sends `GET /products/{productId}`, with the actual product ID in the URL, and returned HTTP 200.

Swagger documents this operation with a required string path parameter named `productId` and an HTTP 200 response.

The public Swagger documentation was used as a reference. The Postman test was executed against the local Toolshop API.

- [Browser product-detail request](evidence/API-002-network.png)
- [Swagger product-detail reference](evidence/API-002-swagger.png)

## API-003 — Retrieve a nonexistent product

**Objective:** Verify that requesting a nonexistent product returns HTTP 404 and the documented not-found message.

### Preconditions

- The local Toolshop API is running at http://localhost:8091.
- The Toolshop API Tests collection is imported into Postman.
- No product exists with ID `00000000000000000000000000`, as verified by a database query.

### Request

- **Method:** GET
- **URL:** http://localhost:8091/products/00000000000000000000000000
- **Authentication:** None.
- **Path parameter:** `productId` = `00000000000000000000000000`.
- **Query parameters:** None.
- **Request body:** None.

### Database Precondition Check

The following SQL query was executed against the local `toolshop` database:

```sql
SELECT COUNT(*) AS matching_products
FROM products
WHERE id = '00000000000000000000000000';
```

**Result:** `matching_products = 0`, confirming that the product ID does not exist in the database.

![API-003 database precondition check](evidence/API-003-database-check.png)

### Expected Results

- The response status is HTTP 404.
- The response body contains the message `Requested item not found`.

### Execution

- **Date:** 2026-12-18.
- **Environment:** Local Toolshop API and MariaDB running in Docker, Windows 11, and Postman desktop.
- **Execution type:** HTTP request with automated JavaScript assertions in Postman, supported by a manual SQL precondition check.
- **Actual result:** The database query returned zero matching products. The API returned HTTP 404 and the message `Requested item not found`.
- **Status:** Passed — 2 of 2 Postman tests passed.

### Evidence

![API-003 passed execution](evidence/API-003-result.png)