package org.example.exemple.DTO;

public class ProjetDetailDTO {
    private String description;
    private String technologie;
    private String dateDebut;

    public ProjetDetailDTO(String description, String technologie, String dateDebut) {
        this.description = description;
        this.technologie = technologie;
        this.dateDebut = dateDebut;
    }

    public ProjetDetailDTO() {
    }




    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTechnologie() {
        return technologie;
    }

    public void setTechnologie(String technologie) {
        this.technologie = technologie;
    }
    public String getDateDebut() {
        return dateDebut;
    }
    public void setDateDebut(String dateDebut) {
        this.dateDebut = dateDebut;
    }
}
