package org.example.exemple.Service;

import org.example.exemple.Entities.*;
import org.example.exemple.Repository.BlocRepository;
import org.example.exemple.Repository.ChambreRepository;
import org.example.exemple.Repository.EtudiantRepository;
import org.example.exemple.Repository.ReservationRepository;
import org.example.exemple.Repository.UniversiteRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class ReservationService implements IReservationService {

    private final ReservationRepository reservationRepository;
    private final BlocRepository blocRepository;
    private final ChambreRepository chambreRepository;
    private final EtudiantRepository etudiantRepository;
    private final UniversiteRepository universiteRepository;

    public ReservationService(ReservationRepository reservationRepository,
                            BlocRepository blocRepository,
                            ChambreRepository chambreRepository,
                            EtudiantRepository etudiantRepository,
                            UniversiteRepository universiteRepository) {
        this.reservationRepository = reservationRepository;
        this.blocRepository = blocRepository;
        this.chambreRepository = chambreRepository;
        this.etudiantRepository = etudiantRepository;
        this.universiteRepository = universiteRepository;
    }

    @Override
    public Reservation addReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> allReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Optional<Reservation> getReservationById(Long id) {
        return reservationRepository.findById(id);
    }

    @Override
    public void deleteReservation(Long idReservation) {
        reservationRepository.deleteById(idReservation);
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation ajouterReservation(long idBloc, long cinEtudiant) {
        Optional<Bloc> blocOpt = blocRepository.findById(idBloc);
        if (blocOpt.isEmpty()) {
            return null;
        }
        Bloc bloc = blocOpt.get();
        Optional<Etudiant> etudiantOpt = etudiantRepository.findByCin(cinEtudiant);
        if (etudiantOpt.isEmpty()) {
            return null;
        }
        Etudiant etudiant = etudiantOpt.get();
        List<Chambre> chambres = chambreRepository.findByBlocIdBloc(idBloc);
        if (chambres == null || chambres.isEmpty()) {
            return null;
        }
        Chambre chambreDisponible = null;
        for (Chambre chambre : chambres) {
            int capaciteMax = getCapaciteMaxChambre(chambre.getTypeC());
            Set<Reservation> reservations = chambre.getReservation();
            int nbReservations = (reservations != null) ? reservations.size() : 0;

            if (nbReservations < capaciteMax) {
                chambreDisponible = chambre;
                break;
            }
        }
        if (chambreDisponible == null) {
            return null;
        }
        Reservation reservation = new Reservation();
        int anneeUniversitaire = LocalDate.now().getYear();
        String numReservation = chambreDisponible.getNumeroChambre() + "-" + bloc.getNomBloc() + "-" + anneeUniversitaire;
        reservation.setNumReservation(numReservation);
        reservation.setEstValide(true);
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, anneeUniversitaire);
        cal.set(Calendar.MONTH, Calendar.SEPTEMBER);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        reservation.setAnneeUniversitaire(cal.getTime());
        List<Etudiant> etudiants = new ArrayList<>();
        etudiants.add(etudiant);
        reservation.setEtudiant(etudiants);
        Reservation savedReservation = reservationRepository.save(reservation);
        if (chambreDisponible.getReservation() == null) {
            chambreDisponible.setReservation(new HashSet<>());
        }
        chambreDisponible.getReservation().add(savedReservation);
        chambreRepository.save(chambreDisponible);

        return savedReservation;
    }

    /**
     * Retourne la capacité maximale d'une chambre selon son type
     */
    private int getCapaciteMaxChambre(TypeChambre typeChambre) {
        switch (typeChambre) {
            case SIMPLE:
                return 1;
            case DOUBLE:
                return 2;
            case TRIPLE:
                return 3;
            default:
                return 0;
        }
    }

    @Override
    public Reservation annulerReservation(long cinEtudiant) {
        Optional<Etudiant> etudiantOpt = etudiantRepository.findByCin(cinEtudiant);
        if (etudiantOpt.isEmpty()) {
            return null;
        }
        Etudiant etudiant = etudiantOpt.get();
        Reservation reservationActive = null;
        if (etudiant.getReservation() != null) {
            for (Reservation res : etudiant.getReservation()) {
                if (res.isEstValide()) {
                    reservationActive = res;
                    break;
                }
            }
        }
        if (reservationActive == null) {
            return null;
        }
        reservationActive.setEstValide(false);
        if (reservationActive.getEtudiant() != null) {
            reservationActive.getEtudiant().remove(etudiant);
        }
        List<Chambre> toutesLesChambres = chambreRepository.findAll();
        for (Chambre chambre : toutesLesChambres) {
            if (chambre.getReservation() != null && chambre.getReservation().contains(reservationActive)) {
                chambre.getReservation().remove(reservationActive);
                chambreRepository.save(chambre);
                break;
            }
        }
        return reservationRepository.save(reservationActive);
    }

    @Override
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite) {
        List<Reservation> reservationsFiltrees = new ArrayList<>();
        Optional<Universite> universiteOpt = universiteRepository.findByNomUniversite(nomUniversite);
        if (universiteOpt.isEmpty()) {
            return reservationsFiltrees;
        }
        Universite universite = universiteOpt.get();
        Foyer foyer = universite.getFoyer();
        if (foyer == null) {
            return reservationsFiltrees;
        }
        List<Bloc> blocs = foyer.getBloc();
        if (blocs != null && !blocs.isEmpty()) {
            for (Bloc bloc : blocs) {
                List<Chambre> chambres = bloc.getChambre();
                if (chambres != null && !chambres.isEmpty()) {
                    for (Chambre chambre : chambres) {
                        Set<Reservation> reservations = chambre.getReservation();
                        if (reservations != null && !reservations.isEmpty()) {
                            for (Reservation reservation : reservations) {
                                if (reservation.getAnneeUniversitaire() != null &&
                                    isSameYear(reservation.getAnneeUniversitaire(), anneeUniversite)) {
                                    reservationsFiltrees.add(reservation);
                                }
                            }
                        }
                    }
                }
            }
        }
        return reservationsFiltrees;
    }

    private boolean isSameYear(Date date1, Date date2) {
        Calendar cal1 = Calendar.getInstance();
        cal1.setTime(date1);
        Calendar cal2 = Calendar.getInstance();
        cal2.setTime(date2);
        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR);
    }
}
