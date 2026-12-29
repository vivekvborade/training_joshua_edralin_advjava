-- ALTER TABLE products ADD COLUMN category VARCHAR(25);
-- ALTER TABLE products ADD COLUMN sku VARCHAR(15);

-- INSERT INTO products(name, price, category, sku) VALUES
--     ('hammer', 10.00, 'tools', 't001'),
--     ('screwdriver', 5.00, 'tools', 't002'),
--     ('1 in. nail', 1.00, 'hardware', 'h001'),
--     ('8mm screw', 1.00, 'hardware', 'h002');

ALTER TABLE products ADD CONSTRAINT products_sku_key UNIQUE (sku);