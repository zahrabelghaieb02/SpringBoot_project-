package org.example.exemple.Service;

import lombok.RequiredArgsConstructor;
import org.example.exemple.DTO.EquipeDTO;
import org.example.exemple.Entities.Equipe;
import org.example.exemple.Repository.EquipeRepository;
import org.example.exemple.mappers.EquipeMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class EquipeService {

    private final EquipeRepository equipeRepository;
    private final EquipeMapper equipeMapper;

    // Récupérer une équipe par ID et la convertir en DTO
    public EquipeDTO getEquipeById(Long id) {
        Equipe equipe = equipeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipe introuvable !"));

        return equipeMapper.toDto(equipe);
    }

    // Récupérer toutes les équipes en DTO
    public List<EquipeDTO> getAllEquipes() {
        return equipeRepository.findAll()
                .stream()
                .map(equipeMapper::toDto)
                .collect(Collectors.toList());
    }

    // Ajouter une équipe à partir d'un DTO
    public EquipeDTO addEquipe(EquipeDTO equipeDTO) {
        Equipe equipe = equipeMapper.toEntity(equipeDTO);
        Equipe saved = equipeRepository.save(equipe);
        return equipeMapper.toDto(saved);
    }

    // Mettre à jour une équipe
    public EquipeDTO updateEquipe(Long id, EquipeDTO equipeDTO) {
        Equipe equipe = equipeMapper.toEntity(equipeDTO);
        equipe.setId(id);
        Equipe saved = equipeRepository.save(equipe);
        return equipeMapper.toDto(saved);
    }

    // Supprimer une équipe
    public void deleteEquipe(Long id) {
        equipeRepository.deleteById(id);
    }
}
