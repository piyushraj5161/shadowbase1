ALTER TABLE customers
ADD COLUMN email VARCHAR(150);

UPDATE customers
SET email = 'piyush@example.com'
WHERE full_name = 'Piyush Raj';
