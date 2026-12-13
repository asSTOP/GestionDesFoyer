package tn.esprim.GestionDesFoyer.services;

import tn.esprim.GestionDesFoyer.dto.EtudiantRequestDto;
import tn.esprim.GestionDesFoyer.dto.EtudiantResponseDto;
import tn.esprim.GestionDesFoyer.entities.Etudiant;
import java.util.List;

public interface IEtudiantService {
    List<Etudiant> retrieveAllEtudiants();
    EtudiantResponseDto retrieveEtudiant(Long etudiantId);
    EtudiantResponseDto addEtudiant(EtudiantRequestDto dto);
    Etudiant updateEtudiant(Etudiant etudiant);
    void removeEtudiant(Long id);
}