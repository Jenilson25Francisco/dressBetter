package com.zanguetsuinc.dressBetter_api.domain.services;

import com.zanguetsuinc.dressBetter_api.domain.models.Product;
import com.zanguetsuinc.dressBetter_api.domain.models.Size;
import com.zanguetsuinc.dressBetter_api.domain.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class ProductService {

    private ProductRepository productRepository;

    @Transactional
    public Product criar(Product product){
        product.setSize(Size.S);
        return productRepository.save(product);
    }

}
