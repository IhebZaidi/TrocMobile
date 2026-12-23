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
public class Wallet {
    
    private int id_wallet;
    private int nb_jeton;
    private int nb_transaction;
    private String date_transaction;

    public Wallet() {
    }

    public Wallet(int id_wallet, int nb_jeton, int nb_transaction, String date_transaction) {
        this.id_wallet = id_wallet;
        this.nb_jeton = nb_jeton;
        this.nb_transaction = nb_transaction;
        this.date_transaction = date_transaction;
    }

    public Wallet(int nb_jeton, int nb_transaction, String date_transaction) {
        this.nb_jeton = nb_jeton;
        this.nb_transaction = nb_transaction;
        this.date_transaction = date_transaction;
    }

    public int getId_wallet() {
        return id_wallet;
    }

    public void setId_wallet(int id_wallet) {
        this.id_wallet = id_wallet;
    }

    public int getNb_jeton() {
        return nb_jeton;
    }

    public void setNb_jeton(int nb_jeton) {
        this.nb_jeton = nb_jeton;
    }

    public int getNb_transaction() {
        return nb_transaction;
    }

    public void setNb_transaction(int nb_transaction) {
        this.nb_transaction = nb_transaction;
    }

    public String getDate_transaction() {
        return date_transaction;
    }

    public void setDate_transaction(String date_transaction) {
        this.date_transaction = date_transaction;
    }

    @Override
    public String toString() {
        return "Wallet{" + "id_wallet=" + id_wallet + ", nb_jeton=" + nb_jeton + ", nb_transaction=" + nb_transaction + ", date_transaction=" + date_transaction + '}';
    }
    
    
    
    
}
