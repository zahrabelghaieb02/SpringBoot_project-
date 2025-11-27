package org.example.exemple.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
@Data
@Entity
public class Foyer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idFoyer;
    private String nomFoyer;
    private long capaciteFoyer;

    @OneToOne(mappedBy = "foyer")
    @JsonIgnore
    private Universite universite;

    @OneToMany(mappedBy = "foyer")
    @JsonIgnore
    private List<Bloc> bloc;

    public Foyer(String nomFoyer, long capaciteFoyer, List<Bloc> bloc) {
        this.nomFoyer = nomFoyer;
        this.capaciteFoyer = capaciteFoyer;
        this.bloc = bloc;
    }
    public Foyer() {
    }

    public long getIdFoyer() {
        return idFoyer;
    }

    public void setIdFoyer(long idFoyer) {
        this.idFoyer = idFoyer;
    }

    public String getNomFoyer() {
        return nomFoyer;
    }

    public void setNomFoyer(String nomFoyer) {
        this.nomFoyer = nomFoyer;
    }

    public long getCapaciteFoyer() {
        return capaciteFoyer;
    }

    public void setCapaciteFoyer(long capaciteFoyer) {
        this.capaciteFoyer = capaciteFoyer;
    }



    public List<Bloc> getBloc() {
        return bloc;
    }

    public void setBloc(List<Bloc> bloc) {
        this.bloc = bloc;
    }
}
