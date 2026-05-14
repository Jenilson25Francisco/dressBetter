package com.zanguetsuinc.dressBetter_api.api.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductRequest {

    private String name;
    private String description;
    private BigDecimal price;
    private float note;
    private CategoryIdRequest category;
    private String imageUrl;


}
