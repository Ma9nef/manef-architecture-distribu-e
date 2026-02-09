package com.esprit.microservice.candidat.controller;

import com.esprit.microservice.candidat.entity.Candidat;
import com.esprit.microservice.candidat.services.CandidatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.print.attribute.standard.Media;
import java.util.List;

@RestController
public class CandidatRestapi {

private String title ="hello, i'm the Candidat micro-service";

@RequestMapping("/hello")
    public String sayHello() {
    System.out.println(title);
    return title;
}
    @Autowired
    private CandidatService candidatService;


@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<List<Candidat>> listCandidat() {
    return new ResponseEntity<>(candidatService.findAll(), HttpStatus.OK);
}
@PostMapping(consumes = MediaType.APPLICATION_XML_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Candidat> createCandidat(@RequestBody Candidat candidat) {
    return new ResponseEntity<>(candidatService.addCandidat(candidat),HttpStatus.OK);
}
@PutMapping(value = "/{id}",produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Candidat> updateCandidat(@PathVariable (value = "id") int id , @RequestBody Candidat candidat) {
    return new ResponseEntity<>(candidatService.update(id,candidat),HttpStatus.OK);
}
@DeleteMapping(value = "/{id}",produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<String> deleteCandidat(@PathVariable (value = "id") int id) {
    return new ResponseEntity<>(candidatService.delete(id),HttpStatus.OK);
}
}
