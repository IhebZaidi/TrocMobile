/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Entities;

import java.util.Date;

/**
 *
 * @author MSI
 */

public class Rapport {
  private  int reference;
  private String titre_rapport;
  private String description_produit;
  private String date_rapport;
  private String image;
  private int id_expertise;
 private String etat_rapport;

    public Rapport() {
    }

    public Rapport(int reference, String titre_rapport, String description_produit, String date_rapport, String image, int id_expertise, String etat_rapport) {
        this.reference = reference;
        this.titre_rapport = titre_rapport;
        this.description_produit = description_produit;
        this.date_rapport = date_rapport;
        this.image = image;
        this.id_expertise = id_expertise;
        this.etat_rapport = etat_rapport;
    }

    public Rapport(String titre_rapport, String description_produit, String date_rapport, String image, int id_expertise, String etat_rapport) {
        this.titre_rapport = titre_rapport;
        this.description_produit = description_produit;
        this.date_rapport = date_rapport;
        this.image = image;
        this.id_expertise = id_expertise;
        this.etat_rapport = etat_rapport;
    }

    public int getReference() {
        return reference;
    }

    public String getTitre_rapport() {
        return titre_rapport;
    }

    public String getDescription_produit() {
        return description_produit;
    }

    public String getDate_rapport() {
        return date_rapport;
    }

    public String getImage() {
        return image;
    }

    public int getId_expertise() {
        return id_expertise;
    }

    public String getEtat_rapport() {
        return etat_rapport;
    }

    public void setReference(int reference) {
        this.reference = reference;
    }

    public void setTitre_rapport(String titre_rapport) {
        this.titre_rapport = titre_rapport;
    }

    public void setDescription_produit(String description_produit) {
        this.description_produit = description_produit;
    }

    public void setDate_rapport(String date_rapport) {
        this.date_rapport = date_rapport;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setId_expertise(int id_expertise) {
        this.id_expertise = id_expertise;
    }

    public void setEtat_rapport(String etat_rapport) {
        this.etat_rapport = etat_rapport;
    }

    @Override
    public String toString() {
        return "Rapport{" + "reference=" + reference + ", titre_rapport=" + titre_rapport + ", description_produit=" + description_produit + ", date_rapport=" + date_rapport + ", image=" + image + ", id_expertise=" + id_expertise + ", etat_rapport=" + etat_rapport + '}';
    }
  
 

    
  
    
}
