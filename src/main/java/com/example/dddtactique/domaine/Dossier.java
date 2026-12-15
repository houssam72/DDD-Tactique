package com.example.dddtactique.domaine;

import java.util.ArrayList;
import java.util.List;

public class Dossier {

    private final Long id;

    private final TitreDossier titre;

    private StatutDossier statut;

    private List<PieceJustificative> pieceJustificatives;


    public Dossier(Long id, TitreDossier titre) {
        if(titre==null)
            throw new IllegalArgumentException("Le titre est obligatoire");

        this.id = id;
        this.titre = titre;
        this.statut= StatutDossier.EN_COURS;
        this.pieceJustificatives = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public TitreDossier  getTitre() {
        return titre;
    }

    public StatutDossier getStatut() {
        return statut;
    }

    public List<PieceJustificative> getPieceJustificatives() {
        return List.copyOf(pieceJustificatives);
    }

    public void cloturer(){

        if(statut==StatutDossier.CLOTURE)
            throw new IllegalStateException("le dossier est deja cloture");

        statut= StatutDossier.CLOTURE;

    }

    public void ajouterPieceJustificative(PieceJustificative piece){

        if(piece ==null)
            throw new IllegalArgumentException("Impossible d'ajouter une piece null");

        if(statut==StatutDossier.CLOTURE)
            throw new IllegalStateException("Le dossier est cloturer impossible d'ajoute une piece justificative");

        pieceJustificatives.add(piece);

    }
}
