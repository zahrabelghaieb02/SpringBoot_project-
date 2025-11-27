package org.example.exemple.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.exemple.Entities.Chambre;
import org.example.exemple.Entities.TypeChambre;
import org.example.exemple.Service.IChambreService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chambres")
@CrossOrigin(origins = "*")
@Tag(name="gestion des chambres")
public class ChambreController {
    private final IChambreService chambreService;

    public ChambreController(IChambreService chambreService) {
        this.chambreService = chambreService;
    }
    @PostMapping
    public Chambre create(@RequestBody Chambre chambre) {
        return chambreService.addChambre(chambre);
    }
    @Operation(description = "Afficher toutes les chambres")
    @GetMapping("/all")
    public List<Chambre> getAllChambres() {
        return chambreService.allChambres();
    }

    @Operation(description = "Afficher une chambre par son ID")
    @GetMapping("/{id}")
    public Chambre getChambreById(@PathVariable Long id) {
        return chambreService.getChambreById(id)
                .orElseThrow(() -> new RuntimeException("Chambre non trouvée"));
    }
    @Operation(description = "Supprimer une chambre par son ID")
    @DeleteMapping("/delete/{id}")
    public void deleteChambre(@PathVariable Long id) {
        chambreService.deleteChambre(id);
    }

    @Operation(description = "Mettre à jour une chambre par son ID")
    @PutMapping("/update/{id}")
    public Chambre updateChambre(@PathVariable Long id, @RequestBody Chambre chambre) {
        chambre.setIdChambre(id);
        return chambreService.updateChambre(chambre);
    }
    @Operation(description = "Récupérer toutes les chambres d'une université par son nom")
    @GetMapping("/universite/{nomUniversite}")
    public List<Chambre> getChambresParNomUniversite(@PathVariable String nomUniversite) {
        return chambreService.getChambresParNomUniversite(nomUniversite);
    }

    @Operation(description = "Récupérer les chambres d'un bloc selon leur type (SIMPLE, DOUBLE, TRIPLE)")
    @GetMapping("/bloc/{idBloc}/type/{typeC}")
    public List<Chambre> getChambresParBlocEtType(@PathVariable long idBloc, @PathVariable TypeChambre typeC) {
        return chambreService.getChambresParBlocEtType(idBloc, typeC);
    }

    @Operation(description = "Récupérer les chambres non réservées (ou non complètes) par type pour une université durant l'année actuelle")
    @GetMapping("/non-reservees/universite/{nomUniversite}/type/{type}")
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(
            @PathVariable String nomUniversite,
            @PathVariable TypeChambre type) {
        return chambreService.getChambresNonReserveParNomUniversiteEtTypeChambre(nomUniversite, type);
    }
}
