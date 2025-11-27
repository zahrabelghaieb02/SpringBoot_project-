package org.example.exemple.Service;

import org.example.exemple.Entities.Bloc;

import java.util.List;
import java.util.Optional;

public interface IBlocService {

    Bloc addBloc(Bloc bloc);

    List<Bloc> allBlocs();

    Optional<Bloc> getBlocById(Long id);

    void deleteBloc(Long idBloc);

    Bloc updateBloc(Bloc bloc);

    Bloc affecterChambresABloc(List<Long> numChambre, long idBloc);

}
