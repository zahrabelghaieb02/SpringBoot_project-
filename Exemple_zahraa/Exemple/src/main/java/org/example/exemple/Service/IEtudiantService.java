package org.example.exemple.Service;
import org.example.exemple.Entities.Etudiant;

import java.util.List;
import java.util.Optional;

public interface IEtudiantService {

    Etudiant addEtudiant(Etudiant etudiant);

    List<Etudiant> allEtudiants();

    Optional<Etudiant> getEtudiantById(Long id);

    void deleteEtudiant(Long idEtudiant);

    Etudiant updateEtudiant(Etudiant etudiant);
}
