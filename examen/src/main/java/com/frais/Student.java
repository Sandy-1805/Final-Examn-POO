package com.frais;

import java.time.LocalDateTime;

public class Student {
    private int id;
    private String nom;
    private String prenom;
    private String dateDEntreeHEI;
    private Groupe groupe;

    public Student(int id, String nom, String prenom, String dateDEntreeHEI, Groupe groupe) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.dateDEntreeHEI = dateDEntreeHEI;
        this.groupe = groupe;
    }

    public int getId() {
        return id;
    }
    public String getNom(){
        return nom;
    }   
    public String getPrenom(){
        return prenom;
    }
    public String getDateDEntreeHEI(){
        return dateDEntreeHEI;
    }
    public Groupe getGroupe(){
        return groupe;
    }
}
