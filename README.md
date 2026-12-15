# DDD tactique — CRM bancaire

Projet d'apprentissage du **Domain-Driven Design (DDD) tactique** en Java, à travers la modélisation de dossiers bancaires et un mini-projet de demande de crédit.

## Stack

- **Java 17** · **Spring Boot 4.2.0** · **Maven**
- **JUnit 5** et **Mockito** pour les tests
- Domaine métier en **Java pur**, sans dépendance à Spring, JPA ni à une base de données

## Concepts mis en pratique

| Concept | Application dans le projet |
| --- | --- |
| **Modèle métier riche** | `Dossier.cloturer()` porte la règle de clôture plutôt qu'un setter ou un service. |
| **Entité** | `Dossier` et `DossierCredit` possèdent une identité et un cycle de vie. |
| **Value Object** | `TitreDossier` et `MontantCredit` valident leurs valeurs, sont immuables et définissent `equals()` / `hashCode()`. |
| **Agrégat et racine** | `DossierCredit` contrôle son statut et l'ajout de pièces justificatives. |
| **Invariants métier** | Identifiant et montant valides, double clôture interdite, aucune pièce `null` ni ajout après clôture. |
| **Repository** | Interfaces `DossierRepository` et `DossierCreditRepository`, indépendantes de la persistance. |
| **Service applicatif** | Recherche le dossier, délègue à `cloturer()`, puis demande sa sauvegarde. |

## Parcours réalisé

- **Ex. 21 — Modèle anémique vs riche :** encapsulation et méthode métier `cloturer()`.
- **Ex. 22 — Entités et Value Objects :** `TitreDossier`, validation, immutabilité et égalité par valeur.
- **Ex. 23 — Agrégats :** gestion des `PieceJustificative` et protection de la collection avec `List.copyOf()`.
- **Ex. 24 — Repositories et services :** orchestration, tests unitaires avec repository mocké.
- **Ex. 25 — Mini-projet `DossierCredit` :** `MontantCredit` basé sur `BigDecimal`, invariants, clôture, pièces justificatives et service applicatif.

## Organisation

```text
src/
├── main/java/com/example/dddtactique/
│   ├── domaine/
│   │   ├── Dossier.java, TitreDossier.java, StatutDossier.java
│   │   ├── PieceJustificative.java, MontantCredit.java, DossierCredit.java
│   │   └── DossierRepository.java, DossierCreditRepository.java
│   └── application/
│       ├── DossierApplicationService.java
│       └── DossierCreditApplicationService.java
└── test/java/com/example/dddtactique/
    ├── domaine/        # Tests JUnit des règles métier
    └── application/    # Tests JUnit + Mockito de l'orchestration
```

## Exécuter les tests

```bash
./mvnw test
```

Ou, si Maven est installé globalement : `mvn test`.

## Règle d'architecture retenue

> **Le domaine décide, le service applicatif orchestre, le repository fournit l'accès aux données.**

Les règles métier sont testées directement, sans démarrer Spring. Les services applicatifs sont testés avec Mockito;
