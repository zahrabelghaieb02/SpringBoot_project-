package org.example.exemple.Repository;

import org.example.exemple.Entities.Universite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UniversiteRepository extends JpaRepository<Universite, Long> {

    // Méthode pour retrouver une université par son nom
    Optional<Universite> findByNomUniversite(String nomUniversite);

//    // Méthodes de requête personnalisées
//    List<Universite> findByNomUniversite(String nomUniversite);
//    List<Universite> findByAdresse(String adresse);
//    List<Universite> findByNomUniversiteContainingIgnoreCase(String nomUniversite);
//    List<Universite> findByAdresseContainingIgnoreCase(String adresse);
//    Optional<Universite> findByFoyerIdFoyer(Long idFoyer);
//
//    @Query("SELECT u FROM Universite u WHERE u.foyer IS NOT NULL")
//    List<Universite> findUniversitesWithFoyer();
//
//    @Query("SELECT u FROM Universite u WHERE u.foyer IS NULL")
//    List<Universite> findUniversitesWithoutFoyer();
}
