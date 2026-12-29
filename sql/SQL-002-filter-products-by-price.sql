-- SQL-002: Filter products by an inclusive price range.
-- Expected: Prices from 10 to 15, ordered by price and then name ascending.

SELECT id, name, price
FROM products
WHERE price BETWEEN 10 AND 15
ORDER BY price ASC, name ASC;