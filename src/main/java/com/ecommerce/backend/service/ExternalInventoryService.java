package com.ecommerce.backend.service;

import com.ecommerce.backend.service.dto.ExternalInventoryResponse;
import com.ecommerce.backend.service.dto.InventorySupplyData;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class ExternalInventoryService {

    private final RestClient restClient;

    @Value("${external.inventory.api-url:https://dummyjson.com/products/{productId}}")
    private String inventoryApiUrl;

    public InventorySupplyData fetchSupplyData(Long productId) {
        ExternalInventoryResponse response = restClient.get()
                .uri(inventoryApiUrl, productId)
                .retrieve()
                .body(ExternalInventoryResponse.class);

        if (response == null) {
            throw new IllegalStateException("No supply data returned for product id: " + productId);
        }

        return InventorySupplyData.builder()
                .productId(response.getId())
                .productName(response.getTitle())
                .supplierName(response.getBrand())
                .availableUnits(response.getStock() != null ? response.getStock() : 0)
                .build();
    }
}
