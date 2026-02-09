package com.esprit.microservice.candidat.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Candidat {
    @Id
    @GeneratedValue
    private int id;
    private String Firstname;
    private String lastName;
    private String email;
public Candidat(){}
    public Candidat(String firstname, String lastname, String email) {
    this.Firstname = firstname;
    this.lastName = lastname;
    this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstname() {
        return Firstname;
    }

    public void setFirstname(String firstname) {
        Firstname = firstname;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
