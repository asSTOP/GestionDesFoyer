package tn.esprim.GestionDesFoyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprim.GestionDesFoyer.dto.EtudiantRequestDto;
import tn.esprim.GestionDesFoyer.dto.EtudiantResponseDto;
import tn.esprim.GestionDesFoyer.entities.Etudiant;
import tn.esprim.GestionDesFoyer.services.IEtudiantService;
import java.util.List;

@Tag(name = "Gestion Etudiant")
@RestController
@AllArgsConstructor
@RequestMapping("/etudiant")
public class EtudiantController {

    private final IEtudiantService etudiantService;

    @Operation(description = "Récupérer tous les étudiants")
    @GetMapping("/retrieve-all")
    public List<Etudiant> getAll() {
        return etudiantService.retrieveAllEtudiants();
    }

    @Operation(description = "Récupérer un étudiant par son id (DTO)")
    @GetMapping("/retrieve-etudiant/{etudiant-id}")
    public EtudiantResponseDto retrieveEtudiant(@PathVariable("etudiant-id") Long etudiantId) {
        return etudiantService.retrieveEtudiant(etudiantId);
    }

    @Operation(description = "Ajouter un étudiant (DTO + validation)")
    @PostMapping("/add-etudiant")
    @ResponseStatus(HttpStatus.CREATED)
    public EtudiantResponseDto addEtudiant(@Valid @RequestBody EtudiantRequestDto dto) {
        return etudiantService.addEtudiant(dto);
    }

    @Operation(description = "Modifier un étudiant")
    @PutMapping("/update")
    public Etudiant update(@RequestBody Etudiant etudiant) {
        return etudiantService.updateEtudiant(etudiant);
    }

    @Operation(description = "Supprimer un étudiant par son id")
    @DeleteMapping("/remove/{id}")
    public void remove(@PathVariable Long id) {
        etudiantService.removeEtudiant(id);
    }
}