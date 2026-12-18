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