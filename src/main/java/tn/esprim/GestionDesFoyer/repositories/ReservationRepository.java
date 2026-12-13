package tn.esprim.GestionDesFoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprim.GestionDesFoyer.entities.Reservation;
import java.util.Optional;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
@Repository
public interface ReservationRepository extends JpaRepository<Reservation, String> {
    boolean existsByEtudiantsCinAndIdReservationEndingWith(Long cin, String anneeUniversitaire);
    Optional<Reservation> findByEtudiantsCinAndAnneeUniversitaireAndEstValideTrue(Long cin, String anneeUniversitaire);
    List<Reservation> findByEtudiantsCin(Long cin);
    @Query("SELECT r FROM Chambre c JOIN c.reservations r " +
            "WHERE r.anneeUniversitaire = :annee " +
            "AND c.bloc.foyer.universite.nomUniversite = :nomUniversite")
    List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(@Param("annee") String annee,
                                                                         @Param("nomUniversite") String nomUniversite);
}