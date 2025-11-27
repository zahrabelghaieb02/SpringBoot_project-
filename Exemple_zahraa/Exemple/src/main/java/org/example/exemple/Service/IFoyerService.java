package org.example.exemple.Service;

import org.example.exemple.Entities.Foyer;

import java.util.List;
import java.util.Optional;

public interface IFoyerService {

    Foyer addFoyer(Foyer foyer);

    List<Foyer> allFoyers();

    Optional<Foyer> getFoyerById(Long id);

    void deleteFoyer(Long idFoyer);

    Foyer updateFoyer(Foyer foyer);

    // Nouvelle méthode demandée : ajouter un foyer avec ses blocs et l'affecter à une université
    Foyer ajouterFoyerEtAffecterAUniversite(Foyer foyer, long idUniversite);
}
