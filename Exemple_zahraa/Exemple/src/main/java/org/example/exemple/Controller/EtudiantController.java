package org.example.exemple.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.exemple.Entities.Etudiant;
import org.example.exemple.Service.IEtudiantService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/etudiants")
@Tag(name = "gestion des etudiants")
public class EtudiantController {

    private final IEtudiantService etudiantService;

    public EtudiantController(IEtudiantService etudiantService) {
        this.etudiantService = etudiantService;
    }

    @Operation(description = "Ajouter un nouvel étudiant")
    @PostMapping
    public Etudiant create(@RequestBody Etudiant etudiant) {
        return etudiantService.addEtudiant(etudiant);
    }

    @Operation(description = "Afficher tous les étudiants")
    @GetMapping("/all")
    public List<Etudiant> getAll() {
        return etudiantService.allEtudiants();
    }

    @Operation(description = "Afficher un étudiant par ID")
    @GetMapping("/{id}")
    public Etudiant getById(@PathVariable Long id) {
        return etudiantService.getEtudiantById(id)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé"));
    }

    @Operation(description = "Supprimer un étudiant par ID")
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        etudiantService.deleteEtudiant(id);
    }

    @Operation(description = "Mettre à jour un étudiant par ID")
    @PutMapping("/update/{id}")
    public Etudiant update(@PathVariable Long id, @RequestBody Etudiant etudiant) {
        etudiant.setIdEtudiant(id);
        return etudiantService.updateEtudiant(etudiant);
    }
}

