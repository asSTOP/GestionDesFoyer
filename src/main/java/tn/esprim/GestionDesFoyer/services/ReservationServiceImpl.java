package tn.esprim.GestionDesFoyer.services;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprim.GestionDesFoyer.entities.*;
import tn.esprim.GestionDesFoyer.repositories.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import tn.esprim.GestionDesFoyer.dto.ReservationResponseDto;
import tn.esprim.GestionDesFoyer.mapper.ReservationMapper;
import java.util.Calendar;
import java.util.Date;

@Service
@AllArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final ReservationMapper reservationMapper;
    private final ReservationRepository reservationRepository;
    private final BlocRepository blocRepository;
    private final ChambreRepository chambreRepository;
    private final EtudiantRepository etudiantRepository;

    // ===================== CRUD =====================

    @Override
    public List<Reservation> retrieveAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation retrieveReservation(String id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public Reservation addReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void removeReservation(String id) {
        reservationRepository.deleteById(id);
    }

    // ===================== AJOUTER RÉSERVATION =====================

    @Override
    @Transactional
    public Reservation ajouterReservation(long idBloc, long cinEtudiant) {
        Etudiant etudiant = etudiantRepository.findByCin(cinEtudiant)
                .orElseThrow(() -> new EntityNotFoundException("Étudiant introuvable, cin : " + cinEtudiant));

        Bloc bloc = blocRepository.findById(idBloc)
                .orElseThrow(() -> new EntityNotFoundException("Bloc introuvable : " + idBloc));

        final String anneeUniversitaire = calculerAnneeUniversitaire(LocalDate.now());

        List<Chambre> chambresBloc = chambreRepository.findByBlocIdBloc(idBloc);
        for (Chambre c : chambresBloc) {
            for (Reservation r : c.getReservations()) {
                if (r.getEtudiants().contains(etudiant)) {
                    throw new RuntimeException("L'étudiant a déjà une réservation dans ce bloc");
                }
            }
        }

        Chambre chambreDisponible = bloc.getChambres().stream()
                .filter(c -> nbReservations(c, anneeUniversitaire) < capacite(c.getTypeC()))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Aucune chambre disponible dans ce bloc"));

        String numReservation = chambreDisponible.getNumeroChambre()
                + "-" + bloc.getNomBloc()
                + "-" + anneeUniversitaire;

        Reservation reservation = reservationRepository.findById(numReservation).orElse(null);
        boolean nouvelle = (reservation == null) || !Boolean.TRUE.equals(reservation.getEstValide());
        if (reservation == null) {
            reservation = new Reservation();
            reservation.setIdReservation(numReservation);
            reservation.setAnneeUniversitaire(anneeUniversitaire);
            reservation.setEtudiants(new HashSet<>());
        }
        reservation.setEstValide(true);
        reservation.getEtudiants().add(etudiant);

        Reservation saved = reservationRepository.save(reservation);

        if (nouvelle) {
            chambreDisponible.getReservations().add(saved);
            chambreRepository.save(chambreDisponible);
        }

        return saved;
    }

    // ===================== ANNULER RÉSERVATION =====================

    @Override
    @Transactional
    public Reservation annulerReservation(long cinEtudiant) {
        String anneeUniversitaire = calculerAnneeUniversitaire(LocalDate.now());

        Reservation reservation = reservationRepository
                .findByEtudiantsCinAndAnneeUniversitaireAndEstValideTrue(cinEtudiant, anneeUniversitaire)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Aucune réservation valide pour l'étudiant " + cinEtudiant + " en " + anneeUniversitaire));

        reservation.getEtudiants().removeIf(e -> e.getCin().equals(cinEtudiant));

        if (reservation.getEtudiants().isEmpty()) {
            reservation.setEstValide(false);

            chambreRepository.findByReservationsIdReservation(reservation.getIdReservation())
                    .ifPresent(chambre -> {
                        chambre.getReservations().remove(reservation);
                        chambreRepository.save(chambre);
                    });
        }

        return reservationRepository.save(reservation);
    }

    // ===================== HELPER METHODS =====================

    private String calculerAnneeUniversitaire(LocalDate date) {
        int debut = date.getMonthValue() >= 9 ? date.getYear() : date.getYear() - 1;
        return debut + "-" + (debut + 1);
    }

    // Number of étudiants already placed in the chambre for this year
    private long nbReservations(Chambre chambre, String anneeUniversitaire) {
        return chambre.getReservations().stream()
                .filter(r -> anneeUniversitaire.equals(r.getAnneeUniversitaire()))
                .filter(r -> Boolean.TRUE.equals(r.getEstValide()))
                .mapToLong(r -> r.getEtudiants().size())
                .sum();
    }

    private int capacite(TypeChambre type) {
        return switch (type) {
            case SIMPLE -> 1;
            case DOUBLE -> 2;
            case TRIPLE -> 3;
        };
    }
    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDto> retrieveAllReservationsDto() {
        return reservationRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDto> retrieveReservationsParCinEtudiant(long cinEtudiant) {
        return reservationRepository.findByEtudiantsCin(cinEtudiant).stream()
                .map(this::toDto)
                .toList();
    }

    private ReservationResponseDto toDto(Reservation reservation) {
        Chambre chambre = chambreRepository
                .findByReservationsIdReservation(reservation.getIdReservation())
                .orElse(null);
        return reservationMapper.toResponseDto(reservation, chambre);
    }
    @Override
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(anneeUniversite);
        int annee = cal.get(Calendar.YEAR);
        int mois = cal.get(Calendar.MONTH) + 1;
        // l'année universitaire commence en septembre
        String anneeUniv = (mois >= 9) ? annee + "-" + (annee + 1) : (annee - 1) + "-" + annee;
        return reservationRepository.getReservationParAnneeUniversitaireEtNomUniversite(anneeUniv, nomUniversite);
    }
}