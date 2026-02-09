package com.esprit.microservice.candidat.services;

import com.esprit.microservice.candidat.entity.Candidat;
import com.esprit.microservice.candidat.repository.CandidatRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CandidatService implements CandidatServicelmlp{
    @Autowired
    private CandidatRepo candidatRepo;

    public Candidat addCandidat(Candidat candidat) {
        return candidatRepo.save(candidat);
    }

    public List<Candidat> findAll() {
        return  candidatRepo.findAll();
    }
    public Candidat update(int id ,Candidat candidat) {
        if (candidatRepo.findById(id).isPresent()) {
            Candidat existingCandidat = candidatRepo.findById(id).get();
            existingCandidat.setFirstname(candidat.getFirstname());
            existingCandidat.setLastName(candidat.getLastName());
            existingCandidat.setEmail(candidat.getEmail());
        return candidatRepo.save(existingCandidat);

        } else
            return null;
    }

    public String delete(int id ) {
        if (candidatRepo.findById(id).isPresent()) {
            candidatRepo.deleteById(id);
        return "Candidat deleted with  success!";
        }else
            return "candidat didn't get deleted";
    }
}
