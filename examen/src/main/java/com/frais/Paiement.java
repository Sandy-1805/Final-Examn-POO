package com.frais;

import java.lang.reflect.Type;
import java.time.LocalDateTime;

public class Paiement {
    private int id;
    private int montant;
    private String dateDePaiement;
    private TypePaiement typeDePayement;
    private Student student;

    public Paiement(int id, int montant, String dateDePaiement, TypePaiement typeDePayement, Student student) {
        this.id = id;
        this.montant = montant;
        this.dateDePaiement = dateDePaiement;
        this.typeDePayement = typeDePayement;
        this.student = student;
    }

    public int getId(){
        return id;
    }
    public int getMontant(){
        return montant;
    }
    public String getDateDePaiement(){
        return dateDePaiement;
    }
    public TypePaiement getTypeDePaiement(){
        return typeDePayement;
    }
    public Student getStudent(){
        return student;
    }

    void ajouterPaiement(float totalFrais, float montant) {
        if (montant <= 0) {
            System.out.println("Le montant payé doit être supérieur à zéro.");

        totalFrais += montant;
        System.out.println("Paiement de " + montant + " effectué. Montant restant à payer : " + totalFrais);
        }
    }
}