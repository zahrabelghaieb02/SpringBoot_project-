package org.example.exemple.Entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "equipe")
@Data
public class Equipe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nom;
    private String specialite;
    @ManyToMany
    private java.util.List<Projet> projets;
    @ManyToOne
    private Entreprise entreprise;
}
