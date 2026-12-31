# Toolshop QA

Functional UI testing of Toolshop using Java, Selenium WebDriver, and JUnit.

## Test Scope

CART-001 verifies that adding two units of Combination Pliers results in:

- The correct product appearing in the cart.
- A cart quantity of 2.
- A total of \$28.30 at a unit price of \$14.15.

CART-002 verifies that removing the only product from the cart results in:

- The product no longer being visible in the cart.
- The empty-cart message being displayed.

CART-003 verifies that updating the quantity in the cart results in:

- A cart quantity of 3.
- An updated total of USD 42.45 at a unit price of USD 14.15.

API-001 verifies that retrieving the product catalog returns:

- HTTP status 200.
- A non-empty product list.
- A non-empty string ID and name, and a numeric price for each returned product.

API-002 verifies that retrieving an existing product by ID returns:

- HTTP status 200.
- The expected product ID and name.
- The expected numeric price.

API-003 verifies that requesting a nonexistent product returns:

- HTTP status 404.
- The expected not-found message.

A manual SQL query confirms that the product ID does not exist in the local database.

SQL-001 verifies that Combination Pliers exists in the database with a price of USD 14.15 and displays its recorded stock.

SQL-002 retrieves products priced between USD 10 and USD 15 and manually verifies that the returned prices are within range and sorted in ascending order.

SQL-003 uses INNER JOIN to retrieve the brand and category assigned to Combination Pliers and manually compares them with the product page.

## Test Documentation

- [Test cases and execution results](docs/test-cases.md)
- [CART-001 execution evidence](docs/evidence/CART-001-result.png)
- [CART-002 execution evidence](docs/evidence/CART-002-result.png)
- [CART-003 execution evidence](docs/evidence/CART-003-result.png)
- [API test cases and execution results](docs/api-test-cases.md)
- [API-001 execution evidence](docs/evidence/API-001-result.png)
- [API-002 execution evidence](docs/evidence/API-002-result.png)
- [API-003 execution evidence](docs/evidence/API-003-result.png)
- [API-003 database precondition check](docs/evidence/API-003-database-check.png)
- [SQL test cases and execution results](docs/sql-test-cases.md)
- [SQL-001 execution evidence](docs/evidence/SQL-001-result.png)
- [SQL-001 reusable query](sql/SQL-001-find-product.sql)
- [SQL-002 execution evidence](docs/evidence/SQL-002-result.png)
- [SQL-002 reusable query](sql/SQL-002-filter-products-by-price.sql)
- [SQL-003 database query evidence](docs/evidence/SQL-003-result.png)
- [SQL-003 product page comparison](docs/evidence/SQL-003-product-page.png)
- [SQL-003 reusable query](sql/SQL-003-product-brand-category.sql)

## Technology Stack

- Java 25
- Selenium WebDriver 4.55.0
- JUnit Jupiter 6.1.3
- Maven for dependency management and test execution with Surefire
- Microsoft Edge for browser execution
- Docker for the local Toolshop environment
- Postman for API testing
- JavaScript for Postman assertions
- MariaDB for the local application database
- SQL for manual database verification
- GitHub Actions for continuous integration

## Running the Test

### Prerequisites

- JDK 25 and Microsoft Edge installed.
- IntelliJ IDEA with the project imported as a Maven project.
- The local Toolshop environment running at http://localhost:4200.
- Combination Pliers available at a unit price of USD 14.15, with stock for two units.

### Run in IntelliJ IDEA

1. Open this repository in IntelliJ IDEA.
2. Load the Maven dependencies from `pom.xml`.
3. Open `src/test/java/com/qaautomation/tests/CartTest.java`.
4. Run the `CartTest` class using the run icon beside the class declaration.
5. Review the JUnit results: the expected outcome is three passed tests.

Each test creates a new Edge session and closes it in a `finally` block.

## Application Under Test

