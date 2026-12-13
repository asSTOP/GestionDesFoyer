package tn.esprim.GestionDesFoyer.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprim.GestionDesFoyer.entities.Chambre;
import tn.esprim.GestionDesFoyer.entities.TypeChambre;
import tn.esprim.GestionDesFoyer.repositories.ChambreRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.transaction.annotation.Transactional;
import tn.esprim.GestionDesFoyer.entities.Universite;
import tn.esprim.GestionDesFoyer.repositories.UniversiteRepository;

@Service
@AllArgsConstructor
@Slf4j
public class ChambreServiceImpl implements IChambreService {

    private final ChambreRepository chambreRepository;
    private final UniversiteRepository universiteRepository;

    @Override
    public List<Chambre> retrieveAllChambres() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre retrieveChambre(Long id) {
        return chambreRepository.findById(id).orElse(null);
    }

    @Override
    public Chambre addChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public Chambre updateChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public void removeChambre(Long id) {
        chambreRepository.deleteById(id);
    }

    @Override
    public List<Chambre> getChambresParNomUniversite(String nomUniversite) {
        return chambreRepository.getChambresParNomUniversite(nomUniversite);
    }

    @Override
    public List<Chambre> getChambresParNomUniversiteKeywords(String nomUniversite) {
        return chambreRepository.findByBlocFoyerUniversiteNomUniversite(nomUniversite);
    }

    @Override
    public List<Chambre> getChambresParBlocEtType(Long idBloc, TypeChambre typeC) {
        return chambreRepository.getChambresParBlocEtType(idBloc, typeC);
    }

    @Override
    public List<Chambre> getChambresParBlocEtTypeKeywords(Long idBloc, TypeChambre typeC) {
        return chambreRepository.findByBlocIdBlocAndTypeC(idBloc, typeC);
    }

    @Override
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(String nomUniversite, TypeChambre type) {
        LocalDate aujourdhui = LocalDate.now();
        int debut = aujourdhui.getMonthValue() >= 9 ? aujourdhui.getYear() : aujourdhui.getYear() - 1;
        String anneeUniversitaire = debut + "-" + (debut + 1);   // e.g. "2026-2027"

        return chambreRepository.getChambresNonReserveParNomUniversiteEtTypeChambre(
                nomUniversite, type, anneeUniversitaire);
    }
    @Scheduled(cron = "0 * * * * *")   // chaque minute
    @Transactional(readOnly = true)
    public void listeChambresNonReserveesToutesUniversites() {
        for (Universite u : universiteRepository.findAll()) {
            log.info("Université : " + u.getNomUniversite());
            for (TypeChambre type : TypeChambre.values()) {
                List<Chambre> chambres = getChambresNonReserveParNomUniversiteEtTypeChambre(u.getNomUniversite(), type);
                log.info("  " + type + " non réservées : " + chambres.size());
                for (Chambre c : chambres) {
                    log.info("    Chambre n° " + c.getNumeroChambre());
                }
            }
        }
    }
}