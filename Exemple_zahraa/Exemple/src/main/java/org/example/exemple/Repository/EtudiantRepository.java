package org.example.exemple.Repository;

import org.example.exemple.Entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    Optional<Etudiant> findByCin(Long cin);

//    // Méthodes de requête par propriétés simples
//    List<Etudiant> findByNomEt(String nomEt);
//    List<Etudiant> findByPrenomEt(String prenomEt);
//    List<Etudiant> findByEcole(String ecole);
//
//    // Méthodes de requête combinées
//    List<Etudiant> findByNomEtAndPrenomEt(String nomEt, String prenomEt);
//    List<Etudiant> findByNomEtOrPrenomEt(String nomEt, String prenomEt);
//
//    // Recherches avec conditions "like" (insensible à la casse)
//    List<Etudiant> findByNomEtContainingIgnoreCase(String nomEt);
//    List<Etudiant> findByPrenomEtContainingIgnoreCase(String prenomEt);
//    List<Etudiant> findByEcoleContainingIgnoreCase(String ecole);
//
//    // Recherches par plage de dates
//    List<Etudiant> findByDateNaissanceBetween(Date dateDebut, Date dateFin);
//    List<Etudiant> findByDateNaissanceBefore(Date date);
//    List<Etudiant> findByDateNaissanceAfter(Date date);
//
//    // Requêtes JPQL personnalisées
//    @Query("SELECT e FROM Etudiant e WHERE e.ecole = :ecole AND YEAR(e.dateNaissance) = :annee")
//    List<Etudiant> findByEcoleAndAnneeNaissance(@Param("ecole") String ecole, @Param("annee") int annee);
//
//    @Query("SELECT e FROM Etudiant e WHERE SIZE(e.reservation) > 0")
//    List<Etudiant> findEtudiantsWithReservations();
//
//    @Query("SELECT e FROM Etudiant e WHERE SIZE(e.reservation) = 0")
//    List<Etudiant> findEtudiantsWithoutReservations();
//
//    @Query("SELECT e FROM Etudiant e JOIN e.reservation r WHERE r.estValide = true")
//    List<Etudiant> findEtudiantsWithValidReservations();
//
//    @Query("SELECT COUNT(e) FROM Etudiant e WHERE e.ecole = :ecole")
//    Long countByEcole(@Param("ecole") String ecole);
//
//    @Query("SELECT e FROM Etudiant e WHERE e.cin = :cin AND SIZE(e.reservation) > 0")
//    Optional<Etudiant> findByCinWithReservations(@Param("cin") Long cin);
}
