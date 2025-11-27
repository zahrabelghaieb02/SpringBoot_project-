package org.example.exemple.Service;

import org.example.exemple.DTO.ProjetDetailDTO;
import org.example.exemple.Entities.ProjetDetail;
import org.example.exemple.Repository.ProjetDetailRepoditory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;

@Service
public class DTOservice {

    @Autowired
    private ProjetDetailRepoditory projetDetailRepoditory; // injection de champ

    public ProjetDetailDTO getDetailPojet(long id) {
        ProjetDetail detail = projetDetailRepoditory.findById(id)
                .orElseThrow(() -> new RuntimeException("Projet not found"));
        return convertToDTO(detail);
    }

    public ProjetDetailDTO convertToDTO(ProjetDetail projetDetail) {
        ProjetDetailDTO dto = new ProjetDetailDTO();
        dto.setDescription(projetDetail.getDescription());
        dto.setTechnologie(projetDetail.getTechnologie());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        if (projetDetail.getDateDebut() != null) {
            dto.setDateDebut(projetDetail.getDateDebut().format(formatter));
        } else {
            dto.setDateDebut(null);
        }
        return dto;
    }
}