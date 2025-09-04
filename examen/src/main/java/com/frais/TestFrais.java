package com.frais;

import java.time.LocalDate;

import javax.swing.GroupLayout.Group;

public class TestFrais {
    public static void main(String[] args) {
        Student student1 = new Student(1, "Sandy", "Harintsoa", "Octobre 2024", Groupe.groupe1);
        Paiement paiement1 = new Paiement(1, 280_000, "2025-08-01", TypePaiement.BMOI, student1);
        Groupe groupe1 = new Groupe(1, "K2");
        Frais frais1 = new Frais(1, 1, 280_000, "2025-08-31", paiement1);


        Student student2 = new Student(2, "Rija", "Rakoto", "Septembre 2023", Groupe.groupe2);
        Paiement paiement2 = new Paiement(2, 280_000, "2024-08-10", TypePaiement.Orange_Money, student2);
        Groupe groupe2 = new Groupe(2, "K1");
        Frais frais2 = new Frais(2, 2, 280_000, "2024-07-31", paiement2);


        Student student3 = new Student(3, "Lala", "Rasoa", "Decembre 2024", Groupe.groupe3);
        Paiement paiement3 = new Paiement(3, 300_000, "2025-09-10", TypePaiement.BMOI, student3);
        Groupe groupe3 = new Groupe(3, "K4");
        Frais frais3 = new Frais(3, 3, 280_000, "2025-09-30", paiement3);

        Student student4 = new Student(4, "Miora", "Rabe", "Novembre 2024", Groupe.groupe4);
        Paiement paiement4 = new Paiement(4, 150_000, "2025-08-05", TypePaiement.Orange_Money, student4);
        Groupe groupe4 = new Groupe(4, "K3");
        Frais frais4 = new Frais(4, 4, 280_000, "2025-08-31", paiement4);
    }

}
