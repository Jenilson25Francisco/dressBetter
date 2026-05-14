package com.zanguetsuinc.dressBetter_api.domain.repositories;

import com.zanguetsuinc.dressBetter_api.domain.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> {
}