Toolshop is developed by the authors of
[Practice Software Testing](https://github.com/testsmith-io/practice-software-testing).

This repository contains my test automation, test documentation, and execution evidence. The application runs separately in a local Docker environment.

## Coverage

The current automated scope covers:

- CART-001: Adding two units of Combination Pliers and verifying the product name, cart quantity, and total.
- CART-002: Removing the only product from the cart and verifying that the product is no longer visible and the empty-cart message appears. 
- CART-003: Updating the cart quantity from one to three units and verifying the updated quantity and total.
- API-001: Retrieving the first product catalog page and verifying HTTP 200, a non-empty product list, and basic product field types.
- API-002: Retrieving an existing product by ID and verifying HTTP 200, product ID, name, and price.
- API-003: Requesting a nonexistent product and verifying HTTP 404 and the not-found message, with its precondition confirmed by a manual SQL query.
- SQL-001: Finding Combination Pliers in the database, manually verifying its price, and inspecting its recorded stock.
- SQL-002: Filtering products by price range and manually verifying the returned price range and ascending price order. Dataset-specific validation limits are documented in the SQL test case.
- SQL-003: Joining products with brands and categories, then manually verifying that the returned names match the product page.

Checkout completion, payment, authentication, and other cart scenarios are outside the current automated scope.

## Test Environment
Toolshop runs in Docker. Automated UI tests run locally using Microsoft Edge and in GitHub Actions using headless Edge on Ubuntu. The CI workflow creates a temporary application environment and loads test data before executing the tests.

![Local Toolshop Docker environment](docs/evidence/test-environment-docker.png)

## Running the API Tests

1. Start the local Toolshop environment in Docker.
2. Confirm that http://localhost:8091/products returns a product response.
3. Open Postman and select Import.
4. Import `postman/toolshop-api-tests.postman_collection.json`.
5. Open the Toolshop API Tests collection.
6. Send API-001, API-002, and API-003 individually.
7. Open Test Results for each request. Expected results:
    - API-001: Three passed tests; HTTP 200.
    - API-002: Three passed tests; HTTP 200.
    - API-003: Two passed tests; HTTP 404.

API-002 requires the product ID used in its URL and assertions to exist in the local database.
API-003 requires ID `00000000000000000000000000` to be absent from the local database. The SQL query and its recorded result are included in the API test documentation.

## Running the SQL Checks

1. Start the local Toolshop environment in Docker.
2. Open a terminal in the separate Toolshop application directory containing `docker-compose.prod.yml`.
3. Connect to the database:

```powershell
docker compose -f docker-compose.prod.yml exec mariadb mysql -u root -p toolshop
```

4. Enter the database password configured in the local environment.
5. Open the SQL file for the check you want to execute:
   - SQL-001: `sql/SQL-001-find-product.sql`
   - SQL-002: `sql/SQL-002-filter-products-by-price.sql`
   - SQL-003: `sql/SQL-003-product-brand-category.sql`
6. Copy the selected query into the MariaDB client and execute it.
7. Compare the returned results with the expected results and validation limits in `docs/sql-test-cases.md`.
These SQL checks are executed and evaluated manually. Recorded stock values may change between executions.
8. For SQL-003, also open the Combination Pliers product page and manually compare its displayed brand and category with the query result.

## Continuous Integration

The GitHub Actions workflow executes the three Selenium/JUnit shopping cart tests using Maven and Microsoft Edge in headless mode.

### Workflow

1. Check out the repository.
2. Set up Java 25, Microsoft Edge, and container architecture support.
3. Configure Edge sandbox permissions.
4. Start Toolshop using Docker Compose.
5. Create the database tables and load test data.
6. Wait for the API and website to respond.
7. Execute the automated UI tests.
8. Upload Surefire reports and clean up the temporary environment.

The workflow runs on pushes and pull requests targeting `main`. It can also be started manually from the GitHub Actions tab.

UI tests use a fixed browser window size of 1920 × 1080 for consistent desktop navigation.

### Verified Execution

The GitHub Actions execution completed successfully:

```text
Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

All three shopping cart tests passed: adding two units, removing the only product, and updating the cart quantity.

The CI workflow runs the UI tests. Postman API tests and manual SQL checks are documented separately.

### Configuration and Evidence

- [GitHub Actions workflow](.github/workflows/ui-tests.yml)
- [CI Docker Compose configuration](ci/docker-compose.ci.yml)
- [Local Maven execution evidence](docs/evidence/CI-001-local-maven-result.png)
- [Successful GitHub Actions run](https://github.com/khriztopher1719/toolshop-qa/actions/runs/52869052665)

![Successful GitHub Actions test results](docs/evidence/CI-001-github-actions-result.png)