package com.example.dddtactique.application;


import com.example.dddtactique.domaine.DossierCredit;
import com.example.dddtactique.domaine.DossierCreditRepository;

import java.util.NoSuchElementException;

public class DossierCreditApplicationService {

    private final DossierCreditRepository repository;

    public DossierCreditApplicationService(DossierCreditRepository repository) {
        this.repository = repository;
    }


    public void cloturer(Long id){

        DossierCredit dossier = repository.findById(id).orElseThrow(()-> new NoSuchElementException("Dossier non trouvé") );

        dossier.cloturer();

        repository.save(dossier);

    }

}
