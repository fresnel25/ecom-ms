package org.example.inventoryservice;

import org.example.inventoryservice.entities.Product;
import org.example.inventoryservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start (ProductRepository productRepository){
        return args -> {
            productRepository.save(Product.builder().name("Computer").price(34.00).quantity(12).build());
            productRepository.save(Product.builder().name("Phone").price(14.00).quantity(5).build());
            productRepository.save(Product.builder().name("Pen").price(8.00).quantity(20).build());
            productRepository.save(Product.builder().name("Cup").price(50.00).quantity(25).build());
            productRepository.save(Product.builder().name("Books").price(35.00).quantity(18).build());
        };
    }

}
