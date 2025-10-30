package tech.julo.clientservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tech.julo.clientservice.entities.Client;
import tech.julo.clientservice.repositories.ClientRepository;

@SpringBootApplication
public class ClientServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(ClientRepository clientRepository) {
        return args -> {
            clientRepository.save(Client.builder()
                            .name("Julo").email("julo@gmail.com").build());

            clientRepository.save(Client.builder()
                    .name("Fatou").email("fatou@gmail.com").build());

            clientRepository.save(Client.builder()
                    .name("Modou").email("modou@gmail.com").build());

            clientRepository.save(Client.builder()
                    .name("Astou").email("astou@gmail.com").build());
        };
    }
}
