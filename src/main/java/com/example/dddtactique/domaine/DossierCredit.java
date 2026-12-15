package com.example.dddtactique.domaine;

import java.util.ArrayList;
import java.util.List;

public final class DossierCredit {

    private final Long id;

    private final MontantCredit montantCredit;

    private StatutDossier statutDossier;

    private final List<PieceJustificative> pieceJustificatives;


    public DossierCredit(Long id, MontantCredit montantCredit) {

        if(id==null || id <=0)
            throw new IllegalArgumentException("L'identifiant du dossier doit être strictement positif");

        if(montantCredit==null)
            throw new IllegalArgumentException("Le montant de credit ne peut pas etre null");

        this.id = id;
        this.montantCredit = montantCredit;
        this.statutDossier= StatutDossier.EN_COURS;
        this.pieceJustificatives= new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public List<PieceJustificative> getPieceJustificatives() {
        return List.copyOf(pieceJustificatives);
    }

    public MontantCredit getMontantCredit() {
        return montantCredit;
    }

    public StatutDossier getStatutDossier() {
        return statutDossier;
    }

    public void ajouterPieceJustificative(PieceJustificative pieceJustificative) {
          if(pieceJustificative==null)
              throw new IllegalArgumentException("La piece ne peut pas etre null");

           if(statutDossier== StatutDossier.CLOTURE)
               throw new IllegalStateException("Le dossier est cloture, l'ajout d'une piece est impossible");

          pieceJustificatives.add(pieceJustificative);
    }

    public void cloturer(){

        if(statutDossier== StatutDossier.CLOTURE)
            throw new IllegalStateException("Le dossier est deja cloture");

        this.statutDossier= StatutDossier.CLOTURE;

    }
}
