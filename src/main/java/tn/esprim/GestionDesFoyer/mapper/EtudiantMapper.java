package tn.esprim.GestionDesFoyer.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprim.GestionDesFoyer.dto.EtudiantRequestDto;
import tn.esprim.GestionDesFoyer.dto.EtudiantResponseDto;
import tn.esprim.GestionDesFoyer.entities.Etudiant;
import java.time.LocalDate;

@Mapper(componentModel = "spring")
public interface EtudiantMapper {

    // RequestDto -> entity: the id and reservations don't come from the client
    @Mapping(target = "idEtudiant", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Etudiant toEntity(EtudiantRequestDto dto);

    // entity -> ResponseDto: fields with the same name are copied
    EtudiantResponseDto toResponseDto(Etudiant etudiant);

    // Used automatically for dateNaissance (LocalDate -> Date of your entity)
    default java.util.Date toDate(LocalDate date) {
        return date == null ? null : java.sql.Date.valueOf(date);
    }
}