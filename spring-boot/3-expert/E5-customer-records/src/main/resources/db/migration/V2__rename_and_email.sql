ALTER TABLE customer ALTER COLUMN full_name RENAME TO name;
ALTER TABLE customer ADD COLUMN email VARCHAR(255) NOT NULL;
CREATE UNIQUE INDEX ux_customer_email ON customer (email);
