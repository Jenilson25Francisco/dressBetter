package com.zanguetsuinc.dressBetter_api.api.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class ProductResponse {

    private UUID id;
    private String name;
    private String description;
    private BigDecimal price;
    private float note;
    private String size;
    private CategoryIdResponse categoryid;
    private String imageUrl;

}
