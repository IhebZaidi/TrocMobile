/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.myapp;

import Entities.Club;
import Entities.Livraison;
import Services.ClubService;
import Services.LivraisonService;
import com.codename1.ui.Button;
import com.codename1.ui.ComboBox;
import static com.codename1.ui.Component.LEFT;
import static com.codename1.ui.Component.RIGHT;
import com.codename1.ui.Container;
import com.codename1.ui.Display;
import com.codename1.ui.FontImage;
import com.codename1.ui.Form;
import com.codename1.ui.Label;
import com.codename1.ui.TextField;
import com.codename1.ui.Toolbar;
import com.codename1.ui.layouts.BorderLayout;
import com.codename1.ui.layouts.BoxLayout;
import com.codename1.ui.plaf.UIManager;
import com.codename1.ui.spinner.Picker;
import com.codename1.ui.util.Resources;
import java.time.LocalDate;



public class ModifierLivraisonForm extends Form{
     private Resources themes;
     public ModifierLivraisonForm(Resources theme,Livraison l) {
        super(new BorderLayout(BorderLayout.CENTER_BEHAVIOR_CENTER_ABSOLUTE));
        
       
        System.out.println(l.getIdLivraison());
        
        ComboBox<Integer> idLivreur = new ComboBox<>();
        idLivreur.addItem(5);
        idLivreur.addItem(7);
        idLivreur.addItem(9);
        idLivreur.setSelectedItem(l.getIdLivreur());
  
        Label idTroc = new Label("ID Troc : " + l.getIdTroc());
        
        Picker dateLivraison = new Picker();
        dateLivraison.setType(Display.PICKER_TYPE_DATE);
        dateLivraison.setDate(l.getDateLivraison());
        Picker dateDemande = new Picker();
        dateDemande.setType(Display.PICKER_TYPE_DATE);
        dateDemande.setDate(l.getDateDemande());
        
        ComboBox<String> etatLivraison = new ComboBox<>();
        etatLivraison.addItem("En attente");
        etatLivraison.addItem("En cours de livraison");
        etatLivraison.addItem("Livré");
        etatLivraison.setSelectedItem(l.getEtatLivraison());

        

  
        etatLivraison.getAllStyles().setMargin(LEFT, 0);
        dateDemande.getAllStyles().setMargin(LEFT, 0);
        idTroc.getAllStyles().setMargin(LEFT, 0);
        idLivreur.getAllStyles().setMargin(LEFT, 0);
        dateLivraison.getAllStyles().setMargin(LEFT, 0);


        Label idLivreurIcon = new Label("", "TextField");
        Label dateDemandeIcon = new Label("", "TextField");
        Label dateLivraisonIcon = new Label("", "TextField");
        Label etatLivraisonIcon = new Label("", "TextField");

        
        idLivreurIcon.getAllStyles().setMargin(RIGHT, 0);
        dateDemandeIcon.getAllStyles().setMargin(RIGHT, 0);
        dateLivraisonIcon.getAllStyles().setMargin(RIGHT, 0);
        etatLivraisonIcon.getAllStyles().setMargin(RIGHT, 0);

       
        
        FontImage.setMaterialIcon(idLivreurIcon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(dateDemandeIcon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(dateLivraisonIcon, FontImage.MATERIAL_LOCK_OUTLINE, 3);
        FontImage.setMaterialIcon(etatLivraisonIcon, FontImage.MATERIAL_LOCK_OUTLINE, 3);

        
        
        Button registerButton = new Button("Confirmer livraison");
        registerButton.setUIID("Confirmer");
        
          Button retour = new Button("retour");
        retour.setUIID("retour");
        
        retour.addActionListener((evtt) -> {
       
              themes = UIManager.initFirstTheme("/theme");
                new  LivraisonForm(themes).show();
             Toolbar.setGlobalToolbar(true);
        });
        registerButton.addActionListener(e -> {
            Toolbar.setGlobalToolbar(false);
            LivraisonService service= new LivraisonService();
            int selectedLivreurId = (int) idLivreur.getSelectedItem();
            String selectedEtat = (String) etatLivraison.getSelectedItem();

            Livraison u = new Livraison();
            LocalDate datedemandep = (LocalDate) dateDemande.getValue();
            LocalDate datelivraisonp = (LocalDate) dateLivraison.getValue();


            u.setIdLivraison(l.getIdLivraison());
            u.setIdTroc(Integer.valueOf(idTroc.getText()));
            u.setIdLivreur(selectedLivreurId);
            u.setDateLivraison(java.sql.Date.valueOf(datedemandep.toString()));
            u.setDateDemande(java.sql.Date.valueOf(datedemandep.toString()));
            u.setEtatLivraison(selectedEtat);

       
               themes = UIManager.initFirstTheme("/theme");

        // Enable Toolbar on all Forms by default
        Toolbar.setGlobalToolbar(true);
        Toolbar.setCenteredDefault(false);
        Services.LivraisonService aa =new LivraisonService();

            aa.update(themes, u);
            Toolbar.setGlobalToolbar(true);
        });
        
       
       
        
  
        // We remove the extra space for low resolution devices so things fit better
     
        
        Container by = BoxLayout.encloseY(

               BorderLayout.center(idLivreur).
                        add(BorderLayout.WEST, idLivreurIcon),
                BorderLayout.center(dateDemande).
                       add(BorderLayout.WEST, dateDemandeIcon),
               BorderLayout.center(dateLivraison).
                        add(BorderLayout.WEST, dateLivraisonIcon),
                BorderLayout.center(etatLivraison).
                        add(BorderLayout.WEST, etatLivraisonIcon),
                
                registerButton  ,retour              
        );
        
        // for low res and landscape devices
        by.setScrollableY(true);
        by.setScrollVisible(false);
   
    }
}
