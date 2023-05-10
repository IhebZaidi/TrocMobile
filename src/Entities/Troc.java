/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Entities;

/**
 *
 * @author Youssef
 */
public class Troc {
    private int idTroc,numtel1,numtel2,produit1ref,produit2ref;
    String nom1,nom2,shippingAdress1,shippingAdress2,description;

    public Troc() {
    }

    public Troc(int idTroc, int numtel1, int numtel2, int produit1ref, int produit2ref, String nom1, String nom2, String shippingAdress1, String shippingAdress2, String description) {
        this.idTroc = idTroc;
        this.numtel1 = numtel1;
        this.numtel2 = numtel2;
        this.produit1ref = produit1ref;
        this.produit2ref = produit2ref;
        this.nom1 = nom1;
        this.nom2 = nom2;
        this.shippingAdress1 = shippingAdress1;
        this.shippingAdress2 = shippingAdress2;
        this.description = description;
    }

    public Troc(int numtel1, int numtel2, int produit1ref, int produit2ref, String nom1, String nom2, String shippingAdress1, String shippingAdress2, String description) {
        this.numtel1 = numtel1;
        this.numtel2 = numtel2;
        this.produit1ref = produit1ref;
        this.produit2ref = produit2ref;
        this.nom1 = nom1;
        this.nom2 = nom2;
        this.shippingAdress1 = shippingAdress1;
        this.shippingAdress2 = shippingAdress2;
        this.description = description;
    }

    public int getIdTroc() {
        return idTroc;
    }

    public void setIdTroc(int idTroc) {
        this.idTroc = idTroc;
    }

    public int getNumtel1() {
        return numtel1;
    }

    public void setNumtel1(int numtel1) {
        this.numtel1 = numtel1;
    }

    public int getNumtel2() {
        return numtel2;
    }

    public void setNumtel2(int numtel2) {
        this.numtel2 = numtel2;
    }

    public int getProduit1ref() {
        return produit1ref;
    }

    public void setProduit1ref(int produit1ref) {
        this.produit1ref = produit1ref;
    }

    public int getProduit2ref() {
        return produit2ref;
    }

    public void setProduit2ref(int produit2ref) {
        this.produit2ref = produit2ref;
    }

    public String getNom1() {
        return nom1;
    }

    public void setNom1(String nom1) {
        this.nom1 = nom1;
    }

    public String getNom2() {
        return nom2;
    }

    public void setNom2(String nom2) {
        this.nom2 = nom2;
    }

    public String getShippingAdress1() {
        return shippingAdress1;
    }

    public void setShippingAdress1(String shippingAdress1) {
        this.shippingAdress1 = shippingAdress1;
    }

    public String getShippingAdress2() {
        return shippingAdress2;
    }

    public void setShippingAdress2(String shippingAdress2) {
        this.shippingAdress2 = shippingAdress2;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    
    
    
    
}
