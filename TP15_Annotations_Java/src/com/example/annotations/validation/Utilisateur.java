package com.example.annotations.validation;

public class Utilisateur {

    @NotNull
    @Length(min = 3, max = 50)
    private String nom;

    @NotNull
    @Length(min = 5, max = 100)
    private String email;

    @Range(min = 18, max = 120)
    private int age;

    public Utilisateur(String nom, String email, int age) {
        this.nom = nom;
        this.email = email;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Utilisateur{" +
                "nom='" + nom + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                '}';
    }
}

