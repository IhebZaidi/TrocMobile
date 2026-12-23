/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.myapp;

import Entities.Expertise;
import Entities.Rapport;
import Services.ExpertiseService;
import Services.RapportService;
import com.codename1.components.ToastBar;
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
public class AddRapportForm  extends Form {
    private Resources themes;

    public AddRapportForm(Resources theme) {
        super(new BorderLayout(BorderLayout.CENTER_BEHAVIOR_CENTER_ABSOLUTE));
            
        
  
      TextField titre_rapport = new TextField("", "titre_rapport", 20, TextField.EMAILADDR) ;
      TextField description_produit = new TextField("", "description_rapport", 20, TextField.ANY) ;
        TextField date_rapport = new TextField("", "date_rapport", 20, TextField.ANY) ;
        TextField image = new TextField("", "image", 20, TextField.EMAILADDR) ;
         TextField id_expertise = new TextField("", "id_expertise", 20, TextField.ANY) ;
         TextField etat_rapport = new TextField("", "etat_rapport", 20, TextField.EMAILADDR) ;
       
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
         Label  etat_rapportIcon = new Label("", "TextField");
        
        
       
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
        
        Button registerButton = new Button("add Rapport");
        registerButton.setUIID("AddrapportForm");
        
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
            Rapport r = new Rapport();
            
            r.setTitre_rapport(titre_rapport.getText());
            r.setDescription_produit(description_produit.getText());
             r.setDate_rapport(date_rapport.getText());
             r.setImage(image.getText());
             r.setId_expertise(Integer.parseInt(id_expertise.getText()));
             r.setEtat_rapport(etat_rapport.getText());
                        
            
      ToastBar.Status status = ToastBar.getInstance().createStatus();        
            
           if (titre_rapport.getText().equals(""))
             {
                     status.setShowProgressIndicator(true);
                     
                    status.setMessage("adresse cant be null");
                    status.setExpires(2000);
                    status.show();  
             }
         else  if (description_produit.getText().equals(""))
             {
                 status.setShowProgressIndicator(true);
                     
                    status.setMessage("email cant be null");
                    status.setExpires(2000);
                    status.show();  
             }
          else   if (date_rapport.getText().equals(""))
             {
                      status.setShowProgressIndicator(true);
                     
                    status.setMessage("nom cant be null");
                    status.setExpires(2000);
                    status.show();  
             }  
           else   if (image.getText().equals(""))
             {
                      status.setShowProgressIndicator(true);
                     
                    status.setMessage("nom cant be null");
                    status.setExpires(2000);
                    status.show();  
             }  
            else   if (etat_rapport.getText().equals(""))
             {
                      status.setShowProgressIndicator(true);
                     
                    status.setMessage("nom cant be null");
                    status.setExpires(2000);
                    status.show();  
             }  
           else
            {
                
            
            
            
            
               themes = UIManager.initFirstTheme("/theme");

        // Enable Toolbar on all Forms by default
        Toolbar.setGlobalToolbar(true);
        Toolbar.setCenteredDefault(false);
        Services.RapportService aa =new RapportService();
        System.out.println(aa.getAllUsers());

            service.register(themes, r);
            Toolbar.setGlobalToolbar(true);
       } });
        
       
       
        
  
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
                

                registerButton  ,retour              
        );
        add(BorderLayout.CENTER, by);
        
        // for low res and landscape devices
        by.setScrollableY(true);
        by.setScrollVisible(false);
    }
    
}
