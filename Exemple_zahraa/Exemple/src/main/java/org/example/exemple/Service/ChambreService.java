package org.example.exemple.Service;

import lombok.RequiredArgsConstructor;
import org.example.exemple.Entities.Bloc;
import org.example.exemple.Entities.Chambre;
import org.example.exemple.Entities.Foyer;
import org.example.exemple.Entities.TypeChambre;
import org.example.exemple.Entities.Universite;
import org.example.exemple.Repository.ChambreRepository;
import org.example.exemple.Repository.UniversiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class ChambreService implements IChambreService {

    private final ChambreRepository chambreRepository;
    private final UniversiteRepository universiteRepository;

    public ChambreService(ChambreRepository chambreRepository, UniversiteRepository universiteRepository) {
        this.chambreRepository = chambreRepository;
        this.universiteRepository = universiteRepository;
    }

    // Méthodes CRUD de base
    @Override
    public Chambre addChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public List<Chambre> allChambres() {
        return chambreRepository.findAll();
    }

    @Override
    public Optional<Chambre> getChambreById(Long id) {
        return chambreRepository.findById(id);
    }

    @Override
    public void deleteChambre(Long idChambre) {
        chambreRepository.deleteById(idChambre);
    }

    @Override
    public Chambre updateChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public List<Chambre> getChambresParNomUniversite(String nomUniversite) {
        List<Chambre> chambres = new ArrayList<>();

        Optional<Universite> universiteOpt = universiteRepository.findByNomUniversite(nomUniversite);
        if (universiteOpt.isEmpty()) {
            return chambres;
        }
        Universite universite = universiteOpt.get();
        Foyer foyer = universite.getFoyer();
        if (foyer == null) {
            return chambres;
        }
        List<Bloc> blocs = foyer.getBloc();
        if (blocs != null && !blocs.isEmpty()) {
            for (Bloc bloc : blocs) {
                List<Chambre> chambresBloc = bloc.getChambre();
                if (chambresBloc != null && !chambresBloc.isEmpty()) {
                    chambres.addAll(chambresBloc);
                }
            }
        }
        return chambres;
    }

    @Override
    public List<Chambre> getChambresParBlocEtType(long idBloc, TypeChambre typeC) {
        return chambreRepository.findByTypeCAndBlocIdBloc(typeC, idBloc);
    }

    @Override
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(String nomUniversite, TypeChambre type) {
        List<Chambre> chambresNonReservees = new ArrayList<>();
        Optional<Universite> universiteOpt = universiteRepository.findByNomUniversite(nomUniversite);
        if (universiteOpt.isEmpty()) {
            return chambresNonReservees;
        }
        Universite universite = universiteOpt.get();
        Foyer foyer = universite.getFoyer();
        if (foyer == null) {
            return chambresNonReservees;
        }
        int anneeActuelle = java.time.LocalDate.now().getYear();
        List<Bloc> blocs = foyer.getBloc();
        if (blocs != null && !blocs.isEmpty()) {
            for (Bloc bloc : blocs) {
                List<Chambre> chambres = bloc.getChambre();
                if (chambres != null && !chambres.isEmpty()) {
                    for (Chambre chambre : chambres) {
                        if (chambre.getTypeC() == type) {
                            int capaciteMax = getCapaciteMaxChambre(type);
                            int nbReservationsActuelles = 0;
                            Set<org.example.exemple.Entities.Reservation> reservations = chambre.getReservation();
                            if (reservations != null) {
                                for (org.example.exemple.Entities.Reservation reservation : reservations) {
                                    if (reservation.isEstValide() &&
                                            reservation.getAnneeUniversitaire() != null) {
                                        java.util.Calendar cal = java.util.Calendar.getInstance();
                                        cal.setTime(reservation.getAnneeUniversitaire());
                                        int anneeReservation = cal.get(java.util.Calendar.YEAR);

                                        if (anneeReservation == anneeActuelle) {
                                            nbReservationsActuelles++;
                                        }
                                    }
                                }
                            }
                            if (nbReservationsActuelles < capaciteMax) {
                                chambresNonReservees.add(chambre);
                            }
                        }
                    }
                }
            }
        }
        return chambresNonReservees;
    }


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
}
