package sn.esmt.gestionalumnis.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import sn.esmt.gestionalumnis.model.Alumni;
import sn.esmt.gestionalumnis.repository.AlumniRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AlumniServiceImpl implements IAlumniService {

    private final AlumniRepository alumniRepository;

    public AlumniServiceImpl(AlumniRepository alumniRepository) {
        this.alumniRepository = alumniRepository;
    }

    @Override
    @Transactional
    public Alumni newAlumni(Alumni alumni) {
        return alumniRepository.save(alumni);
    }

    @Override
    public List<Alumni> getAllAlumnis() {
        return alumniRepository.findAll();
    }

    @Override
    public Optional<Alumni> getAlumni(int id) {
        return alumniRepository.findById(id);
    }

    @Override
    @Transactional
    public Alumni updateAlumni(int id, Alumni alumni) {
        Optional<Alumni> existingAlumni = alumniRepository.findById(id);
        if (existingAlumni.isPresent()) {
            Alumni a = existingAlumni.get();
            a.setMatricule(alumni.getMatricule());
            a.setNom(alumni.getNom());
            a.setPrenom(alumni.getPrenom());
            a.setPromotion(alumni.getPromotion());
            a.setDiplomeSortie(alumni.getDiplomeSortie());
            a.setAnneeSoutenance(alumni.getAnneeSoutenance());
            a.setSujetMemoire(alumni.getSujetMemoire());
            a.setSexe(alumni.getSexe());
            a.setNationalite(alumni.getNationalite());
            a.setSituationPro(alumni.getSituationPro());
            return alumniRepository.save(a);
        } else {
            return null; // Handle error or throw exception
        }
    }

    @Override
    @Transactional
    public void deleteAlumni(int id) {
        alumniRepository.deleteById(id);
    }
}
