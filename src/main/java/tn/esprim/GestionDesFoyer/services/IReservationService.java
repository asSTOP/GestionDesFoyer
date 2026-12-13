package tn.esprim.GestionDesFoyer.services;

import tn.esprim.GestionDesFoyer.entities.Reservation;
import java.util.List;
import tn.esprim.GestionDesFoyer.dto.ReservationResponseDto;
import java.util.Date;

public interface IReservationService {
    List<Reservation> retrieveAllReservations();
    Reservation retrieveReservation(String id);
    Reservation addReservation(Reservation reservation);
    Reservation updateReservation(Reservation reservation);
    void removeReservation(String id);
    Reservation ajouterReservation(long idBloc, long cinEtudiant);
    Reservation annulerReservation(long cinEtudiant);
    List<ReservationResponseDto> retrieveAllReservationsDto();
    List<ReservationResponseDto> retrieveReservationsParCinEtudiant(long cinEtudiant);
    List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite);
}