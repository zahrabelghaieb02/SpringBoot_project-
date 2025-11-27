package org.example.exemple.Repository;
import org.example.exemple.Entities.Entreprise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface EntrepriseRepository extends JpaRepository <Entreprise, Long> {
}
