package org.example.exemple.Repository;

import org.example.exemple.Entities.Chambre;
import org.example.exemple.Entities.TypeChambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {

    // Méthode pour récupérer les chambres d'un bloc
    List<Chambre> findByBlocIdBloc(Long idBloc);

    // Solution 1 : Avec Keywords Spring Data (Derived Query Methods)
    List<Chambre> findByTypeCAndBlocIdBloc(TypeChambre typeC, Long idBloc);
}
