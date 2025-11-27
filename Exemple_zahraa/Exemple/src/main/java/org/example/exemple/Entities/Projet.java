package org.example.exemple.Entities;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "projet")
@Data
public class Projet
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nom;
    @OneToOne(mappedBy = "projet", cascade = CascadeType.ALL)
    private ProjetDetail projetDetail;
    @ManyToMany(mappedBy = "projets")
    private java.util.List<Equipe> equipes;
    @ManyToOne
    private Entreprise entreprise;
}
