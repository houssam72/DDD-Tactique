package com.example.dddtactique.domaine;

import java.util.Objects;

public final class PieceJustificative {

    private final String nom;

    public PieceJustificative(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

}
