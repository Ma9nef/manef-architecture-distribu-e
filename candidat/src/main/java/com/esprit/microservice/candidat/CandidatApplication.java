package com.esprit.microservice.candidat;

import com.esprit.microservice.candidat.entity.Candidat;
import com.esprit.microservice.candidat.repository.CandidatRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CandidatApplication {

    public static void main(String[] args) {

        SpringApplication.run(CandidatApplication.class, args);}

    @Autowired
    private CandidatRepo repo;
    @Bean
    ApplicationRunner init() {
        return (args) -> {
// save
            repo.save(new Candidat("Mariem", "Ch", "ma@esprit.tn"));
            repo.save(new Candidat("Sarra", "ab", "sa@esprit.tn"));
            repo.save(new Candidat("Mohamed", "ba", "mo@esprit.tn"));
            repo.save(new Candidat("Maroua", "dh", "maroua@esprit.tn"));

// fetch
            repo.findAll().forEach(System.out::println);
        };
    }

}
