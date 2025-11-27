package org.example.exemple.Repository;

import org.example.exemple.Entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

//    // Méthodes de requête personnalisées
//    List<Reservation> findByEstValide(boolean estValide);
//    List<Reservation> findByAnneeUniversitaire(Date anneeUniversitaire);
//    List<Reservation> findByAnneeUniversitaireBetween(Date dateDebut, Date dateFin);
//
//    @Query("SELECT r FROM Reservation r JOIN r.etudiant e WHERE e.idEtudiant = :idEtudiant")
//    List<Reservation> findByEtudiantId(@Param("idEtudiant") Long idEtudiant);
//
//    @Query("SELECT r FROM Reservation r JOIN r.etudiant e WHERE e.cin = :cin")
//    List<Reservation> findByEtudiantCin(@Param("cin") Long cin);
//
//    @Query("SELECT r FROM Reservation r WHERE r.estValide = true AND YEAR(r.anneeUniversitaire) = :annee")
//    List<Reservation> findValidReservationsByYear(@Param("annee") int annee);
}
