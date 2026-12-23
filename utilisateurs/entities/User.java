/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entities;

/**
 *
 * @author ncib
 */
public class User {
    private int id;
    private String prenom;
    private String nom;
    private int Numero;
    private String Email;
    private String Adresse;
    private String Password;
    private String genre;
    private String role;
    private Wallet wallet;

    public User() {
    }

    
    public User(int id, String prenom, String nom, int Numero, String Email, String Adresse, String Password, String genre, String role, Wallet wallet) {
        this.id = id;
        this.prenom = prenom;
        this.nom = nom;
        this.Numero = Numero;
        this.Email = Email;
        this.Adresse = Adresse;
        this.Password = Password;
        this.genre = genre;
        this.role = role;
        this.wallet = wallet;
    }

    public User(String prenom, String nom, int Numero, String Email, String Adresse, String Password, String genre, String role, Wallet wallet) {
        this.prenom = prenom;
        this.nom = nom;
        this.Numero = Numero;
        this.Email = Email;
        this.Adresse = Adresse;
        this.Password = Password;
        this.genre = genre;
        this.role = role;
        this.wallet = wallet;
    }

    public User(String prenom, String nom, int Numero, String Email, String Adresse, String Password, String genre, String role) {
        this.prenom = prenom;
        this.nom = nom;
        this.Numero = Numero;
        this.Email = Email;
        this.Adresse = Adresse;
        this.Password = Password;
        this.genre = genre;
        this.role = role;
    }

    public User(int id, String prenom, String nom, int Numero, String Email, String Adresse, String Password, String genre, String role) {
        this.id = id;
        this.prenom = prenom;
        this.nom = nom;
        this.Numero = Numero;
        this.Email = Email;
        this.Adresse = Adresse;
        this.Password = Password;
        this.genre = genre;
        this.role = role;
    }
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getNumero() {
        return Numero;
    }

    public void setNumero(int Numero) {
        this.Numero = Numero;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public String getAdresse() {
        return Adresse;
    }

    public void setAdresse(String Adresse) {
        this.Adresse = Adresse;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String Password) {
        this.Password = Password;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Wallet getWallet() {
        return wallet;
    }

    public void setWallet(Wallet wallet) {
        this.wallet = wallet;
    }

    @Override
    public String toString() {
        return "User{" + "id=" + id + ", prenom=" + prenom + ", nom=" + nom + ", Numero=" + Numero + ", Email=" + Email + ", Adresse=" + Adresse + ", Password=" + Password + ", genre=" + genre + ", role=" + role + ", wallet=" + wallet + '}';
    }
    
    
    
    
    
}
