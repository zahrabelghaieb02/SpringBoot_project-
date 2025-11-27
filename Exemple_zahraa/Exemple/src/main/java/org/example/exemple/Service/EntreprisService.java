package org.example.exemple.Service;

import lombok.AllArgsConstructor;
import org.example.exemple.DTO.EntrepriseDTO;
import org.example.exemple.Entities.Entreprise;
import org.example.exemple.Repository.EntrepriseRepository;
import org.example.exemple.mappers.EntreprisMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@AllArgsConstructor
@Service
public class EntreprisService {
    private final EntrepriseRepository entrepriseRepository;
    private final EntreprisMapper entreprisMapper;
    // Récupérer une entreprise par ID et la convertir en DTO
    public EntrepriseDTO getEntrepriseById(Long id) {
        Entreprise entreprise = entrepriseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entreprise introuvable !"));

        return entreprisMapper.toDto(entreprise);
    }
    // Récupérer toutes les entreprises en DTO
    public List<EntrepriseDTO> getAllEntreprises() {
        return entrepriseRepository.findAll()
                .stream()
                .map(entreprisMapper::toDto)
                .collect(Collectors.toList());
    }

    // Ajouter une entreprise à partir d'un DTO
    public EntrepriseDTO addEntreprise(EntrepriseDTO entrepriseDTO) {
        Entreprise entreprise = entreprisMapper.toEntity(entrepriseDTO);
        Entreprise saved = entrepriseRepository.save(entreprise);
        return entreprisMapper.toDto(saved);
    }
    // Mettre à jour une entreprise à partir d'un DTO (id doit être défini dans l'entité)
    public EntrepriseDTO updateEntreprise(Long id, EntrepriseDTO entrepriseDTO) {
        Entreprise entreprise = entreprisMapper.toEntity(entrepriseDTO);
        entreprise.setId(id);
        Entreprise saved = entrepriseRepository.save(entreprise);
        return entreprisMapper.toDto(saved);
    }
    // Supprimer une entreprise
    public void deleteEntreprise(Long id) {
        entrepriseRepository.deleteById(id);
    }
}
