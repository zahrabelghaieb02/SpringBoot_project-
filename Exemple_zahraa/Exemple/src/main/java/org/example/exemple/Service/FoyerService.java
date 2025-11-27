package org.example.exemple.Service;

import org.example.exemple.Entities.Bloc;
import org.example.exemple.Entities.Foyer;
import org.example.exemple.Entities.Universite;
import org.example.exemple.Repository.BlocRepository;
import org.example.exemple.Repository.FoyerRepository;
import org.example.exemple.Repository.UniversiteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FoyerService implements IFoyerService {

    private final FoyerRepository foyerRepository;
    private final UniversiteRepository universiteRepository;
    private final BlocRepository blocRepository;

    public FoyerService(FoyerRepository foyerRepository, UniversiteRepository universiteRepository, BlocRepository blocRepository) {
        this.foyerRepository = foyerRepository;
        this.universiteRepository = universiteRepository;
        this.blocRepository = blocRepository;
    }

    @Override
    public Foyer addFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public List<Foyer> allFoyers() {
        return foyerRepository.findAll();
    }
    @Override
    public Optional<Foyer> getFoyerById(Long id) {
        return foyerRepository.findById(id);
    }
    @Override
    public void deleteFoyer(Long idFoyer) {
        foyerRepository.deleteById(idFoyer);
    }
    @Override
    public Foyer updateFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }
    @Override
    public Foyer ajouterFoyerEtAffecterAUniversite(Foyer foyer, long idUniversite) {
        Optional<Universite> universiteOpt = universiteRepository.findById(idUniversite);
        if (universiteOpt.isEmpty()) {
            return null;
        }
        Universite universite = universiteOpt.get();

        Foyer savedFoyer = foyerRepository.save(foyer);

        if (foyer.getBloc() != null && !foyer.getBloc().isEmpty()) {
            for (Bloc bloc : foyer.getBloc()) {
                bloc.setFoyer(savedFoyer);
                blocRepository.save(bloc);
            }
        }
        universite.setFoyer(savedFoyer);
        universiteRepository.save(universite);
        return foyerRepository.findById(savedFoyer.getIdFoyer()).orElse(savedFoyer);
    }
}
