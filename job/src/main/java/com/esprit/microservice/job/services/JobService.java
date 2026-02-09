package com.esprit.microservice.job.services;
import com.esprit.microservice.job.entity.Job;
import com.esprit.microservice.job.repository.JobRepository;
import java.util.List;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class JobService {

    private final JobRepository jobRepository;


    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public List<Job> findAll() {
        return jobRepository.findAll();
    }

    public Optional<Job> findById(Integer id) {
        return jobRepository.findById(id);
    }

    public Optional<Job> findByNom(String nom) {
        return jobRepository.findByNomIgnoreCase(nom);
    }


    public Optional<Job> updateEtat(Integer id, String etat) {
        if (etat == null) return Optional.empty();

        String normalized = etat.trim().toLowerCase();
        Boolean value;

        if (normalized.equals("oui")) {
            value = true;
        } else if (normalized.equals("non")) {
            value = false;
        } else {
            return Optional.empty();
        }

        return jobRepository.findById(id).map(job -> {
            job.setEtat(value);
            return jobRepository.save(job);
        });
    }

}