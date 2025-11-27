package org.example.exemple.Repository;

import org.example.exemple.Entities.Bloc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlocRepository extends JpaRepository<Bloc, Long> {

//    // Méthodes de requête personnalisées
//    List<Bloc> findByNomBloc(String nomBloc);
//    List<Bloc> findByCapaciteBlocGreaterThan(Long capacite);
//    List<Bloc> findByFoyerIdFoyer(Long idFoyer);
//    List<Bloc> findByNomBlocContainingIgnoreCase(String nomBloc);
}
