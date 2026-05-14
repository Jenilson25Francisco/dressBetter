package com.zanguetsuinc.dressBetter_api.domain.services;

import com.zanguetsuinc.dressBetter_api.domain.models.Category;
import com.zanguetsuinc.dressBetter_api.domain.models.Product;
import com.zanguetsuinc.dressBetter_api.domain.models.Size;
import com.zanguetsuinc.dressBetter_api.domain.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@AllArgsConstructor
public class ProductService {

    private ProductRepository productRepository;
    private CategoryService categoryService;

    @Transactional
    public Product criar(Product product){

        Category category = categoryService.getCategory(product.getCategory().getId());

        product.setCategory(category);
        product.setSize(Size.S);
        return productRepository.save(product);
    }

    @Transactional
    public void delete(UUID productId){
        productRepository.deleteById(productId);
    }

}
