package org.example.exemple.Controller;
import lombok.RequiredArgsConstructor;
import org.example.exemple.Service.ProjetService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/projets")
@RequiredArgsConstructor
public class ProjetDTO {
    private final  ProjetService projetService;

    @GetMapping("/{id}")
    public org.example.exemple.DTO.ProjetDTO getProjet(@PathVariable Long id) {
        return projetService.getProjetById(id);
    }

    @GetMapping
    public List<org.example.exemple.DTO.ProjetDTO> getAllProjets() {
        return projetService.getAllProjets();
    }



}
