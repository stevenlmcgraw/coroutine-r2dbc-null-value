CREATE SCHEMA IF NOT EXISTS example;

CREATE TABLE IF NOT EXISTS example.product_desc
(
    id            VARCHAR(15)            PRIMARY KEY,
    provider      VARCHAR(15)            NOT NULL
);

-- CLEAR ALL DATA WHEN MIGRATION EXECUTED
DELETE FROM example.product_desc;

COMMIT;