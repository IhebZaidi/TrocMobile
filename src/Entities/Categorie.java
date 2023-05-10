/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Entities;

/**
 *
 * @author Root
 */

public class Categorie {
    private String nom; 
    private String description; 
 
    public Categorie(){
        
    }
    public Categorie( String nom, String description) {
        this.nom = nom;
        this.description = description;
        
    }



    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }



    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setDescription(String description) {
        this.description = description;
    }



    @Override
    public String toString() {
        return "Categorie{description=" + description + '}'+"\n";

       
    }
    
    
}
