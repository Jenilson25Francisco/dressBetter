package com.zanguetsuinc.dressBetter_api.domain.services;

import com.zanguetsuinc.dressBetter_api.domain.models.Category;
import com.zanguetsuinc.dressBetter_api.domain.repositories.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class CategoryService {

    private CategoryRepository categoryRepository;

    @Transactional
    public Category criar(Category category){
        return categoryRepository.save(category);
    }

}
