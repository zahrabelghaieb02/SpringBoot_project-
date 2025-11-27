package org.example.exemple.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.exemple.DTO.EntrepriseDTO;
import org.example.exemple.Service.EntreprisService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/entreprises")
@Tag(name = "gestion des entreprises")
public class EntrepriseController {

    private final EntreprisService entreprisService;

    public EntrepriseController(EntreprisService entreprisService) {
        this.entreprisService = entreprisService;
    }

    @Operation(description = "Ajouter une nouvelle entreprise")
    @PostMapping
    public EntrepriseDTO createEntreprise(@RequestBody EntrepriseDTO entrepriseDTO) {
        return entreprisService.addEntreprise(entrepriseDTO);
    }

    @Operation(description = "Afficher toutes les entreprises")
    @GetMapping("/all")
    public List<EntrepriseDTO> getAllEntreprises() {
        return entreprisService.getAllEntreprises();
    }

    @Operation(description = "Afficher une entreprise par son ID")
    @GetMapping("/{id}")
    public EntrepriseDTO getEntrepriseById(@PathVariable Long id) {
        return entreprisService.getEntrepriseById(id);
    }

    @Operation(description = "Supprimer une entreprise par son ID")
    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entreprisService.deleteEntreprise(id);
    }

    @Operation(description = "Mettre à jour une entreprise par son ID")
    @PutMapping("/update/{id}")
    public EntrepriseDTO updateEntreprise(@PathVariable Long id, @RequestBody EntrepriseDTO entrepriseDTO) {
        return entreprisService.updateEntreprise(id, entrepriseDTO);
    }
}
