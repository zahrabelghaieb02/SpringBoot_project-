package org.example.exemple.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.exemple.Entities.Reservation;
import org.example.exemple.Service.IReservationService;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.List;

@RestController
@RequestMapping("/reservations")
@CrossOrigin(origins = "*")
@Tag(name = "gestion des reservations")
public class ReservationController {

    private final IReservationService reservationService;

    public ReservationController(IReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @Operation(description = "Ajouter une nouvelle réservation")
    @PostMapping
    public Reservation create(@RequestBody Reservation reservation) {
        return reservationService.addReservation(reservation);
    }

    @Operation(description = "Afficher toutes les réservations")
    @GetMapping("/all")
    public List<Reservation> getAll() {
        return reservationService.allReservations();
    }

    @Operation(description = "Afficher une réservation par ID")
    @GetMapping("/{id}")
    public Reservation getById(@PathVariable Long id) {
        return reservationService.getReservationById(id)
                .orElseThrow(() -> new RuntimeException("Réservation non trouvée"));
    }

    @Operation(description = "Supprimer une réservation par ID")
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        reservationService.deleteReservation(id);
    }
    @Operation(description = "Mettre à jour une réservation par ID")
    @PutMapping("/update/{id}")
    public Reservation update(@PathVariable Long id, @RequestBody Reservation reservation) {
        reservation.setIdReservation(id);
        return reservationService.updateReservation(reservation);
    }
    @Operation(description = "Ajouter une réservation et l'affecter à une chambre disponible dans le bloc et à un étudiant")
    @PostMapping("/ajouter/{idBloc}/{cinEtudiant}")
    public Reservation ajouterReservation(@PathVariable long idBloc, @PathVariable long cinEtudiant) {
        return reservationService.ajouterReservation(idBloc, cinEtudiant);
    }
    @Operation(description = "Annuler une réservation d'un étudiant (met estValide à false et désaffecte l'étudiant et la chambre)")
    @PutMapping("/annuler/{cinEtudiant}")
    public Reservation annulerReservation(@PathVariable long cinEtudiant) {
        return reservationService.annulerReservation(cinEtudiant);
    }
    @Operation(description = "Récupérer les réservations par année universitaire et nom d'université")
    @GetMapping("/annee/{anneeUniversite}/universite/{nomUniversite}")
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(
            @PathVariable String anneeUniversite,
            @PathVariable String nomUniversite) throws ParseException {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy");
            java.util.Date date = sdf.parse(anneeUniversite);
            return reservationService.getReservationParAnneeUniversitaireEtNomUniversite(date, nomUniversite);

    }
}
