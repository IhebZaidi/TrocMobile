/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.myapp;

import Entities.Categorie;
import Entities.Offre;
import Services.CategorieService;
import Services.Mail;
import Services.sms;
import com.codename1.components.ToastBar;
import com.codename1.ui.Button;
import com.codename1.ui.ButtonGroup;
import static com.codename1.ui.Component.LEFT;
import static com.codename1.ui.Component.RIGHT;
import com.codename1.ui.Container;
import com.codename1.ui.FontImage;
import com.codename1.ui.Form;
import com.codename1.ui.Label;
import com.codename1.ui.RadioButton;
import com.codename1.ui.TextField;
import com.codename1.ui.Toolbar;
import com.codename1.ui.layouts.BorderLayout;
import com.codename1.ui.layouts.BoxLayout;
import com.codename1.ui.layouts.GridLayout;
import com.codename1.ui.plaf.UIManager;
import com.codename1.ui.util.Resources;



/**
 *
 * @author Root
 */
public class AddCategorieForm extends Form {
    private Resources themes;

    public AddCategorieForm(Resources theme) {
        super(new BorderLayout(BorderLayout.CENTER_BEHAVIOR_CENTER_ABSOLUTE));
        
       
        TextField nom = new TextField("", "Nom", 20, TextField.ANY) ;
         TextField description = new TextField("", "Description", 20, TextField.ANY) ;

       
        
        Label nomIcon = new Label("", "TextField");
        Label descriptionIcon = new Label("", "TextField");
       
       
        nomIcon.getAllStyles().setMargin(RIGHT, 0);
        descriptionIcon.getAllStyles().setMargin(RIGHT, 0);

       
        
        FontImage.setMaterialIcon(nomIcon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(descriptionIcon, FontImage.MATERIAL_PERSON_OUTLINE, 3);

        
        Button registerButton = new Button("Proposer une Categorie");
        registerButton.setUIID("Addsponsor");
        
          Button retour = new Button("retour");
        retour.setUIID("retour");
        
        retour.addActionListener((evtt) -> {
       
              themes = UIManager.initFirstTheme("/theme");
                new  OffreForm(themes).show();
             Toolbar.setGlobalToolbar(true);
        });
        registerButton.addActionListener(e -> {
            Toolbar.setGlobalToolbar(false);
            CategorieService service= new CategorieService();
            Categorie c = new Categorie();
            c.setNom(nom.getText());
           c.setDescription(description.getText());
          /* u.setImageFilename(imageFilename.getText());
           u.setCategorie(categorie.getText());
           u.setDate(new Date()); // automatically set the current date

           String type = "";
           if (bienRadio.isSelected()) {
               type = "Bien";
           } else if (serviceRadio.isSelected()) {
               type = "Service";
           }
           u.setType(type);
*/
           ToastBar.Status status = ToastBar.getInstance().createStatus();
           if (nom.getText().equals("")) {
               status.setShowProgressIndicator(true);
               status.setMessage("Saisir le nom");
               status.setExpires(2000);
               status.show();
               
           } else if (description.getText().equals("")) {
               status.setShowProgressIndicator(true);
               status.setMessage("Saisir la description");
               status.setExpires(2000);
               status.show();
           } 
        
           /*else if (categorie.getText().equals("")) {
               status.setShowProgressIndicator(true);
               status.setMessage("categorie cannot be blank");
               status.setExpires(2000);
               status.show();
           } */
           else {
            
                
            
            
            
            
               themes = UIManager.initFirstTheme("/theme");

        // Enable Toolbar on all Forms by default
        Toolbar.setGlobalToolbar(true);
        Toolbar.setCenteredDefault(false);
        Services.CategorieService aa =new CategorieService();
        System.out.println(aa.AfficherCategorie());

           service.register(themes, c);
              
                try {
                    Mail.sendMail("user@example.com", 0,c);
                    sms.sendsms();
                 } catch (Exception ex) {
                }
              
            Toolbar.setGlobalToolbar(true);
       } });
        
       
       
        
  
        // We remove the extra space for low resolution devices so things fit better
     
        
        Container by = BoxLayout.encloseY(

                BorderLayout.center(nom).
                        add(BorderLayout.WEST, nomIcon),
                BorderLayout.center(description).
                        add(BorderLayout.WEST, descriptionIcon),
            registerButton,
            retour            
        );
        add(BorderLayout.CENTER, by);
        
        // for low res and landscape devices
        by.setScrollableY(true);
        by.setScrollVisible(false);
    }
}
