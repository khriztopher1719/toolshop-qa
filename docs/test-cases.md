# Test Cases — Toolshop

## CART-001 — Add two units of a product to the cart

**Objective:** Verify that the cart contains the selected product and quantity and displays the expected total.

### Preconditions

- The local store is available at http://localhost:4200.
- The user is signed out and the cart is empty.
- Combination Pliers is available at a unit price of $14.15, with sufficient stock for two units.

### Steps and Expected Results

| Step | Action | Expected result |
|---|---|---|
| 1 | Open the local store. | The product catalog is displayed. |
| 2 | Select Combination Pliers. | The selected product's detail page opens. |
| 3 | Enter 2 in the quantity field. | The field displays 2. |
| 4 | Click Add to cart. | Two units are added to the cart. |
| 5 | Open the cart from the navigation menu. | The cart displays Combination Pliers, quantity 2, and a total of $28.30. |

### Execution

- **Date:** 2026-12-15.
- **Environment:** Local Toolshop instance running in Docker, Windows 11, and Microsoft Edge.
- **Execution type:** Automated with Selenium and JUnit.
- **Actual result:** The cart displayed Combination Pliers, quantity 2, and a total of $28.30.
- **Status:** Passed.
- **Automated method:** `CartTest.addTwoUnitsToCart()`.

### Evidence

![CART-001 passed execution](evidence/CART-001-result.png)

## CART-002 — Remove the only product from the cart

**Objective:** Verify that removing the only product from the cart hides the product and displays the empty-cart message.

### Preconditions

- The local store is available at http://localhost:4200.
- The user is signed out and the cart is empty.
- Combination Pliers is available with sufficient stock for one unit.

### Steps and Expected Results

| Step | Action | Expected result |
|---|---|---|
| 1 | Open the local store. | The product catalog is displayed. |
| 2 | Select Combination Pliers. | The selected product's detail page opens. |
| 3 | Enter 1 in the quantity field. | The field displays 1. |
| 4 | Click Add to cart. | One unit is added to the cart. |
| 5 | Open the cart from the navigation menu. | Combination Pliers is visible in the cart. |
| 6 | Click the product's remove button. | The product is no longer visible and the message "The cart is empty. Nothing to display." appears. |

### Execution

- **Date:** 2026-12-15.
- **Environment:** Local Toolshop instance running in Docker, Windows 11, and Microsoft Edge.
- **Execution type:** Automated with Selenium and JUnit.
- **Actual result:** Combination Pliers was visible in the cart before removal. After removal, the product was no longer visible and the message "The cart is empty. Nothing to display." appeared.
- **Status:** Passed.
- **Automated method:** `CartTest.removeOnlyProductFromCart()`.

### Evidence

![CART-002 passed execution](evidence/CART-002-result.png)

## CART-003 — Update the product quantity in the cart

**Objective:** Verify that changing the cart quantity from one to three units updates the quantity and total correctly.

### Preconditions

- The local store is available at http://localhost:4200.
- The user is signed out and the cart is empty.
- Combination Pliers is available at a unit price of USD 14.15, with sufficient stock for three units.

### Steps and Expected Results

| Step | Action | Expected result |
|---|---|---|
| 1 | Open the local store. | The product catalog is displayed. |
| 2 | Select Combination Pliers. | The selected product's detail page opens. |
| 3 | Set the quantity to 1 and click Add to cart. | One unit is added to the cart. |
| 4 | Open the cart from the navigation menu. | The cart displays Combination Pliers. |
| 5 | Replace the cart quantity with 3 and click outside the field. | The quantity change is applied. |
| 6 | Check the updated quantity and total. | The quantity is 3 and the cart total is USD 42.45. |

### Execution

- **Date:** 2026-12-16.
- **Environment:** Local Toolshop instance running in Docker, Windows 11, and Microsoft Edge.
- **Execution type:** Automated with Selenium and JUnit.
- **Actual result:** After changing the cart quantity from 1 to 3 and clicking outside the field, the cart displayed quantity 3 and a total of USD 42.45.
- **Status:** Passed.
- **Automated method:** `CartTest.updateCartQuantity()`.

### Evidence

![CART-003 passed execution](evidence/CART-003-result.png)