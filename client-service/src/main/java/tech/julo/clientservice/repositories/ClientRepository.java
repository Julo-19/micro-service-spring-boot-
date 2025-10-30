package tech.julo.clientservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import tech.julo.clientservice.entities.Client;

@RepositoryRestResource
public interface ClientRepository  extends JpaRepository<Client, Long> {
}
