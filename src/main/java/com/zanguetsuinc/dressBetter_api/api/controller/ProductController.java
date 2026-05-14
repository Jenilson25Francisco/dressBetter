package com.zanguetsuinc.dressBetter_api.api.controller;

import com.zanguetsuinc.dressBetter_api.api.assembler.ProductAssembler;
import com.zanguetsuinc.dressBetter_api.api.dto.request.ProductRequest;
import com.zanguetsuinc.dressBetter_api.api.dto.response.ProductResponse;
import com.zanguetsuinc.dressBetter_api.domain.models.Product;
import com.zanguetsuinc.dressBetter_api.domain.repositories.ProductRepository;
import com.zanguetsuinc.dressBetter_api.domain.services.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/products")
@AllArgsConstructor
public class ProductController {

    private ProductRepository productRepository;
    private ProductAssembler productAssembler;
    private ProductService productService;

    @GetMapping
    public List<ProductResponse> toList(){
        return productAssembler.fromList(productRepository.findAll());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse salvar(@RequestBody ProductRequest productRequest){
        Product newProduct =  productAssembler.toRequest(productRequest);
        Product addedProduct  = productService.criar(newProduct);

        return productAssembler.toResponse(addedProduct);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponse> getProduct(@PathVariable UUID productId){
        return productRepository.findById(productId)
                .map(product -> ResponseEntity.ok(productAssembler.toResponse(product)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable UUID productId){
        productService.delete(productId);
       return ResponseEntity.noContent().build();
    }

}
