package com.ecommerce.backend.service.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class InventorySupplyData {

    Long productId;
    String productName;
    String supplierName;
    int availableUnits;
}
