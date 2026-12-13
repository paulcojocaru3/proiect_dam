package telecom_suport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import telecom_suport.domain.Categorie;

// Sprint 4 - Spring Data REST
@RepositoryRestResource(
        collectionResourceRel = "categorii",
        path = "categorii"
)
public interface CategorieRepository
        extends JpaRepository<Categorie, Long> {
}