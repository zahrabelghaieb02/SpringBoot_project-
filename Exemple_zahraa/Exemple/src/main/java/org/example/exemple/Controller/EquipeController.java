package org.example.exemple.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.exemple.DTO.EquipeDTO;
import org.example.exemple.Service.EquipeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipes")
@Tag(name = "gestion des equipes")
public class EquipeController {

    private final EquipeService equipeService;

    public EquipeController(EquipeService equipeService) {
        this.equipeService = equipeService;
    }

    @Operation(description = "Ajouter une nouvelle équipe")
    @PostMapping
    public EquipeDTO createEquipe(@RequestBody EquipeDTO equipeDTO) {
        return equipeService.addEquipe(equipeDTO);
    }

    @Operation(description = "Afficher toutes les équipes")
    @GetMapping("/all")
    public List<EquipeDTO> getAllEquipes() {
        return equipeService.getAllEquipes();
    }

    @Operation(description = "Afficher une équipe par son ID")
    @GetMapping("/{id}")
    public EquipeDTO getEquipeById(@PathVariable Long id) {
        return equipeService.getEquipeById(id);
    }

    @Operation(description = "Supprimer une équipe par son ID")
    @DeleteMapping("/delete/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }

    @Operation(description = "Mettre à jour une équipe par son ID")
    @PutMapping("/update/{id}")
    public EquipeDTO updateEquipe(@PathVariable Long id, @RequestBody EquipeDTO equipeDTO) {
        return equipeService.updateEquipe(id, equipeDTO);
    }
}
