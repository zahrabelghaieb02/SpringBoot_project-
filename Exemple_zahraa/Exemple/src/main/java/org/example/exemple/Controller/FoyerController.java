package org.example.exemple.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.exemple.Entities.Foyer;
import org.example.exemple.Service.IFoyerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/foyers")
@Tag(name = "gestion des foyers")
public class FoyerController {

    private final IFoyerService foyerService;

    public FoyerController(IFoyerService foyerService) {
        this.foyerService = foyerService;
    }

    @Operation(description = "Ajouter un nouveau foyer")
    @PostMapping
    public Foyer create(@RequestBody Foyer foyer) {
        return foyerService.addFoyer(foyer);
    }

    @Operation(description = "Afficher tous les foyers")
    @GetMapping("/all")
    public List<Foyer> getAll() {
        return foyerService.allFoyers();
    }

    @Operation(description = "Afficher un foyer par ID")
    @GetMapping("/{id}")
    public Foyer getById(@PathVariable Long id) {
        return foyerService.getFoyerById(id)
                .orElseThrow(() -> new RuntimeException("Foyer non trouvé"));
    }

    @Operation(description = "Supprimer un foyer par ID")
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        foyerService.deleteFoyer(id);
    }

    @Operation(description = "Mettre à jour un foyer par ID")
    @PutMapping("/update/{id}")
    public Foyer update(@PathVariable Long id, @RequestBody Foyer foyer) {
        foyer.setIdFoyer(id);
        return foyerService.updateFoyer(foyer);
    }

    @Operation(description = "Ajouter un foyer avec ses blocs et l'affecter à une université")
    @PostMapping("/ajouterEtAffecter/{idUniversite}")
    public Foyer ajouterFoyerEtAffecterAUniversite(@RequestBody Foyer foyer, @PathVariable long idUniversite) {
        return foyerService.ajouterFoyerEtAffecterAUniversite(foyer, idUniversite);
    }
}
