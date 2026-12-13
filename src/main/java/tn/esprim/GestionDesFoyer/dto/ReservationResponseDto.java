package tn.esprim.GestionDesFoyer.dto;

import tn.esprim.GestionDesFoyer.entities.TypeChambre;
import java.util.List;

public record ReservationResponseDto(
        String idReservation,
        String anneeUniversitaire,
        Boolean estValide,
        Long numeroChambre,
        TypeChambre typeChambre,
        String nomBloc,
        List<String> etudiants      // each one as "Nom Prénom"
) {}