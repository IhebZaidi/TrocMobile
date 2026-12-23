/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.myapp;

import Entities.Expertise;
import Entities.Rapport;
import Services.RapportService;
import Services.RapportService;
import com.codename1.ui.Button;
import static com.codename1.ui.Component.LEFT;
import static com.codename1.ui.Component.RIGHT;
import com.codename1.ui.Container;
import com.codename1.ui.FontImage;
import com.codename1.ui.Form;
import com.codename1.ui.Label;
import com.codename1.ui.TextField;
import com.codename1.ui.Toolbar;
import com.codename1.ui.layouts.BorderLayout;
import com.codename1.ui.layouts.BoxLayout;
import com.codename1.ui.plaf.UIManager;
import com.codename1.ui.util.Resources;

/**
 *
 * @author MSI
 */
public class ModifierRapportForm extends Form {
     private Resources themes;

    public ModifierRapportForm(Resources theme,Rapport r) {
        super(new BorderLayout(BorderLayout.CENTER_BEHAVIOR_CENTER_ABSOLUTE));
        System.out.println(r.getReference());
  
      
  TextField titre_rapport = new TextField("", "titre_rapoort", 20, TextField.ANY);
titre_rapport.setText(r.getTitre_rapport());

TextField description_produit = new TextField("", "description_produit", 20, TextField.EMAILADDR);
description_produit.setText(r.getTitre_rapport());

TextField date_rapport = new TextField("", "date_rapport", 20, TextField.ANY);
date_rapport.setText(r.getDate_rapport());

TextField image = new TextField("", "image", 20, TextField.ANY);
image.setText(r.getImage());

TextField id_expertise = new TextField("", "id_expertise", 20, TextField.ANY);
id_expertise.setText(String.valueOf(r.getId_expertise()));

TextField etat_rapport = new TextField("", "etat_rapport", 20, TextField.ANY);
etat_rapport.setText(r.getEtat_rapport());



        titre_rapport.getAllStyles().setMargin(LEFT, 0);
        description_produit.getAllStyles().setMargin(LEFT, 0);
        date_rapport.getAllStyles().setMargin(LEFT, 0);
        image.getAllStyles().setMargin(LEFT, 0);
        id_expertise.getAllStyles().setMargin(LEFT, 0);
        etat_rapport.getAllStyles().setMargin(LEFT, 0);
       
        
        Label titre_rapportIcon = new Label("", "TextField");
        Label description_produitIcon = new Label("", "TextField");
        Label date_rapportIcon = new Label("", "TextField");
        Label imageIcon = new Label("", "TextField");
        Label id_expertiseIcon = new Label("", "TextField");
        Label etat_rapportIcon = new Label("", "TextField");
        
        
      titre_rapportIcon.getAllStyles().setMargin(RIGHT, 0);
        description_produitIcon.getAllStyles().setMargin(RIGHT, 0);
        date_rapportIcon.getAllStyles().setMargin(RIGHT, 0);
        imageIcon.getAllStyles().setMargin(RIGHT, 0);
        id_expertiseIcon.getAllStyles().setMargin(RIGHT, 0);
        etat_rapportIcon.getAllStyles().setMargin(RIGHT, 0);
        
       
        
        FontImage.setMaterialIcon(titre_rapportIcon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(description_produitIcon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(date_rapportIcon, FontImage.MATERIAL_LOCK_OUTLINE, 3);
         FontImage.setMaterialIcon(imageIcon, FontImage.MATERIAL_LOCK_OUTLINE, 3);
         FontImage.setMaterialIcon(id_expertiseIcon, FontImage.MATERIAL_LOCK_OUTLINE, 3);
         FontImage.setMaterialIcon(etat_rapportIcon, FontImage.MATERIAL_LOCK_OUTLINE, 3);
        
        Button registerButton = new Button("Modifier Rapport");
        registerButton.setUIID("modifier");
        
        
          Button retour = new Button("retour");
        retour.setUIID("retour");
        
        retour.addActionListener((evtt) -> {
       
              themes = UIManager.initFirstTheme("/theme");
                new  RapportForm(themes).show();
             Toolbar.setGlobalToolbar(true);
        });
        registerButton.addActionListener(e -> {
            Toolbar.setGlobalToolbar(false);
           RapportService service= new RapportService();
            Rapport u = new Rapport();
            
            
            u.setReference(r.getReference());
            u.setTitre_rapport(titre_rapport.getText());
            u.setDescription_produit(description_produit.getText());
             u.setDate_rapport(date_rapport.getText());
             u.setImage(image.getText());
             u.setId_expertise(r.getId_expertise());
              u.setEtat_rapport(etat_rapport.getText());
   
            
            
                        
               themes = UIManager.initFirstTheme("/theme");

        // Enable Toolbar on all Forms by default
        Toolbar.setGlobalToolbar(true);
        Toolbar.setCenteredDefault(false);
        Services.RapportService aa =new RapportService();

            aa.update(themes, u);
            Toolbar.setGlobalToolbar(true);
        });
        
       
       
        
  
        // We remove the extra space for low resolution devices so things fit better
     
        
        Container by = BoxLayout.encloseY(

                BorderLayout.center(titre_rapport).
                        add(BorderLayout.WEST, titre_rapportIcon),
                BorderLayout.center(description_produit).
                        add(BorderLayout.WEST, description_produitIcon),
                BorderLayout.center(date_rapport).
                        add(BorderLayout.WEST, date_rapportIcon),
                BorderLayout.center(image).
                        add(BorderLayout.WEST, imageIcon),
                BorderLayout.center(id_expertise).
                        add(BorderLayout.WEST, id_expertiseIcon),
                BorderLayout.center(etat_rapport).
                        add(BorderLayout.WEST, etat_rapportIcon),
        
        
        
                registerButton ,retour               
        );
        add(BorderLayout.CENTER, by);
        
        // for low res and landscape devices
        by.setScrollableY(true);
        by.setScrollVisible(false);
    }
    
}
