package org.example.exemple.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.Set;

@Entity
public class Chambre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idChambre;

    private Long numeroChambre;
    private String type;

    @Enumerated(EnumType.STRING)
    private TypeChambre typeC;

    @ManyToOne
    @JsonIgnore
    private Bloc bloc;

    @OneToMany
    @JsonIgnore
    private Set<Reservation> reservation;

    // Constructeur par défaut
    public Chambre() {
    }

    // Constructeur SANS l'ID (qui sera généré automatiquement)
    public Chambre(String type, TypeChambre typeC, Bloc bloc, Set<Reservation> reservation) {
        this.type = type;
        this.typeC = typeC;
        this.bloc = bloc;
        this.reservation = reservation;
    }


    public Chambre(String type, TypeChambre typeC) {
        this.type = type;
        this.typeC = typeC;
    }

    // Getters et Setters
    public Long getIdChambre() {
        return idChambre;
    }

    public void setIdChambre(Long idChambre) {
        this.idChambre = idChambre;
    }

    public Long getNumeroChambre() {
        return numeroChambre;
    }

    public void setNumeroChambre(Long numeroChambre) {
        this.numeroChambre = numeroChambre;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public TypeChambre getTypeC() {
        return typeC;
    }

    public void setTypeC(TypeChambre typeC) {
        this.typeC = typeC;
    }

    public Bloc getBloc() {
        return bloc;
    }

    public void setBloc(Bloc bloc) {
        this.bloc = bloc;
    }

    public Set<Reservation> getReservation() {
        return reservation;
    }

    public void setReservation(Set<Reservation> reservation) {
        this.reservation = reservation;
    }
}
