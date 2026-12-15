package com.example.dddtactique.application;

import com.example.dddtactique.domaine.Dossier;
import com.example.dddtactique.domaine.DossierRepository;
import com.example.dddtactique.domaine.StatutDossier;
import com.example.dddtactique.domaine.TitreDossier;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DossierApplicationServiceTests {

    @Mock
    DossierRepository repository;

    @InjectMocks
    DossierApplicationService service;


    @Test
    void devraitCloturerEtSauvegarderUnDossier() {


        TitreDossier titre = new TitreDossier("credit Immobilier");
        Dossier dossier = new Dossier(1L,titre);

        // Arrange :
        when(repository.findById(1L)).thenReturn(Optional.of(dossier));

        // Act :
        service.cloturer(1L);

        // Assert :
        assertEquals(StatutDossier.CLOTURE,dossier.getStatut());
        verify(repository).save(dossier);
    }

    @Test
    void devraitRefuserClotureSiDossierInexistant() {

        // Arrange :
        when(repository.findById(1L)).thenReturn(Optional.empty());


        // Act + Assert :
        NoSuchElementException error = assertThrows(NoSuchElementException.class, ()->service.cloturer(1L));
        assertEquals("Dossier non trouvé", error.getMessage());
        verify(repository,never()).save(any(Dossier.class));
    }


    @Test
    void devraitRefuserClotureSiDossierDejaCloture() {

        TitreDossier titre = new TitreDossier("credit Immobilier");
        Dossier dossier = new Dossier(1L,titre);
        dossier.cloturer();

        // Arrange :
        when(repository.findById(1L)).thenReturn(Optional.of(dossier));


        // Assert + Assert :

        assertEquals(StatutDossier.CLOTURE, dossier.getStatut());

        IllegalStateException error = assertThrows(IllegalStateException.class,()->service.cloturer(1L));

        assertEquals("le dossier est deja cloture", error.getMessage());
        verify(repository,never()).save(any(Dossier.class));
        assertEquals(StatutDossier.CLOTURE, dossier.getStatut());
    }


}
