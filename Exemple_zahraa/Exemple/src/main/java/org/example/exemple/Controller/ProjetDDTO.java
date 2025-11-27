package org.example.exemple.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.websocket.server.PathParam;
import org.example.exemple.DTO.ProjetDetailDTO;
import org.example.exemple.Service.DTOservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


@Tag(name = "gestion des details des projets")
@RestController
public class ProjetDDTO
{
    @Autowired DTOservice DTOservice;
    @GetMapping("/{id}/details")
    @Operation(description = "voir les details d'un projet par son id")
    public ProjetDetailDTO getProjetDetails(@PathVariable Long id)
    {
    return DTOservice.getDetailPojet(id);

    }
}
