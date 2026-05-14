package com.mbemnova.samson.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mbemnova.samson.models.Etudiant;


@RestController
public class EtudiantController {


    
    // @GetMapping("/etudiants") écoute les requêtes HTTP GET sur /etudiants
    // List.of(...) crée une liste immutable en Java 9+
    @GetMapping("/etudiants")
    public List<Etudiant> getEtudiants() {
        return List.of(
            new Etudiant(1L, "Alice Nkomo",   "Informatique"),
            new Etudiant(2L, "Bob Tchamda",   "Réseaux"),
            new Etudiant(3L, "Carole Mbida",  "Génie Civil"),
            new Etudiant(4L, "David Essama",  "Informatique")
        );
    }

    @GetMapping("/")
public String home() {
    return "API Samson fonctionne 🚀";
}
}
