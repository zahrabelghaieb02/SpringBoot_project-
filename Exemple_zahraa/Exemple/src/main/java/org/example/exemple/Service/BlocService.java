package org.example.exemple.Service;

import org.example.exemple.Entities.Bloc;
import org.example.exemple.Entities.Chambre;
import org.example.exemple.Repository.BlocRepository;
import org.example.exemple.Repository.ChambreRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BlocService implements IBlocService {

    private final BlocRepository blocRepository;
    private final ChambreRepository chambreRepository;

    public BlocService(BlocRepository blocRepository, ChambreRepository chambreRepository) {
        this.blocRepository = blocRepository;
        this.chambreRepository = chambreRepository;
    }

    @Override
    public Bloc addBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }
    @Override
    public List<Bloc> allBlocs() {
        return blocRepository.findAll();
    }
    @Override
    public Optional<Bloc> getBlocById(Long id) {
        return blocRepository.findById(id);
    }
    @Override
    public void deleteBloc(Long idBloc) {
        blocRepository.deleteById(idBloc);
    }
    @Override
    public Bloc updateBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }
    @Override
    public Bloc affecterChambresABloc(List<Long> numChambre, long idBloc) {
        Optional<Bloc> blocOpt = blocRepository.findById(idBloc);
        if (blocOpt.isEmpty()) {
            return null;
        }
        Bloc bloc = blocOpt.get();
        if (bloc.getChambre() == null) {
            bloc.setChambre(new java.util.ArrayList<>());
        }
        for (Long idChambre : numChambre) {
            Optional<Chambre> chambreOpt = chambreRepository.findById(idChambre);
            if (chambreOpt.isPresent()) {
                Chambre chambre = chambreOpt.get();
                if (!bloc.getChambre().contains(chambre)) {
                    bloc.getChambre().add(chambre);
                }
            }
        }
        return blocRepository.save(bloc);
    }
}
