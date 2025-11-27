package org.example.exemple.Service;

import org.example.exemple.Entities.Foyer;
import org.example.exemple.Entities.Universite;

import java.util.List;
import java.util.Optional;

public interface IUniversiteService {

    Universite addUniversite(Universite universite);

    List<Universite> allUniversites();

    Optional<Universite> getUniversiteById(Long id);

    void deleteUniversite(Long idUniversite);

    Universite updateUniversite(Universite universite);

    Universite affecterFoyerToUniversite(Universite universite);

    Universite affecterFoyerToUniversite(long iduniversite, Foyer foyer);

    Universite affecterFoyerAUniversite(long idFoyer, String nomUniversite);

    Universite desaffecterFoyerAUniversite(long idUniversite);

}
