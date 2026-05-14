package com.zanguetsuinc.dressBetter_api.domain.repositories;

import com.zanguetsuinc.dressBetter_api.domain.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
}
