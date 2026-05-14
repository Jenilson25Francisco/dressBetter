CREATE TABLE IF NOT EXISTS "product" (
    "id" UUID NOT NULL,
    "name" VARCHAR(255) NOT NULL,
    "description" VARCHAR(255) NOT NULL,
    "price" DECIMAL NOT NULL,
    "size" VARCHAR(255) NOT NULL,
    "note" REAL NOT NULL,
    "category_id" UUID,
    PRIMARY KEY("id")
);