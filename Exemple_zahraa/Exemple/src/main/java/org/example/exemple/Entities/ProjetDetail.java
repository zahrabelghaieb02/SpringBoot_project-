package org.example.exemple.Entities;

import jakarta.persistence.*;

import java.time.LocalDate;
@Table(name = "projet_detail")
@Entity
public class ProjetDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String description;
    private String technologie;
    private long cout;
    private LocalDate dateDebut;
    @OneToOne
    private Projet projet;

    public ProjetDetail(long id, String description, String technologie, long cout, LocalDate dateDebut) {
        this.id = id;
        this.description = description;
        this.technologie = technologie;
        this.cout = cout;
        this.dateDebut = dateDebut;
    }
    public ProjetDetail() {

    }

    public long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public String getTechnologie() {
        return technologie;
    }

    public long getCout() {
        return cout;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTechnologie(String technologie) {
        this.technologie = technologie;
    }

    public void setCout(long cout) {
        this.cout = cout;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }
}
