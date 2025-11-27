package org.example.exemple.mappers;
import org.example.exemple.DTO.EquipeDTO;
import org.example.exemple.Entities.Equipe;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface EquipeMapper {
    @Mapping(source = "nom", target = "nomEquipe")
    @Mapping(source = "specialite", target = "specialite")
    EquipeDTO toDto(Equipe equipe);

    @Mappings({
            @Mapping(source = "nomEquipe", target = "nom"),
            @Mapping(source = "specialite", target = "specialite")
    })
    Equipe toEntity(EquipeDTO dto);
}
