-- Rewrite a subquery as a CTE.

-- SELECT name, price
-- FROM products
-- WHERE price > (SELECT avg(price) FROM products)
-- ORDER BY price DESC;

WITH price_stats AS (
    SELECT avg(price) AS avg_price
    FROM products
)

SELECT p.name, p.price
FROM products p
CROSS JOIN price_stats ps
WHERE p.price > ps.avg_price;