package com.example.annotations.validation;

import java.util.List;

public class ValidationTest {

    public static void main(String[] args) {
        Utilisateur u1 = new Utilisateur("John Doe", "john@example.com", 30);
        List<String> erreurs1 = Validateur.valider(u1);
        System.out.println("Validation utilisateur valide:");
        if (erreurs1.isEmpty()) System.out.println("✅ Aucune erreur\n");

        Utilisateur u2 = new Utilisateur("Jo", null, 15);
        List<String> erreurs2 = Validateur.valider(u2);
        System.out.println("Validation utilisateur invalide:");
        erreurs2.forEach(erreur -> System.out.println("❌ " + erreur));
    }
}
