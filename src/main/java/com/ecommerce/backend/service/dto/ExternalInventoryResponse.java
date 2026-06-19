package com.ecommerce.backend.service.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExternalInventoryResponse {

    private Long id;
    private String title;
    private Integer stock;
    private String brand;
}
