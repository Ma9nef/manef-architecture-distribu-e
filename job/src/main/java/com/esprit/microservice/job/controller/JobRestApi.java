package com.esprit.microservice.job.controller;

import com.esprit.microservice.job.entity.Job;
import com.esprit.microservice.job.services.JobService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/jobs")
public class JobRestApi {

    private final JobService jobService;

    public JobRestApi(JobService jobService) {
    this.jobService = jobService;
}

// 1) Afficher tous les jobs
@GetMapping
public ResponseEntity<List<Job>> getAllJobs() {
    return ResponseEntity.ok(jobService.findAll());
}

// 2) Afficher un job par son id
@GetMapping("/{id}")
public ResponseEntity<Job> getJobById(@PathVariable Integer id) {
    return jobService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
}

// 3) Afficher un job par son nom
// Example: GET /jobs/by-name?nom=DevOps
@GetMapping("/by-name")
public ResponseEntity<Job> getJobByNom(@RequestParam String nom) {
    return jobService.findByNom(nom)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
}

// 4) Modification de l'état du poste (oui/non)
// Example: PUT /jobs/5/etat?value=oui
@PutMapping("/{id}/etat")
public ResponseEntity<?> updateEtat(@PathVariable Integer id,
                                    @RequestParam(name = "value") String value) {

    return jobService.updateEtat(id, value)
            .<ResponseEntity<?>>map(ResponseEntity::ok)
            .orElseGet(() ->
                    ResponseEntity.badRequest().body("etat must be 'oui' or 'non', and job id must exist.")
            );
}
}

