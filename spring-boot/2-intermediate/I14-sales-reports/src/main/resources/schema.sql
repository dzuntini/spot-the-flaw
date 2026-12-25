CREATE TABLE sale (
    id        INT PRIMARY KEY,
    agency_id INT NOT NULL,
    country   CHAR(2) NOT NULL,
    status    INT NOT NULL,
    total     DECIMAL(10, 2) NOT NULL,
    sale_date DATE NOT NULL
);
