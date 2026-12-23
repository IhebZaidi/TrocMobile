/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edu.esprit.entities;

/**
 *
 * @author Hedi
 */
public class Don {

    private int idDon, jeton;
    private String produit, image, desc, date, nom;

    public Don() {
    }

    public Don(int idDon, int jeton, String produit, String image, String desc, String date, String nom) {
        this.idDon = idDon;
        this.jeton = jeton;
        this.produit = produit;
        this.image = image;
        this.desc = desc;
        this.date = date;
        this.nom = nom;
    }

    public Don(int jeton, String produit, String image, String desc, String date, String nom) {
        this.jeton = jeton;
        this.produit = produit;
        this.image = image;
        this.desc = desc;
        this.date = date;
        this.nom = nom;
    }

    public int getIdDon() {
        return idDon;
    }

    public void setIdDon(int idDon) {
        this.idDon = idDon;
    }

    public int getJeton() {
        return jeton;
    }

    public void setJeton(int jeton) {
        this.jeton = jeton;
    }

    public String getProduit() {
        return produit;
    }

    public void setProduit(String produit) {
        this.produit = produit;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return "ServiceDon{" + "idDon=" + idDon + ", jeton=" + jeton + ", produit=" + produit + ", image=" + image + ", desc=" + desc + ", date=" + date + ", nom=" + nom + '}';
    }
}
