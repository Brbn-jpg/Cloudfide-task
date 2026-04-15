--liquibase formatted sql

--changeset dev:1
CREATE TABLE IF NOT EXISTS producer (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL UNIQUE
);

--changeset dev:2
CREATE TABLE IF NOT EXISTS product(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL UNIQUE,
    price NUMERIC(19,2) NOT NULL,
    producer_id UUID NOT NULL REFERENCES producer(id),
    attributes JSONB
)

--changeset dev:3
ALTER TABLE product DROP CONSTRAINT product_name_key;