package com.zanguetsuinc.dressBetter_api.api.assembler;

import com.zanguetsuinc.dressBetter_api.api.dto.request.ProductRequest;
import com.zanguetsuinc.dressBetter_api.api.dto.response.ProductResponse;
import com.zanguetsuinc.dressBetter_api.domain.models.Product;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class ProductAssembler {

    private ModelMapper modelMapper;

    public ProductResponse toResponse(Product product){
        return modelMapper.map(product, ProductResponse.class);
    }

    public Product toRequest(ProductRequest productRequest){
        return modelMapper.map(productRequest, Product.class);
    }

    public List<ProductResponse> fromLIst(List<Product> products){
        return products.stream().map(this::toResponse)
                .toList();
    }

}
