package com.example.dddtactique.domaine;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DossierTest {

    @Test
    void devraitCloturerUnDossierEnCours() {

        TitreDossier titre = new TitreDossier("Crédit immobilier");
        Dossier dossier = new Dossier(1L, titre);

        assertEquals(StatutDossier.EN_COURS,dossier.getStatut());

        dossier.cloturer();

        assertEquals(StatutDossier.CLOTURE,dossier.getStatut());
    }

    @Test
    void devraitRefuserLaDoubleCloture() {

        TitreDossier titre = new TitreDossier("Crédit immobilier");
        Dossier dossier = new Dossier(1L, titre);

        assertEquals(StatutDossier.EN_COURS,dossier.getStatut());

        dossier.cloturer();

        assertEquals(StatutDossier.CLOTURE,dossier.getStatut());

        IllegalStateException error = assertThrows(IllegalStateException.class, dossier::cloturer);

        assertEquals("le dossier est deja cloture",error.getMessage());

        assertEquals(StatutDossier.CLOTURE,dossier.getStatut());

    }

    @Test
    void devraitCreerUnDossierAvecUnTitreDossier() {

        TitreDossier titre =
                new TitreDossier("Crédit immobilier");

        Dossier dossier = new Dossier(1L, titre);

        assertEquals(titre, dossier.getTitre());
        assertEquals(StatutDossier.EN_COURS, dossier.getStatut());
    }

    @Test
    void devraitRefuserUnDossierSansTitre() {

        IllegalArgumentException erreur = assertThrows(
                IllegalArgumentException.class,
                () -> new Dossier(1L, null)
        );

        assertEquals("Le titre est obligatoire", erreur.getMessage());
    }

    @Test
    void devraitAjouterUnePieceJustificativeDansUnDossierEnCours() {

        TitreDossier titre = new TitreDossier("Crédit immobilier");
        Dossier dossier = new Dossier(1L, titre);

        PieceJustificative piece =
                new PieceJustificative("Justificatif de revenus");

        dossier.ajouterPieceJustificative(piece);

        assertEquals(1,dossier.getPieceJustificatives().size());
        assertTrue(dossier.getPieceJustificatives().contains(piece));
    }

    @Test
    void devraitInterdireLaModificationDirecteDesPieces() {

        Dossier dossier = new Dossier(
                1L,
                new TitreDossier("Crédit immobilier")
        );

        PieceJustificative piece =
                new PieceJustificative("Carte identité");

        assertThrows(
                UnsupportedOperationException.class,
                () -> dossier.getPieceJustificatives().add(piece)
        );

        assertEquals(0, dossier.getPieceJustificatives().size());
    }

    @Test
    void devraitRefuserAjoutPieceSurDossierCloture() {

        Dossier dossier = new Dossier(
                1L,
                new TitreDossier("Crédit immobilier")
        );

        PieceJustificative piece =
                new PieceJustificative("Carte identité");

        dossier.cloturer();

        IllegalStateException error =assertThrows(
                IllegalStateException.class,
                () -> dossier.ajouterPieceJustificative(piece)
        );

        assertEquals("Le dossier est cloturer impossible d'ajoute une piece justificative",error.getMessage());
        assertEquals(0, dossier.getPieceJustificatives().size());
    }

    @Test
    void devraitRefuserUnePieceJustificativeNull() {

        Dossier dossier = new Dossier(
                1L,
                new TitreDossier("Crédit immobilier")
        );

        IllegalArgumentException error =assertThrows(
                IllegalArgumentException.class,
                () -> dossier.ajouterPieceJustificative(null)
        );

        assertEquals("Impossible d'ajouter une piece null",error.getMessage());
        assertEquals(0, dossier.getPieceJustificatives().size());
    }

}
