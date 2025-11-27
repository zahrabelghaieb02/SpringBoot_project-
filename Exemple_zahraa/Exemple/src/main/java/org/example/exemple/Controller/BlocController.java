package org.example.exemple.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.exemple.Entities.Bloc;
import org.example.exemple.Service.IBlocService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blocs")
@Tag(name = "gestion des blocs")
public class BlocController {

    private final IBlocService blocService;

    public BlocController(IBlocService blocService) {
        this.blocService = blocService;
    }

    @Operation(description = "Ajouter un nouveau bloc")
    @PostMapping
    public Bloc createBloc(@RequestBody Bloc bloc) {
        return blocService.addBloc(bloc);
    }

    @Operation(description = "Afficher tous les blocs")
    @GetMapping("/all")
    public List<Bloc> getAllBlocs() {
        return blocService.allBlocs();
    }

    @Operation(description = "Afficher un bloc par son ID")
    @GetMapping("/{id}")
    public Bloc getBlocById(@PathVariable Long id) {
        return blocService.getBlocById(id)
                .orElseThrow(() -> new RuntimeException("Bloc non trouvé"));
    }

    @Operation(description = "Supprimer un bloc par son ID")
    @DeleteMapping("/delete/{id}")
    public void deleteBloc(@PathVariable Long id) {
        blocService.deleteBloc(id);
    }

    @Operation(description = "Mettre à jour un bloc par son ID")
    @PutMapping("/update/{id}")
    public Bloc updateBloc(@PathVariable Long id, @RequestBody Bloc bloc) {
        bloc.setIdBloc(id);
        return blocService.updateBloc(bloc);
    }

    @Operation(description = "Affecter des chambres à un bloc")
    @PutMapping("/affecter/{idBloc}/chambres")
    public Bloc affecterChambresABloc(@RequestBody List<Long> numChambre, @PathVariable long idBloc) {
        return blocService.affecterChambresABloc(numChambre, idBloc);
    }
}
