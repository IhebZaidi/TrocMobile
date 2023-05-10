/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.myapp;

import Services.CommunauteService;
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
import com.codename1.ui.util.Resources;

import Entities.Expertise;
import Services.ExpertiseService;
import com.codename1.ui.plaf.UIManager;


public class ModifierExpertiseForm extends Form {
        private Resources themes;

    public ModifierExpertiseForm(Resources theme,Expertise b) {
        super(new BorderLayout(BorderLayout.CENTER_BEHAVIOR_CENTER_ABSOLUTE));
        System.out.println(b.getId_expertise());
  
      
  TextField description = new TextField("", "description", 20, TextField.ANY);
description.setText(b.getDescription());

TextField titre = new TextField("", "titre", 20, TextField.EMAILADDR);
titre.setText(b.getTitre());

TextField date = new TextField("", "date", 20, TextField.ANY);
date.setText(b.getDate());

TextField id_offre = new TextField("", "id_offre", 20, TextField.ANY);
id_offre.setText(String.valueOf(b.getId_offre()));



        description.getAllStyles().setMargin(LEFT, 0);
        titre.getAllStyles().setMargin(LEFT, 0);
        date.getAllStyles().setMargin(LEFT, 0);
        id_offre.getAllStyles().setMargin(LEFT, 0);
       
        
        Label descriptionIcon = new Label("", "TextField");
        Label titreIcon = new Label("", "TextField");
        Label dateIcon = new Label("", "TextField");
        Label id_offreIcon = new Label("", "TextField");
        
        
        descriptionIcon.getAllStyles().setMargin(RIGHT, 0);
        titreIcon.getAllStyles().setMargin(RIGHT, 0);
        dateIcon.getAllStyles().setMargin(RIGHT, 0);
        id_offreIcon.getAllStyles().setMargin(RIGHT, 0);
        
       
        
        FontImage.setMaterialIcon(descriptionIcon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(titreIcon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(dateIcon, FontImage.MATERIAL_LOCK_OUTLINE, 3);
         FontImage.setMaterialIcon(id_offreIcon, FontImage.MATERIAL_LOCK_OUTLINE, 3);
        
        Button registerButton = new Button("Modifier expertise");
        registerButton.setUIID("modifier");
        
        
          Button retour = new Button("retour");
        retour.setUIID("retour");
        
        retour.addActionListener((evtt) -> {
       
              themes = UIManager.initFirstTheme("/theme");
                new  ExpertiseForm(themes).show();
             Toolbar.setGlobalToolbar(true);
        });
        registerButton.addActionListener(e -> {
            Toolbar.setGlobalToolbar(false);
           ExpertiseService service= new ExpertiseService();
            Expertise u = new Expertise();
            
            
            u.setId_expertise(b.getId_expertise());
            u.setDescription(description.getText());
            u.setTitre(titre.getText());
             u.setDate(date.getText());
             u.setId_offre(b.getId_offre());
   
            
            
                        
               themes = UIManager.initFirstTheme("/theme");

        // Enable Toolbar on all Forms by default
        Toolbar.setGlobalToolbar(true);
        Toolbar.setCenteredDefault(false);
        Services.ExpertiseService aa =new ExpertiseService();

            aa.update(themes, u);
            Toolbar.setGlobalToolbar(true);
        });
        
       
       
        
  
        // We remove the extra space for low resolution devices so things fit better
     
        
        Container by = BoxLayout.encloseY(

                BorderLayout.center(description).
                        add(BorderLayout.WEST, descriptionIcon),
                BorderLayout.center(titre).
                        add(BorderLayout.WEST, titreIcon),
                BorderLayout.center(date).
                        add(BorderLayout.WEST, dateIcon),
                BorderLayout.center(id_offre).
                        add(BorderLayout.WEST, id_offreIcon),
        
                registerButton ,retour               
        );
        add(BorderLayout.CENTER, by);
        
        // for low res and landscape devices
        by.setScrollableY(true);
        by.setScrollVisible(false);
    }
}
