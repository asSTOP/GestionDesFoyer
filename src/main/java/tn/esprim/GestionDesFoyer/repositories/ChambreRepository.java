package tn.esprim.GestionDesFoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprim.GestionDesFoyer.entities.Chambre;
import tn.esprim.GestionDesFoyer.entities.TypeChambre;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {

    List<Chambre> findByNumeroChambreIn(List<Long> numeroChambres);

    @Query("SELECT c FROM Chambre c " +
            "JOIN c.bloc b " +
            "JOIN b.foyer f " +
            "JOIN f.universite u " +
            "WHERE u.nomUniversite = :nomUniversite")
    List<Chambre> getChambresParNomUniversite(@Param("nomUniversite") String nomUniversite);

    List<Chambre> findByBlocFoyerUniversiteNomUniversite(String nomUniversite);

    @Query("SELECT c FROM Chambre c " +
            "JOIN c.bloc b " +
            "WHERE b.idBloc = :idBloc AND c.typeC = :typeC")
    List<Chambre> getChambresParBlocEtType(@Param("idBloc") Long idBloc,
                                           @Param("typeC") TypeChambre typeC);

    List<Chambre> findByBlocIdBlocAndTypeC(Long idBloc, TypeChambre typeC);

    @Query("SELECT c FROM Chambre c " +
            "JOIN c.bloc b " +
            "JOIN b.foyer f " +
            "JOIN f.universite u " +
            "WHERE u.nomUniversite = :nomUniversite " +
            "AND c.typeC = :type " +
            "AND NOT EXISTS (" +
            "    SELECT r FROM Chambre c2 JOIN c2.reservations r " +
            "    WHERE c2 = c " +
            "    AND r.anneeUniversitaire = :anneeUniversitaire" +
            ")")
    List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(
            @Param("nomUniversite") String nomUniversite,
            @Param("type") TypeChambre type,
            @Param("anneeUniversitaire") String anneeUniversitaire);
    List<Chambre> findByBlocIdBloc(Long idBloc);
    Optional<Chambre> findByReservationsIdReservation(String idReservation);
}