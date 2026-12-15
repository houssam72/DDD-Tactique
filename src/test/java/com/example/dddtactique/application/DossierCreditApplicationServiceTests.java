package com.example.dddtactique.application;

import com.example.dddtactique.domaine.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)

public class DossierCreditApplicationServiceTests {


    @Mock
    DossierCreditRepository repository;

    @InjectMocks
    DossierCreditApplicationService service;


    @Test
    void devraitCloturerEtSauvegarderUnDossier() {


        MontantCredit montant = new MontantCredit(new BigDecimal("150.00"));
        DossierCredit dossier = new DossierCredit(1L,montant);

        // Arrange :
        when(repository.findById(1L)).thenReturn(Optional.of(dossier));

        // Act :
        service.cloturer(1L);

        // Assert :
        assertEquals(StatutDossier.CLOTURE,dossier.getStatutDossier());
        verify(repository).save(dossier);
    }

    @Test
    void devraitRefuserClotureSiDossierInexistant() {

        // Arrange :
        when(repository.findById(1L)).thenReturn(Optional.empty());


        // Act + Assert :
        NoSuchElementException error = assertThrows(NoSuchElementException.class, ()->service.cloturer(1L));
        assertEquals("Dossier non trouvé", error.getMessage());
        verify(repository,never()).save(any(DossierCredit.class));
    }


    @Test
    void devraitRefuserClotureSiDossierDejaCloture() {

        MontantCredit montant = new MontantCredit(new BigDecimal("150.00"));
        DossierCredit dossier = new DossierCredit(1L,montant);

        dossier.cloturer();

        // Arrange :
        when(repository.findById(1L)).thenReturn(Optional.of(dossier));


        // Assert + Assert :

        assertEquals(StatutDossier.CLOTURE, dossier.getStatutDossier());

        IllegalStateException error = assertThrows(IllegalStateException.class,()->service.cloturer(1L));

        assertEquals("Le dossier est deja cloture", error.getMessage());
        verify(repository,never()).save(any(DossierCredit.class));
        assertEquals(StatutDossier.CLOTURE, dossier.getStatutDossier());
    }
}
