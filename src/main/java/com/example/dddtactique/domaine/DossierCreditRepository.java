package com.example.dddtactique.domaine;

import java.util.Optional;

public interface DossierCreditRepository {

    Optional<DossierCredit> findById(Long id);

    DossierCredit save(DossierCredit dossier);
}
