package org.example.exemple.Entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Cascade;

@Setter
@Getter
@Entity
public class Universite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idUniversite;
    private String nomUniversite;
    private String adresse;

    @OneToOne(cascade = CascadeType.ALL)
    private Foyer foyer;
    public Universite(String nomUniversite, String adresse) {
        this.nomUniversite = nomUniversite;
        this.adresse = adresse;
    }
    public Universite() {
    }


}
