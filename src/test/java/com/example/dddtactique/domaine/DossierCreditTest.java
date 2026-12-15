package com.example.dddtactique.domaine;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DossierCreditTest {

    @Test
    void devraitCreerUnDossierCreditEnCours() {

        MontantCredit montant= new MontantCredit(new BigDecimal("150000.00"));

        DossierCredit dossier = new DossierCredit(1L,montant);


        assertEquals(1L,dossier.getId());
        assertEquals(montant, dossier.getMontantCredit());
        assertEquals(StatutDossier.EN_COURS,dossier.getStatutDossier());

    }

    @Test
    void devraitRefuserUnDossierCreditSansMontant() {


        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,()-> new DossierCredit(1L,null));

        assertEquals("Le montant de credit ne peut pas etre null",error.getMessage());

    }

    @ParameterizedTest
    @NullSource
    @ValueSource(longs = {0, -1})
    void devraitRefuserUnIdentifiantInvalide(Long id) {

        MontantCredit montant= new MontantCredit(new BigDecimal("150000.00"));

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,()-> new DossierCredit(id,montant));

        assertEquals("L'identifiant du dossier doit être strictement positif",error.getMessage());
    }


    @Test
    void devraitCloturerUnDossierCreditEnCours() {

        MontantCredit montant= new MontantCredit(new BigDecimal("150000.00"));

        DossierCredit dossier = new DossierCredit(1L,montant);

        assertEquals(StatutDossier.EN_COURS,dossier.getStatutDossier());

        dossier.cloturer();

        assertEquals(StatutDossier.CLOTURE,dossier.getStatutDossier());

    }

    @Test
    void devraitRefuserLaDoubleClotureDuDossierCredit() {

        MontantCredit montant= new MontantCredit(new BigDecimal("150000.00"));

        DossierCredit dossier = new DossierCredit(1L,montant);

        assertEquals(StatutDossier.EN_COURS,dossier.getStatutDossier());

        dossier.cloturer();

        assertEquals(StatutDossier.CLOTURE,dossier.getStatutDossier());

        IllegalStateException error= assertThrows(IllegalStateException.class, dossier::cloturer);

        assertEquals(
                StatutDossier.CLOTURE,
                dossier.getStatutDossier()
        );

        assertEquals("Le dossier est deja cloture", error.getMessage());

    }

    @Test
    void devraitAjouterUnePieceDansUnDossierCreditEnCours() {

        MontantCredit montant= new MontantCredit(new BigDecimal("150000.00"));

        DossierCredit dossier = new DossierCredit(1L,montant);

        PieceJustificative piece = new PieceJustificative("cresit imoo");

        assertEquals(StatutDossier.EN_COURS,dossier.getStatutDossier());

        dossier.ajouterPieceJustificative(piece);

        assertTrue(dossier.getPieceJustificatives().contains(piece));
        assertEquals(1,dossier.getPieceJustificatives().size());
    }

    @Test
    void devraitAjouterPlusiuersPieceDansUnDossierCreditEnCours() {

        MontantCredit montant= new MontantCredit(new BigDecimal("150000.00"));

        DossierCredit dossier = new DossierCredit(1L,montant);

        PieceJustificative piece1 = new PieceJustificative("cresit imoo");
        PieceJustificative piece2 = new PieceJustificative("credit conso");

        assertEquals(StatutDossier.EN_COURS,dossier.getStatutDossier());

        dossier.ajouterPieceJustificative(piece1);
        dossier.ajouterPieceJustificative(piece2);

        assertTrue(dossier.getPieceJustificatives().containsAll(List.of(piece1,piece2)));
        assertEquals(2,dossier.getPieceJustificatives().size());
    }


    @Test
    void devraitThrowerrorSiLaPieceEstNull() {

        MontantCredit montant= new MontantCredit(new BigDecimal("150000.00"));

        DossierCredit dossier = new DossierCredit(1L,montant);


        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,()->dossier.ajouterPieceJustificative(null));

        assertEquals("La piece ne peut pas etre null", error.getMessage());
        assertTrue(dossier.getPieceJustificatives().isEmpty());
    }

    @Test
    void devraitThroeSiOnVeutAjouterUnePieceDansUnDossierCreditCloture() {

        MontantCredit montant= new MontantCredit(new BigDecimal("150000.00"));

        DossierCredit dossier = new DossierCredit(1L,montant);

        PieceJustificative piece = new PieceJustificative("cresit imoo");

        assertEquals(StatutDossier.EN_COURS,dossier.getStatutDossier());

        dossier.cloturer();

        assertEquals(StatutDossier.CLOTURE,dossier.getStatutDossier());


        IllegalStateException error = assertThrows(IllegalStateException.class,()->dossier.ajouterPieceJustificative(piece));

        assertEquals("Le dossier est cloture, l'ajout d'une piece est impossible", error.getMessage());
        assertTrue(dossier.getPieceJustificatives().isEmpty());
    }

    @Test
    void devraitPasAJouterUnePieceAvecLaMethodeGetPieceJustificatives() {

        MontantCredit montant= new MontantCredit(new BigDecimal("150000.00"));

        DossierCredit dossier = new DossierCredit(1L,montant);

        PieceJustificative piece = new PieceJustificative("cresit imoo");

        assertThrows(
                UnsupportedOperationException.class,
                () ->  dossier.getPieceJustificatives().add(piece)
        );

        assertEquals(0,dossier.getPieceJustificatives().size());
    }


}
