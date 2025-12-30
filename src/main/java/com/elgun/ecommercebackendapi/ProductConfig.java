/*
package com.elgun.ecommercebackendapi;

import com.elgun.ecommercebackendapi.product.Product;
import com.elgun.ecommercebackendapi.product.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class ProductConfig {
    @Bean
    CommandLineRunner commandLineRunner(ProductRepository productRepository){
        return args -> {
            Product product = new Product(
                    "Laptop",
                    new BigDecimal("1299.99"),
                    10
            );
            productRepository.save(product);

            System.out.println(product);
        };
    }
}
*/
