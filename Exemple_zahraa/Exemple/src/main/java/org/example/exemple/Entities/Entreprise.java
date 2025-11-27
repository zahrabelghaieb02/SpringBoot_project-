package org.example.exemple.Entities;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "entreprise")
public class Entreprise {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nom;
    private String adresse;
    @OneToMany(mappedBy = "entreprise")
    private java.util.List<Equipe> equipes;
}
