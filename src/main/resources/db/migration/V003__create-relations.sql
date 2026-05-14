ALTER TABLE "product"
    ADD FOREIGN KEY("category_id") REFERENCES "category"("id")