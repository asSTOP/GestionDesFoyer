package tn.esprim.GestionDesFoyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprim.GestionDesFoyer.entities.Reservation;
import tn.esprim.GestionDesFoyer.services.IReservationService;
import java.util.List;
import tn.esprim.GestionDesFoyer.dto.ReservationResponseDto;
import org.springframework.format.annotation.DateTimeFormat;
import java.util.Date;

@Tag(name = "Gestion Reservation")
@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationController {

    private final IReservationService reservationService;

    @Operation(description = "Récupérer toutes les réservations de la base de données")
    @GetMapping("/retrieve-all")
    public List<Reservation> getAll() {
        return reservationService.retrieveAllReservations();
    }

    @Operation(description = "Récupérer une réservation par son id")
    @GetMapping("/retrieve/{id}")
    public Reservation get(@PathVariable String id) {
        return reservationService.retrieveReservation(id);
    }

    @Operation(description = "Ajouter une réservation")
    @PostMapping("/add")
    public Reservation add(@RequestBody Reservation reservation) {
        return reservationService.addReservation(reservation);
    }

    @Operation(description = "Modifier une réservation")
    @PutMapping("/update")
    public Reservation update(@RequestBody Reservation reservation) {
        return reservationService.updateReservation(reservation);
    }

    @Operation(description = "Supprimer une réservation par son id")
    @DeleteMapping("/remove/{id}")
    public void remove(@PathVariable String id) {
        reservationService.removeReservation(id);
    }

    @Operation(description = "Consulter toutes les réservations (DTO)")
    @GetMapping("/retrieve-all-reservations")
    public List<ReservationResponseDto> retrieveAllReservations() {
        return reservationService.retrieveAllReservationsDto();
    }

    @Operation(description = "Consulter les réservations d'un étudiant par son CIN (DTO)")
    @GetMapping("/reservations/etudiant/{cinEtudiant}")
    public List<ReservationResponseDto> retrieveReservationsParCin(@PathVariable("cinEtudiant") long cinEtudiant) {
        return reservationService.retrieveReservationsParCinEtudiant(cinEtudiant);
    }
    @Operation(description = "Ajouter une réservation et l'affecter à une chambre du bloc et à un étudiant")
    @PostMapping("/ajouterReservation/{idBloc}/{cinEtudiant}")
    public Reservation ajouterReservation(@PathVariable("idBloc") long idBloc,
                                          @PathVariable("cinEtudiant") long cinEtudiant) {
        return reservationService.ajouterReservation(idBloc, cinEtudiant);
    }

    @Operation(description = "Annuler la réservation d'un étudiant par son cin")
    @PutMapping("/annulerReservation/{cinEtudiant}")
    public Reservation annulerReservation(@PathVariable("cinEtudiant") long cinEtudiant) {
        return reservationService.annulerReservation(cinEtudiant);
    }
    @Operation(description = "Afficher les réservations d'une année universitaire et d'une université")
    @GetMapping("/getReservationParAnneeUniversitaireEtNomUniversite")
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(
            @RequestParam("anneeUniversite") @DateTimeFormat(pattern = "yyyy-MM-dd") Date anneeUniversite,
            @RequestParam("nomUniversite") String nomUniversite) {
        return reservationService.getReservationParAnneeUniversitaireEtNomUniversite(anneeUniversite, nomUniversite);
    }
}