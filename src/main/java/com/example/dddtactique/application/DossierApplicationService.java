package com.example.dddtactique.application;

import com.example.dddtactique.domaine.Dossier;
import com.example.dddtactique.domaine.DossierRepository;

import java.util.NoSuchElementException;


public class DossierApplicationService {

    private final DossierRepository repository;

    public DossierApplicationService(DossierRepository repository) {
        this.repository = repository;
    }

    public void cloturer(Long id){

        Dossier dossier = repository.findById(id).orElseThrow(()-> new NoSuchElementException("Dossier non trouvé") );

        dossier.cloturer();

        repository.save(dossier);

    }

}
