INSERT INTO product (name)
SELECT 'Notebook' WHERE NOT EXISTS (SELECT 1 FROM product WHERE name = 'Notebook');

INSERT INTO product (name)
SELECT 'Pencil' WHERE NOT EXISTS (SELECT 1 FROM product WHERE name = 'Pencil');

INSERT INTO product (name)
SELECT 'Eraser' WHERE NOT EXISTS (SELECT 1 FROM product WHERE name = 'Eraser');
