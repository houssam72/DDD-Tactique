package com.example.dddtactique.domaine;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class MontantCreditTest {


    @Test
    void devraitCreeUnNouveauObjet(){

        MontantCredit montant = new MontantCredit(new BigDecimal("150000.00"));

        assertEquals(new BigDecimal("150000.00").stripTrailingZeros(),montant.getMontant());


    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1"})
    void devraitThrowErrorSiMontantNEstPasStrictPositif(String value){

        IllegalArgumentException error =assertThrows(IllegalArgumentException.class,()->new MontantCredit(new BigDecimal(value))) ;

        assertEquals("Le montant demandé doit être strictement positif",error.getMessage());


    }

    @Test
    void devraitThrowErrorSiOnVeuxContruirAvecUnNull(){

        IllegalArgumentException error =assertThrows(IllegalArgumentException.class,()->new MontantCredit(null)) ;

        assertEquals("Le montant demandé doit être strictement positif",error.getMessage());


    }

    @Test
    void devraitConsidererDeuxMontantsEquivalentsCommeEgaux() {

        MontantCredit montant1 =
                new MontantCredit(new BigDecimal("150000.00000"));

        MontantCredit montant2 =
                new MontantCredit(new BigDecimal("150000.00"));

        assertEquals(montant1,montant2);
        assertEquals(montant1.getMontant(),montant2.getMontant());
        assertEquals(montant1.hashCode(),montant2.hashCode());
    }

    @Test
    void devraitConsidererDeuxMontantsDifferentsCommeNonEgaux() {

        MontantCredit montant1 =
                new MontantCredit(new BigDecimal("150000.00"));

        MontantCredit montant2 =
                new MontantCredit(new BigDecimal("200000.00"));

        assertNotEquals(montant1,montant2);
        assertNotEquals(montant1.getMontant(),montant2.getMontant());
    }

}
