package tn.esprim.GestionDesFoyer.services;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprim.GestionDesFoyer.dto.EtudiantRequestDto;
import tn.esprim.GestionDesFoyer.dto.EtudiantResponseDto;
import tn.esprim.GestionDesFoyer.entities.Etudiant;
import tn.esprim.GestionDesFoyer.mapper.EtudiantMapper;
import tn.esprim.GestionDesFoyer.repositories.EtudiantRepository;
import java.util.List;

@Service
@AllArgsConstructor
public class EtudiantServiceImpl implements IEtudiantService {

    private final EtudiantRepository etudiantRepository;
    private final EtudiantMapper etudiantMapper;

    @Override
    public List<Etudiant> retrieveAllEtudiants() {
        return etudiantRepository.findAll();
    }

    @Override
    public EtudiantResponseDto retrieveEtudiant(Long etudiantId) {
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() -> new EntityNotFoundException("Etudiant introuvable : " + etudiantId));
        return etudiantMapper.toResponseDto(etudiant);
    }

    @Override
    public EtudiantResponseDto addEtudiant(EtudiantRequestDto dto) {
        Etudiant etudiant = etudiantMapper.toEntity(dto);      // RequestDto -> entity
        Etudiant saved = etudiantRepository.save(etudiant);
        return etudiantMapper.toResponseDto(saved);            // entity -> ResponseDto
    }

    @Override
    public Etudiant updateEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public void removeEtudiant(Long id) {
        etudiantRepository.deleteById(id);
    }
}