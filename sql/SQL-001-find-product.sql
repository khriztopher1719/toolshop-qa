-- SQL-001: Find Combination Pliers and inspect its price and stock.
-- Expected: One matching product with a price of 14.15.

SELECT id, name, price, stock
FROM products
WHERE name = 'Combination Pliers';