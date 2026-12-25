CREATE TABLE product (
    id      INT PRIMARY KEY,
    name    VARCHAR(255) NOT NULL,
    price   DECIMAL(10, 2) NOT NULL,
    visible BOOLEAN NOT NULL
);

CREATE TABLE account (
    id       INT PRIMARY KEY,
    email    VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL
);
