/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Entities;

import java.sql.Date;

/**
 *
 * @author Youssef
 */
public class Livraison {
     private int idLivraison,idLivreur;
    public Date dateDemande;
    private Date dateLivraison;
    String etatLivraison;
    private Troc troc;
    private int idTroc;

    public Livraison() {
    }

    public Livraison(int idLivraison, int idLivreur, Date dateDemande, Date dateLivraison, String etatLivraison, Troc troc, int idTroc) {
        this.idLivraison = idLivraison;
        this.idLivreur = idLivreur;
        this.dateDemande = dateDemande;
        this.dateLivraison = dateLivraison;
        this.etatLivraison = etatLivraison;
        this.troc = troc;
        this.idTroc = idTroc;
    }

    public Livraison(int idLivreur, Date dateDemande, Date dateLivraison, String etatLivraison, Troc troc, int idTroc) {
        this.idLivreur = idLivreur;
        this.dateDemande = dateDemande;
        this.dateLivraison = dateLivraison;
        this.etatLivraison = etatLivraison;
        this.troc = troc;
        this.idTroc = idTroc;
    }

    public Livraison(int idTroc , int idLivreur, Date dateDemande, Date dateLivraison, String etatLivraison) {
        this.idTroc = idTroc;
        this.idLivreur = idLivreur;
        this.dateDemande = dateDemande;
        this.dateLivraison = dateLivraison;
        this.etatLivraison = etatLivraison;
    }

    public int getIdLivraison() {
        return idLivraison;
    }

    public void setIdLivraison(int idLivraison) {
        this.idLivraison = idLivraison;
    }

    public int getIdLivreur() {
        return idLivreur;
    }

    public void setIdLivreur(int idLivreur) {
        this.idLivreur = idLivreur;
    }

    public Date getDateDemande() {
        return dateDemande;
    }

    public void setDateDemande(Date dateDemande) {
        this.dateDemande = dateDemande;
    }

    public Date getDateLivraison() {
        return dateLivraison;
    }

    public void setDateLivraison(Date dateLivraison) {
        this.dateLivraison = dateLivraison;
    }

    public String getEtatLivraison() {
        return etatLivraison;
    }

    public void setEtatLivraison(String etatLivraison) {
        this.etatLivraison = etatLivraison;
    }

    public Troc getTroc() {
        return troc;
    }

    public void setTroc(Troc troc) {
        this.troc = troc;
    }

    public int getIdTroc() {
        return idTroc;
    }

    public void setIdTroc(int idTroc) {
        this.idTroc = idTroc;
    }
    
    
    
}
