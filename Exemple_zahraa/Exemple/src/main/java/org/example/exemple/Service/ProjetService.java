package org.example.exemple.Service;
import lombok.RequiredArgsConstructor;
import org.example.exemple.DTO.ProjetDTO;
import org.example.exemple.Entities.Projet;
import org.example.exemple.Repository.ProjetRepository;
import org.example.exemple.mappers.ProjetMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
@RequiredArgsConstructor
public class ProjetService {
    private final ProjetRepository projetRepository;
    private final ProjetMapper projetMapper;

    // Récupérer un projet par ID et le convertir en DTO
    public ProjetDTO getProjetById(Long id) {
        Projet projet = projetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Projet introuvable !"));

        return projetMapper.toDto(projet);
    }

    // Récupérer tous les projets en DTO
    public List<ProjetDTO> getAllProjets() {
        return projetRepository.findAll()
                .stream()
                .map(projetMapper::toDto)
                .collect(Collectors.toList());
    }

    // Ajouter un projet à partir de l'entité
    public ProjetDTO addProjet(Projet projet) {
        Projet saved = projetRepository.save(projet);
        return projetMapper.toDto(saved);
    }

    // Supprimer un projet
    public void deleteProjet(Long id) {
        projetRepository.deleteById(id);
    }
}
