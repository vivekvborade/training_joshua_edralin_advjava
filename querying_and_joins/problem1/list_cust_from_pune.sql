-- List all customers from Pune, sorted by name.
SELECT name FROM customers
WHERE city = 'Pune'
ORDER BY name;