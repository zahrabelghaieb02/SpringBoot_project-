package org.example.exemple.mappers;
import org.example.exemple.DTO.ProjetDTO;
import org.example.exemple.Entities.Projet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")

public interface ProjetMapper {
    @Mapping(source = "nom", target = "libelleProjet")
    ProjetDTO toDto(Projet projet);
}
