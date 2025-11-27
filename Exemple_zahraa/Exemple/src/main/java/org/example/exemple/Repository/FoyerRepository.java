package org.example.exemple.Repository;

import org.example.exemple.Entities.Foyer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FoyerRepository extends JpaRepository<Foyer, Long> {

//    // Méthodes de requête personnalisées
//    List<Foyer> findByNomFoyer(String nomFoyer);
//    List<Foyer> findByCapaciteFoyerGreaterThan(Long capacite);
//    List<Foyer> findByCapaciteFoyerBetween(Long capaciteMin, Long capaciteMax);
//    List<Foyer> findByNomFoyerContainingIgnoreCase(String nomFoyer);
//    Optional<Foyer> findByUniversiteIdUniversite(Long idUniversite);
//
//    @Query("SELECT f FROM Foyer f WHERE f.capaciteFoyer > :capacite AND f.universite.nomUniversite = :nomUniversite")
//    List<Foyer> findByCapaciteAndUniversiteNom(@Param("capacite") Long capacite, @Param("nomUniversite") String nomUniversite);
}
