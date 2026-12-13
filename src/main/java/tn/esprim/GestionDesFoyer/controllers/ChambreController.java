package tn.esprim.GestionDesFoyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprim.GestionDesFoyer.entities.Chambre;
import tn.esprim.GestionDesFoyer.entities.TypeChambre;
import tn.esprim.GestionDesFoyer.services.IChambreService;
import java.util.List;

@Tag(name = "Gestion Chambre")
@RestController
@AllArgsConstructor
@RequestMapping("/chambre")
public class ChambreController {

    private final IChambreService chambreService;

    @Operation(description = "Récupérer toutes les chambres de la base de données")
    @GetMapping("/retrieve-all")
    public List<Chambre> getAll() {
        return chambreService.retrieveAllChambres();
    }

    @Operation(description = "Récupérer une chambre par son id")
    @GetMapping("/retrieve/{id}")
    public Chambre get(@PathVariable Long id) {
        return chambreService.retrieveChambre(id);
    }

    @Operation(description = "Ajouter une chambre")
    @PostMapping("/add")
    public Chambre add(@RequestBody Chambre chambre) {
        return chambreService.addChambre(chambre);
    }

    @Operation(description = "Modifier une chambre")
    @PutMapping("/update")
    public Chambre update(@RequestBody Chambre chambre) {
        return chambreService.updateChambre(chambre);
    }

    @Operation(description = "Supprimer une chambre par son id")
    @DeleteMapping("/remove/{id}")
    public void remove(@PathVariable Long id) {
        chambreService.removeChambre(id);
    }

    @Operation(description = "Afficher les chambres d'une université par son nom (JPQL)")
    @GetMapping("/getChambresParNomUniversite/{nomUniv}")
    public List<Chambre> getChambresParNomUniversite(
            @PathVariable("nomUniv") String nomUniversite) {
        return chambreService.getChambresParNomUniversite(nomUniversite);
    }

    @Operation(description = "Afficher les chambres d'une université par son nom (Keywords)")
    @GetMapping("/getChambresParNomUniversiteKeywords/{nomUniv}")
    public List<Chambre> getChambresParNomUniversiteKeywords(
            @PathVariable("nomUniv") String nomUniversite) {
        return chambreService.getChambresParNomUniversiteKeywords(nomUniversite);
    }

    @Operation(description = "Lister les chambres d'un bloc selon leur type (JPQL)")
    @GetMapping("/getChambresParBlocEtType/{idBloc}/{typeC}")
    public List<Chambre> getChambresParBlocEtType(
            @PathVariable("idBloc") Long idBloc,
            @PathVariable("typeC") TypeChambre typeC) {
        return chambreService.getChambresParBlocEtType(idBloc, typeC);
    }

    @Operation(description = "Lister les chambres d'un bloc selon leur type (Keywords)")
    @GetMapping("/getChambresParBlocEtTypeKeywords/{idBloc}/{typeC}")
    public List<Chambre> getChambresParBlocEtTypeKeywords(
            @PathVariable("idBloc") Long idBloc,
            @PathVariable("typeC") TypeChambre typeC) {
        return chambreService.getChambresParBlocEtTypeKeywords(idBloc, typeC);
    }

    @Operation(description = "Chambres non réservées d'une université, par type, pour l'année universitaire actuelle")
    @GetMapping("/getChambresNonReserveParNomUniversiteEtTypeChambre/{nomUniv}/{type}")
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(
            @PathVariable("nomUniv") String nomUniversite,
            @PathVariable("type") TypeChambre type) {
        return chambreService.getChambresNonReserveParNomUniversiteEtTypeChambre(nomUniversite, type);
    }
}