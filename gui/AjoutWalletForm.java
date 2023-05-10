/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;
import com.codename1.components.InfiniteProgress;
import com.codename1.components.ScaleImageLabel;
import com.codename1.components.SpanLabel;
import com.codename1.ui.Button;
import com.codename1.ui.ButtonGroup;
import com.codename1.ui.Component;
import com.codename1.ui.Container;
import com.codename1.ui.Dialog;
import com.codename1.ui.Display;
import com.codename1.ui.Form;
import com.codename1.ui.Graphics;
import com.codename1.ui.Image;
import com.codename1.ui.Label;
import com.codename1.ui.RadioButton;
import com.codename1.ui.Tabs;
import com.codename1.ui.TextField;
import com.codename1.ui.Toolbar;
import com.codename1.ui.layouts.BorderLayout;
import com.codename1.ui.layouts.BoxLayout;
import com.codename1.ui.layouts.FlowLayout;
import com.codename1.ui.layouts.GridLayout;
import com.codename1.ui.layouts.LayeredLayout;
import com.codename1.ui.plaf.Style;
import com.codename1.ui.util.Resources;
import entities.User;
import entities.Wallet;

import java.text.SimpleDateFormat;
import java.util.Date;
import services.UserServices;
import services.WalletServices;
/**
 *
 * @author ncib
 */
public class AjoutWalletForm extends BaseForm {
    
    Form current;
    public AjoutWalletForm(Resources res ) {
        super("Newsfeed",BoxLayout.y()); //herigate men Newsfeed w l formulaire vertical
    
        Toolbar tb = new Toolbar(true);
        current = this ;
        setToolbar(tb);
        getTitleArea().setUIID("Container");
        setTitle("Ajout User");
        getContentPane().setScrollVisible(false);
        
        
      
        TextField nb_jeton = new TextField("", "entrer nom");
        nb_jeton.setUIID("TextFieldBlack");
        addStringValue("Nb_jeton",nb_jeton);
        
        TextField nb_transaction = new TextField("", "entrer prenom!!");
        nb_transaction.setUIID("TextFieldBlack");
        addStringValue("Nb_transaction",nb_transaction);
        
        
        TextField datetransaction = new TextField("", "entrer email");
        datetransaction.setUIID("TextFieldBlack");
        addStringValue("Date_transaction",datetransaction);
        
        
         
        
        
       
        
        Button btnAjouter = new Button("Ajouter");
        addStringValue("", btnAjouter);
        
        
        //onclick button event 

        btnAjouter.addActionListener((e) -> {
            
            
            try {
                
                if(nb_jeton.getText().equals("") || nb_transaction.getText().equals("") || datetransaction.getText().equals("")) {
                    Dialog.show("Veuillez vérifier les données","","Annuler", "OK");
                }
                
                else {
                    InfiniteProgress ip = new InfiniteProgress();; //Loading  after insert data
                
                    final Dialog iDialog = ip.showInfiniteBlocking();
                    
                    
                    
                    //njibo iduser men session (current user)
                    Wallet r = new Wallet(Integer.parseInt(nb_jeton.getText().toString()),Integer.parseInt(nb_transaction.getText().toString()),String.valueOf(datetransaction.getText()));
                    
                    System.out.println("data  reclamation == "+r);
                    
                    
                 //appelle methode ajouterReclamation mt3 service Reclamation bch nzido données ta3na fi base 
                    
                    WalletServices.getInstance().ajoutWallet1(r);
                    
                    iDialog.dispose(); //na7io loading ba3d ma3mlna ajout
                    
                ;
                    
                    
                    refreshTheme();//Actualisation
                            
                }
                
            }catch(Exception ex ) {
                ex.printStackTrace();
            }
            
            
            
            
            
        });
        
        
    }
    
    
      private void addStringValue(String s, Component v) {
        
        add(BorderLayout.west(new Label(s,"PaddedLabel"))
        .add(BorderLayout.CENTER,v));
        add(createLineSeparator(0xeeeeee));
    }

    private void addIntegerValue(String numero,Component v) {
        add(BorderLayout.west(new Label(numero,"PaddedLabel"))
        .add(BorderLayout.CENTER,v));
        add(createLineSeparator(0xeeeeee));
    }

    
    
    
}
