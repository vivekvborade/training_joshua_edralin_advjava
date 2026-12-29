INSERT INTO products(name, price, category, sku) 
VALUES ('wrench', 6.00, 'tools', 't001')
ON CONFLICT (sku)
DO UPDATE SET price = EXCLUDED.price
RETURNING product_id, name, price, category, sku;
