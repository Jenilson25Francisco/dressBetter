ALTER TABLE "product"
    ADD FOREIGN KEY("category_id") REFERENCES "category"("id")
        ON UPDATE NO ACTION ON DELETE NO ACTION;