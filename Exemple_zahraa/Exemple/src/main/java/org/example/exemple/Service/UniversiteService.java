package org.example.exemple.Service;

import org.example.exemple.Entities.Foyer;
import org.example.exemple.Entities.Universite;
import org.example.exemple.Repository.FoyerRepository;
import org.example.exemple.Repository.UniversiteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UniversiteService implements IUniversiteService {

    private final UniversiteRepository universiteRepository;
    private final FoyerRepository foyerRepository;

    public UniversiteService(UniversiteRepository universiteRepository, FoyerRepository foyerRepository) {
        this.universiteRepository = universiteRepository;
        this.foyerRepository = foyerRepository;
    }

    @Override
    public Universite addUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public List<Universite> allUniversites() {
        return universiteRepository.findAll();
    }

    @Override
    public Optional<Universite> getUniversiteById(Long id) {
        return universiteRepository.findById(id);
    }

    @Override
    public void deleteUniversite(Long idUniversite) {
        universiteRepository.deleteById(idUniversite);
    }

    @Override
    public Universite updateUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public Universite affecterFoyerToUniversite(Universite universite) {

        return universiteRepository.save(universite);
    }

    @Override
    public Universite affecterFoyerToUniversite(long iduniversite, Foyer foyer) {
       Optional<Universite> universiteOpt = universiteRepository.findById(iduniversite);
       if (universiteOpt.isEmpty()) {
           return null;
       }
       Universite universite = universiteOpt.get();
       universite.setFoyer(foyer);
       return universiteRepository.save(universite);
    }

    @Override
    public Universite affecterFoyerAUniversite(long idFoyer, String nomUniversite) {
        Optional<Foyer> foyerOpt = foyerRepository.findById(idFoyer);
        if (foyerOpt.isEmpty()) {
            return null;
        }
        Optional<Universite> universiteOpt = universiteRepository.findByNomUniversite(nomUniversite);
        if (universiteOpt.isEmpty()) {
            return null;
        }
        Universite universite = universiteOpt.get();
        universite.setFoyer(foyerOpt.get());
        return universiteRepository.save(universite);
    }

    @Override
    public Universite desaffecterFoyerAUniversite(long idUniversite) {
        Optional<Universite> universiteOpt = universiteRepository.findById(idUniversite);
        if (universiteOpt.isEmpty()) {
            return null;
        }
        Universite universite = universiteOpt.get();
        universite.setFoyer(null);
        return universiteRepository.save(universite);
    }
}
