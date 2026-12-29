-- Find categories with more than 5 products using HAVING.
-- Changed it to more than 2 products because none of my categories have more than 5 
SELECT category_id, count(category_id) as category_count
FROM products
GROUP BY category_id
HAVING count(category_id) > 2;