package org.example.exemple.Repository;

import org.example.exemple.Entities.ProjetDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjetDetailRepoditory extends JpaRepository<ProjetDetail, Long>
{

}
