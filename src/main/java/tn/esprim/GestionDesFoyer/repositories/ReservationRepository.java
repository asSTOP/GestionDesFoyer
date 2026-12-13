package tn.esprim.GestionDesFoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprim.GestionDesFoyer.entities.Reservation;
import java.util.Optional;
import java.util.List;
@Repository
public interface ReservationRepository extends JpaRepository<Reservation, String> {
    boolean existsByEtudiantsCinAndIdReservationEndingWith(Long cin, String anneeUniversitaire);
    Optional<Reservation> findByEtudiantsCinAndAnneeUniversitaireAndEstValideTrue(Long cin, String anneeUniversitaire);
    List<Reservation> findByEtudiantsCin(Long cin);
}