package com.example.dddtactique.domaine;

import java.math.BigDecimal;
import java.util.Objects;

public final class MontantCredit {

    private final BigDecimal montant;

    public MontantCredit(BigDecimal montant) {
        if (montant== null || montant.signum() <= 0)
            throw new IllegalArgumentException("Le montant demandé doit être strictement positif");

        this.montant = montant.stripTrailingZeros();
    }

    public BigDecimal getMontant() {
        return montant;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MontantCredit that)) return false;
        return Objects.equals(getMontant(), that.getMontant());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getMontant());
    }
}
