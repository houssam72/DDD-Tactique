package com.example.dddtactique.domaine;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class TitreDossierTest {

    @Test
    void doitConstruireUnTitre(){
        TitreDossier titre= new TitreDossier("Titre");

        assertEquals("Titre",titre.getTitre());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void doitThrowErrorSiTitreVideNullOuEsapce(String titre){

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,()->new TitreDossier(titre));

        assertEquals("Invalide titre", error.getMessage() );

    }

    @Test
    void devraitConsidererDeuxTitresIdentiquesCommeEgaux() {

        TitreDossier titre1= new TitreDossier("Crédit immobilier");
        TitreDossier titre2= new TitreDossier("Crédit immobilier");

        assertEquals(titre1,titre2);

        assertEquals(titre1.getTitre(),titre2.getTitre());

        assertEquals(titre1.hashCode(),titre2.hashCode());

    }

    @Test
    void devraitConsidererDeuxTitresDifferentsCommeNonEgaux() {

        TitreDossier titre1= new TitreDossier("Crédit immobilier");
        TitreDossier titre2= new TitreDossier("Crédit conso");

        assertNotEquals(titre1,titre2);

        assertNotEquals(titre1.getTitre(),titre2.getTitre());

    }


}
