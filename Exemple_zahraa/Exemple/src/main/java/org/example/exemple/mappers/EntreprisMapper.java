package org.example.exemple.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.example.exemple.DTO.EntrepriseDTO;
import org.example.exemple.Entities.Entreprise;
@Mapper(componentModel = "spring")
public interface EntreprisMapper {
    @Mapping(source = "nom", target = "nomEntreprise")
    @Mapping(source = "adresse", target = "adresseEntreprise")
    EntrepriseDTO toDto(Entreprise entreprise);

    @Mappings({
            @Mapping(source = "nomEntreprise", target = "nom"),
            @Mapping(source = "adresseEntreprise", target = "adresse")
    })
    Entreprise toEntity(EntrepriseDTO dto);
}
