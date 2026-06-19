package com.ecommerce.backend.config;

import com.ecommerce.backend.entity.Product;
import com.ecommerce.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (productRepository.count() > 0) {
            return;
        }

        List<Product> sampleProducts = List.of(
                createProduct(
                        "Wireless Bluetooth Headphones",
                        "Over-ear headphones with active noise cancellation and 30-hour battery life.",
                        new BigDecimal("79.99"),
                        120
                ),
                createProduct(
                        "Mechanical Gaming Keyboard",
                        "RGB backlit keyboard with tactile switches and programmable macro keys.",
                        new BigDecimal("129.50"),
                        85
                ),
                createProduct(
                        "4K Ultra HD Monitor",
                        "27-inch IPS display with HDR support and 144Hz refresh rate.",
                        new BigDecimal("349.00"),
                        40
                ),
                createProduct(
                        "Ergonomic Office Chair",
                        "Adjustable lumbar support chair with breathable mesh back.",
                        new BigDecimal("249.99"),
                        25
                ),
                createProduct(
                        "Portable Power Bank",
                        "20,000mAh fast-charging power bank with USB-C and dual USB-A ports.",
                        new BigDecimal("39.95"),
                        200
                )
        );

        productRepository.saveAll(sampleProducts);
    }

    private Product createProduct(String name, String description, BigDecimal price, int stockQuantity) {
        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setStockQuantity(stockQuantity);
        return product;
    }
}
