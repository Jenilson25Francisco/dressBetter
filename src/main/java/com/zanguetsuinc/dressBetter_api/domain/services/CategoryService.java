package com.zanguetsuinc.dressBetter_api.domain.services;

import com.zanguetsuinc.dressBetter_api.domain.exceptions.NegocioException;
import com.zanguetsuinc.dressBetter_api.domain.models.Category;
import com.zanguetsuinc.dressBetter_api.domain.repositories.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@AllArgsConstructor
public class CategoryService {

    private CategoryRepository categoryRepository;

    public Category getCategory(UUID categoryId){
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new NegocioException("Esta categoria não existe"));
    }

    @Transactional
    public Category criar(Category category){
        return categoryRepository.save(category);
    }

}
