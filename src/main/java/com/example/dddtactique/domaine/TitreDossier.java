package com.example.dddtactique.domaine;

import java.util.Objects;

public final class TitreDossier {

    private final String titre;

    public TitreDossier(String titre) {
        if(titre==null || titre.isBlank())
            throw new IllegalArgumentException("Invalide titre");

        this.titre = titre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TitreDossier that)) return false;
        return Objects.equals(getTitre(), that.getTitre());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTitre());
    }

    public String getTitre() {
        return titre;
    }

}
