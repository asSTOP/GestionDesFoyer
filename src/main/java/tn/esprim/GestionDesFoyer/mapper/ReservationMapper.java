package tn.esprim.GestionDesFoyer.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprim.GestionDesFoyer.dto.ReservationResponseDto;
import tn.esprim.GestionDesFoyer.entities.Chambre;
import tn.esprim.GestionDesFoyer.entities.Etudiant;
import tn.esprim.GestionDesFoyer.entities.Reservation;
import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(target = "idReservation",      source = "reservation.idReservation")
    @Mapping(target = "anneeUniversitaire", source = "reservation.anneeUniversitaire")
    @Mapping(target = "estValide",          source = "reservation.estValide")
    @Mapping(target = "numeroChambre",      source = "chambre.numeroChambre")
    @Mapping(target = "typeChambre",        source = "chambre.typeC")
    @Mapping(target = "nomBloc",            source = "chambre.bloc.nomBloc")
    @Mapping(target = "etudiants",          source = "reservation.etudiants")
    ReservationResponseDto toResponseDto(Reservation reservation, Chambre chambre);

    // Used automatically for "etudiants": Set<Etudiant> -> List<String> "Nom Prénom"
    default List<String> toNomsEtudiants(Set<Etudiant> etudiants) {
        if (etudiants == null) return List.of();
        return etudiants.stream()
                .map(e -> e.getNomEt() + " " + e.getPrenomEt())
                .toList();
    }
}