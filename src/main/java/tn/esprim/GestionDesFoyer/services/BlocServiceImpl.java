package tn.esprim.GestionDesFoyer.services;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprim.GestionDesFoyer.entities.Bloc;
import tn.esprim.GestionDesFoyer.entities.Chambre;
import tn.esprim.GestionDesFoyer.repositories.BlocRepository;
import tn.esprim.GestionDesFoyer.repositories.ChambreRepository;
import java.util.List;
import java.util.HashSet;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@AllArgsConstructor
public class BlocServiceImpl implements IBlocService {

    private final BlocRepository blocRepository;
    private final ChambreRepository chambreRepository;

    @Override
    public List<Bloc> retrieveAllBlocs() {
        return blocRepository.findAll();
    }

    @Override
    public Bloc retrieveBloc(Long id) {
        return blocRepository.findById(id).orElse(null);
    }

    @Override
    public Bloc addBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public Bloc updateBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public void removeBloc(Long id) {
        blocRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Bloc affecterChambresABloc(List<Long> numChambres, Long idBloc) {
        Bloc bloc = blocRepository.findById(idBloc)
                .orElseThrow(() -> new EntityNotFoundException("Bloc introuvable : " + idBloc));

        List<Chambre> chambres = chambreRepository.findByNumeroChambreIn(numChambres);
        if (chambres.size() != numChambres.size()) {
            throw new EntityNotFoundException("Certaines chambres sont introuvables : " + numChambres);
        }

        for (Chambre chambre : chambres) {
            if (chambre.getBloc() != null && !chambre.getBloc().getIdBloc().equals(idBloc)) {
                throw new IllegalStateException(
                        "La chambre " + chambre.getNumeroChambre() + " est déjà affectée à un autre bloc.");
            }
            chambre.setBloc(bloc);
        }

        if (bloc.getChambres() == null) {
            bloc.setChambres(new HashSet<>());
        }

        bloc.getChambres().addAll(chambres);

        blocRepository.save(bloc);
        chambreRepository.saveAll(chambres);
        return bloc;
    }
    @Scheduled(cron = "*/15 * * * * *")
    public void listeChambresParBloc(){
        List<Bloc> blocs = blocRepository.findAll();
        if(!blocs.isEmpty())
            for (Bloc bloc : blocs){
                log.info("Bloc =>" + bloc.getNomBloc() + "ayant une capacite" + bloc.getCapaciteBloc());
                if (bloc.getChambres()==null || bloc.getChambres().isEmpty())
                    log.info("Pas de chambre disponible dans ce bloc");
                else{
                    log.info("la liste des chambres pour ce bloc:");
                    bloc.getChambres().forEach(chambre -> {
                        log.info("NumChambre:" + chambre.getNumeroChambre() + "type:" + chambre.getTypeC());
                    });
                }
                log.info("***********************");
            }
        else{
            log.info("Aucun bloc enregistre dans la base de donnees");
        }

    }
}