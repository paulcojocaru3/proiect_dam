package telecom_suport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import telecom_suport.domain.Utilizator;

// Sprint 4 - Spring Data REST
@RepositoryRestResource(
        collectionResourceRel = "utilizatori",
        path = "utilizatori"
)
public interface UtilizatorRepository
        extends JpaRepository<Utilizator, Long> {
}