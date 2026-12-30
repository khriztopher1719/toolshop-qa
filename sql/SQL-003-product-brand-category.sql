-- SQL-003: Retrieve the product with assigned brand and category.
-- Expected: One row for Combination Pliers, ForgeFlex Tools, and Pliers.
-- Manually compare the brand and category with the product page.

SELECT products.name AS product_name,
       brands.name AS brand_name,
       categories.name AS category_name
FROM products
INNER JOIN brands
ON products.brand_id = brands.id
INNER JOIN categories
ON products.category_id = categories.id
WHERE products.name = 'Combination Pliers';