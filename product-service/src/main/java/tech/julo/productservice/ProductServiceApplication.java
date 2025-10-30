package tech.julo.productservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tech.julo.productservice.entities.Product;
import tech.julo.productservice.repository.ProductRepository;

@SpringBootApplication
public class ProductServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(ProductRepository productRepository) {
        return args -> {
            productRepository.save(Product.builder()
                    .nom("Ordinateur").price(12.000).quantity(20).build());

            productRepository.save(Product.builder()
                    .nom("Telephone").price(542.000).quantity(100).build());

            productRepository.save(Product.builder()
                    .nom("Television").price(182.000).quantity(30).build());
        };
    }

}
