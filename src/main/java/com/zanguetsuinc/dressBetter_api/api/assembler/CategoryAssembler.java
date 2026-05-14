package com.zanguetsuinc.dressBetter_api.api.assembler;

import com.zanguetsuinc.dressBetter_api.api.dto.request.CategoryIdRequest;
import com.zanguetsuinc.dressBetter_api.api.dto.request.CategoryRequest;
import com.zanguetsuinc.dressBetter_api.api.dto.response.CategoryResponse;
import com.zanguetsuinc.dressBetter_api.domain.models.Category;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class CategoryAssembler {

    private ModelMapper modelMapper;

    public CategoryResponse toResponse(Category category){
        return modelMapper.map(category, CategoryResponse.class);
    }

    public Category toRequest(CategoryRequest categoryRequest){
        return modelMapper.map(categoryRequest, Category.class);
    }

    public List<CategoryResponse> fromList(List<Category> categories){
        return categories.stream().map(this::toResponse)
                .toList();
    }

    public Category toRequest(CategoryIdRequest categoryIdRequest){
        return modelMapper.map(categoryIdRequest, Category.class);
    }

}
