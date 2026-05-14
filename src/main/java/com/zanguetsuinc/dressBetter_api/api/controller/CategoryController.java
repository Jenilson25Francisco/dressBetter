package com.zanguetsuinc.dressBetter_api.api.controller;

import com.zanguetsuinc.dressBetter_api.api.assembler.CategoryAssembler;
import com.zanguetsuinc.dressBetter_api.api.dto.request.CategoryRequest;
import com.zanguetsuinc.dressBetter_api.api.dto.response.CategoryResponse;
import com.zanguetsuinc.dressBetter_api.domain.models.Category;
import com.zanguetsuinc.dressBetter_api.domain.repositories.CategoryRepository;
import com.zanguetsuinc.dressBetter_api.domain.services.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@AllArgsConstructor
public class CategoryController {

    private CategoryRepository categoryRepository;
    private CategoryAssembler categoryAssembler;
    private CategoryService categoryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse salvar(@RequestBody CategoryRequest categoryRequest){
        Category newCategory = categoryAssembler.toRequest(categoryRequest);
        Category addedCategory = categoryService.criar(newCategory);

        return categoryAssembler.toResponse(addedCategory);
    }

    @GetMapping
    public List<CategoryResponse> toList(){
        return categoryAssembler.fromList(categoryRepository.findAll());
    }

}
