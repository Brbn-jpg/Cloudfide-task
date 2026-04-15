# Product Catalog API

A REST API for managing products and producers built with Spring Boot and PostgreSQL.

## Requirements

- Java 21
- Maven
- PostgreSQL

## Setup

### Database

Create a PostgreSQL database:

```sql
CREATE DATABASE recruitment_task;
```

By default the application connects using:

| Setting  | Value            |
| -------- | ---------------- |
| URL      | localhost:5432   |
| Database | recruitment_task |
| Username | postgres         |
| Password | root             |

If your setup differs, update `src/main/resources/application.yml` accordingly.

Database schema is managed by Liquibase and will be created automatically on first startup.

### Running the application

```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`.

## API

### Producers

| Method | Endpoint  | Description        |
| ------ | --------- | ------------------ |
| GET    | /producer | List all producers |
| POST   | /producer | Create a producer  |
| PATCH  | /producer | Update a producer  |
| DELETE | /producer | Delete a producer  |

**Create producer**

```json
POST /producer
{
  "name": "Samsung"
}
```

**Update producer**

```json
PATCH /producer
{
  "oldName": "Samsung",
  "newName": "Samsung Electronics"
}
```

**Delete producer**

```json
DELETE /producer
{
  "name": "Samsung"
}
```

### Products

| Method | Endpoint        | Description             |
| ------ | --------------- | ----------------------- |
| GET    | /product        | List all products       |
| GET    | /product/{query}| Search products by name |
| POST   | /product        | Create a product        |
| PATCH  | /product        | Update a product        |
| DELETE | /product        | Delete a product        |

**Create product**

```json
POST /product
{
  "name": "Galaxy S24",
  "price": 3999.99,
  "producerName": "Samsung",
  "attributes": {
    "color": "black",
    "storage": "256GB",
    "ram": "12GB"
  }
}
```

**Update product** — all fields except `id` are optional

```json
PATCH /product
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "newName": "Galaxy S24 Ultra",
  "newPrice": 4999.99,
  "attributes": {
    "color": "titanium"
  }
}
```

Attributes are merged, not replaced — existing keys not included in the request are preserved.

**Search products**

```
GET /product/galaxy
```

**Delete product**

```json
DELETE /product
{
  "id": "550e8400-e29b-41d4-a716-446655440000"
}
```

## Design decisions

Products store their attributes in a JSONB column. This allows different product types to have completely different sets of attributes without schema changes — a phone and a TV can coexist with no compromise on either side.

Producers are intentionally kept simple. The main entity is the product; producers exist to group products and provide context.
