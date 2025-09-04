package com.frais;

import java.time.LocalDate;

public class Frais {
    private int id;
    private int label;
    private int montantAPayer;
    private String deadline;
    private Paiement paiement;

    public Frais(int id, int label, int montantAPayer, String deadline, Paiement paiement) {
        this.id = id;
        this.label = label;
        this.montantAPayer = montantAPayer;
        this.deadline = deadline;
        this.paiement = paiement;
    }

    public int getId() {
        return id;
    }
    public int getLabel(){
        return label;
    }
    public int getMontantAPayer(){
        return montantAPayer;
    }
    public String getDeadline(){
        return deadline;
    }
    public Paiement getPaiement(){
        return paiement;
    }

    void enCours(float montantAPayer, String deadline) {
        LocalDate currentDate = LocalDate.now();
        LocalDate dieDate = LocalDate.parse(deadline);

        if (currentDate.isBefore(dieDate) && montantAPayer > 0) {
            System.out.println("Le paiement est en cours.");
        }
    }

    void payerFrais(float montantAPayer, float montantPaye) {
        if (montantAPayer == montantPaye) {
            System.out.println("Frais payé.");
        }
    }

    void enRetard(String deadline) {
        LocalDate currentDate = LocalDate.now();
        LocalDate dieDate = LocalDate.parse(deadline);

        if (currentDate.isAfter(dieDate)) {
            System.out.println("Le paiement est en retard.");
        }
    }

    void enSurplus(float montantAPayer, float montantPaye){
        if (montantAPayer < montantPaye) {
            System.out.println("Surplus du paiement");
        }
    }
}