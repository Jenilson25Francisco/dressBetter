package com.zanguetsuinc.dressBetter_api.api.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CategoryIdResponse {

    private UUID id;
    private String name;

}
