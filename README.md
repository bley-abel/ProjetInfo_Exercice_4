# BankManager — Exercice 4

## Description

Une classe de base `BankAccount` est créée, puis 3 classes enfants en héritent :
- `CheckingAccount` (Compte Courant)
- `SavingsAccount` (Compte Épargne)
- `COD` (Certificat de Dépôt)


## Résultat attendu

```
=== Compte Courant ===
Compte : CC-001
Solde  : 1500.0 F CFA
Limite de découvert : 500.0 F CFA

=== Compte Épargne ===
Compte : CE-002
Solde  : 5000.0 F CFA
Taux d'intérêt : 3.5 %
(account lu : CE-002)
(balance lue : 5000.0 F CFA)

=== Certificat de Dépôt ===
Compte : CD-003
Solde  : 10000.0 F CFA
Durée du dépôt : 12 mois
```

## Concepts illustrés

- **Héritage** : `extends` pour hériter d'une classe parente
- **`super()`** : appel du constructeur parent
- **Réutilisation du code** : `afficherInfos()` réutilisée via `super.afficherInfos()`
- **Attributs hérités** : `account` et `balance` accessibles depuis les classes enfants