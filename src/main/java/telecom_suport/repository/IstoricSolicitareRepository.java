package telecom_suport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import telecom_suport.domain.IstoricSolicitare;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

// Sprint 4 - Protejarea istoricului solicitarilor
@RepositoryRestResource(exported = false)
public interface IstoricSolicitareRepository extends JpaRepository<IstoricSolicitare, Long> {
}