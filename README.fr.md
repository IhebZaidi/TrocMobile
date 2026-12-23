<p align="center"><img src="assets/trocit-logo.png" width="420" alt="Trocit"></p>

<p align="center"><a href="README.md">English</a> | <b>Français</b></p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-8-1f6f63" alt="Java">
  <img src="https://img.shields.io/badge/Codename%20One-mobile-1f6f63" alt="Codename One">
  <img src="https://img.shields.io/badge/REST-API-1f6f63" alt="REST">
  <img src="https://img.shields.io/badge/ESPRIT-team%20project-8b1a1a" alt="ESPRIT">
</p>

Voici la version mobile de Trocit, pour échanger des objets au lieu de les acheter. Une équipe l'a réalisée à ESPRIT en 2022–2023 avec Codename One, qui transforme un seul projet Java en application Android et iPhone.

La version de bureau est dans [trocit](https://github.com/IhebZaidi/trocit).

## Modules

Chaque membre de l'équipe a réalisé un module sous forme d'application séparée, dans son propre dossier.

| Dossier | Ce qu'il fait | Prêt à ouvrir |
|---|---|---|
| `communaute/` | Créer, modifier et chercher des communautés et des clubs | Oui |
| `dons/` | Ajouter, modifier et lister des dons | Oui |
| `livraison/` | Trocs et livraisons, avec une carte | Oui |
| `offres/` | Offres et catégories, avec recherche | Oui |
| `expertise/` | Expertises et rapports | Code source seulement |
| `utilisateurs/` | Connexion, utilisateurs et portefeuille | Code source seulement |

## Comment c'est construit

```mermaid
flowchart LR
    A["Écrans<br/>Form"] --> B["Services"]
    B -->|HTTP et JSON| C["Serveur web<br/>port 8000"]
    C --> D[("Base de données")]
```

1. Un **formulaire** (Form) est un écran de l'application.
2. Un **service** envoie la demande au serveur web et transforme la réponse JSON en objets Java.
3. Le **serveur web** lit et écrit dans la base de données. C'est un projet séparé, qui n'est pas dans ce dépôt.

## Lancer un module

Il faut NetBeans avec l'extension Codename One, Java 8, et le serveur web lancé sur `http://127.0.0.1:8000`.

1. Téléchargez le projet :
   ```bash
   git clone https://github.com/IhebZaidi/TrocMobile.git
   ```
2. Dans NetBeans, ouvrez un des dossiers marqués « Oui » ci-dessus, par exemple `communaute`.
3. Lancez le projet. Le simulateur Codename One s'ouvre.

Les e-mails et les SMS demandent vos propres comptes. Remplacez les valeurs qui commencent par `YOUR_` dans `Mail.java` et `sms.java`, sans les envoyer sur GitHub.

## À propos du projet

C'est un projet étudiant. Il montre notre travail en équipe et n'est pas prêt pour de vrais utilisateurs. Une vraie application doit envoyer les e-mails et les SMS depuis le serveur, pour ne garder aucun mot de passe sur le téléphone.
