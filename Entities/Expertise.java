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
public class Expertise {
    private int id_expertise;
    private String description,titre;
    private String date;
    private int id_offre;
    

    public Expertise() {
    }
     
    public Expertise(int id_expertise, String description, String titre, String date,int id_offre) {
        this.id_expertise = id_expertise;
        this.description = description;
        this.titre = titre;
        this.date = date;
        this.id_offre=id_offre;
    }

    public Expertise(String description, String titre, String date,int id_offre) {
        this.description = description;
        this.titre = titre;
        this.date = date;
        this. id_offre= id_offre;
    }

    public int getId_expertise() {
        return id_expertise;
    }

    public String getDescription() {
        return description;
    }

    public String getTitre() {
        return titre;
    }

    public String getDate() {
        return date;
    }

    public int getId_offre() {
        return id_offre;
    }

    public void setId_expertise(int id_expertise) {
        this.id_expertise = id_expertise;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setId_offre(int id_offre) {
        this.id_offre = id_offre;
    }

    @Override
    public String toString() {
        return "Expertise{" + "id_expertise=" + id_expertise + ", description=" + description + ", titre=" + titre + ", date=" + date + ", id_offre=" + id_offre + '}';
    }

 

    

 
    
    
    
}
