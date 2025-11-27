package org.example.exemple.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.exemple.Entities.Universite;
import org.example.exemple.Service.IUniversiteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/universites")
@CrossOrigin(origins = "*")
@Tag(name = "gestion des universites")
public class UniversiteController {

    private final IUniversiteService universiteService;

    public UniversiteController(IUniversiteService universiteService) {
        this.universiteService = universiteService;
    }

    @Operation(description = "Ajouter une nouvelle université")
    @PostMapping
    public Universite create(@RequestBody Universite universite) {
        return universiteService.addUniversite(universite);
    }

    @Operation(description = "Afficher toutes les universités")
    @GetMapping("/all")
    public List<Universite> getAll() {
        return universiteService.allUniversites();
    }

    @Operation(description = "Afficher une université par ID")
    @GetMapping("/{id}")
    public Universite getById(@PathVariable Long id) {
        return universiteService.getUniversiteById(id)
                .orElseThrow(() -> new RuntimeException("Université non trouvée"));
    }

    @Operation(description = "Supprimer une université par ID")
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        universiteService.deleteUniversite(id);
    }

    @Operation(description = "Mettre à jour une université par ID")
    @PutMapping("/update/{id}")
    public Universite update(@PathVariable Long id, @RequestBody Universite universite) {
        universite.setIdUniversite(id);
        return universiteService.updateUniversite(universite);
    }
    @Operation(description = "affecterFoyerToUniversite(Universite universite)")
    @PutMapping("/affecter")
    public Universite affecter(@RequestBody Universite universite) {
        return universiteService.affecterFoyerToUniversite(universite);
    }

    @Operation(description = "affecterFoyerToUniversite(long iduniversite, Foyer foyer)")
    @PutMapping("/affecter/{iduniversite}")
    public Universite affecter(@PathVariable long iduniversite, @RequestBody org.example.exemple.Entities.Foyer foyer) {
        return universiteService.affecterFoyerToUniversite(iduniversite, foyer);
    }

    @Operation(description = "Affecter un foyer à une université via idFoyer et nomUniversite")
    @PutMapping("/affecter/{idFoyer}/byName")
    public Universite affecterParIdFoyerEtNom(@PathVariable long idFoyer, @RequestParam String nomUniversite) {
        return universiteService.affecterFoyerAUniversite(idFoyer, nomUniversite);
    }

    @Operation(description = "Désaffecter un foyer d'une université via idUniversite")
    @PutMapping("/desaffecter/{idUniversite}")
    public Universite desaffecterFoyerDeLUniversite(@PathVariable long idUniversite) {
        return universiteService.desaffecterFoyerAUniversite(idUniversite);
    }

}
