package org.example.exemple.Service;

import org.example.exemple.Entities.Chambre;
import org.example.exemple.Entities.TypeChambre;

import java.util.List;
import java.util.Optional;

public interface IChambreService {

    // Méthodes CRUD de base
    Chambre addChambre(Chambre chambre);

    List<Chambre> allChambres();

    Optional<Chambre> getChambreById(Long id);

    void deleteChambre(Long idChambre);

    Chambre updateChambre(Chambre chambre);

    List<Chambre> getChambresParNomUniversite(String nomUniversite);

    List<Chambre> getChambresParBlocEtType(long idBloc, TypeChambre typeC);

    List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(String nomUniversite, TypeChambre type);

}
