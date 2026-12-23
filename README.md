<p align="center"><img src="assets/trocit-logo.png" width="420" alt="Trocit"></p>

<p align="center"><b>English</b> | <a href="README.fr.md">Français</a></p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-8-1f6f63" alt="Java">
  <img src="https://img.shields.io/badge/Codename%20One-mobile-1f6f63" alt="Codename One">
  <img src="https://img.shields.io/badge/REST-API-1f6f63" alt="REST">
  <img src="https://img.shields.io/badge/ESPRIT-team%20project-8b1a1a" alt="ESPRIT">
</p>

This is the mobile version of Trocit, where people swap goods instead of buying them. A team built it at ESPRIT in 2022–2023 with Codename One, which turns one Java project into an Android and iPhone app.

The desktop version is in [trocit](https://github.com/IhebZaidi/trocit).

## Modules

Each member of the team built one module as a separate application, in its own folder.

| Folder | What it does | Ready to open |
|---|---|---|
| `communaute/` | Create, edit and search communities and clubs | Yes |
| `dons/` | Add, edit and list donations | Yes |
| `livraison/` | Swaps and their deliveries, with a map | Yes |
| `offres/` | Offers and categories, with search | Yes |
| `expertise/` | Expert reviews and reports | Source code only |
| `utilisateurs/` | Sign in, users and wallet | Source code only |

## How it is built

```mermaid
flowchart LR
    A["Screens<br/>Form"] --> B["Services"]
    B -->|HTTP and JSON| C["Web server<br/>port 8000"]
    C --> D[("Database")]
```

1. A **form** is a screen of the app.
2. A **service** sends the request to the web server and turns the JSON answer into Java objects.
3. The **web server** reads and writes in the database. It is a separate project and is not in this repository.

## Run a module

You need NetBeans with the Codename One plugin, Java 8, and the web server running on `http://127.0.0.1:8000`.

1. Clone the project:
   ```bash
   git clone https://github.com/IhebZaidi/TrocMobile.git
   ```
2. In NetBeans, open one of the folders marked "Yes" above, such as `communaute`.
3. Run the project. The Codename One simulator opens.

Emails and SMS need your own accounts. Replace the values that start with `YOUR_` in `Mail.java` and `sms.java`, and do not commit them.

## About this project

This is a student project. It shows how we worked as a team, and it is not ready for real users. A real app should send emails and SMS from the server, so that no password is stored on the phone.
