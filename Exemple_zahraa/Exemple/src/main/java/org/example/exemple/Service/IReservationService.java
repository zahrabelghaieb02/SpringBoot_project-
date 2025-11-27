package org.example.exemple.Service;

import org.example.exemple.Entities.Reservation;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface IReservationService {

    Reservation addReservation(Reservation reservation);

    List<Reservation> allReservations();

    Optional<Reservation> getReservationById(Long id);

    void deleteReservation(Long idReservation);

    Reservation updateReservation(Reservation reservation);

    Reservation ajouterReservation(long idBloc, long cinEtudiant);

    Reservation annulerReservation(long cinEtudiant);

    List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite);
}
