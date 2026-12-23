/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.myapp;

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
import Entities.Livraison;
import Services.LivraisonService;
import com.codename1.components.ToastBar;
import com.codename1.ui.plaf.UIManager;
import utils.sms;


public class AddLivraisonForm extends Form {
        private Resources themes;

    public AddLivraisonForm(Resources theme) {
        super(new BorderLayout(BorderLayout.CENTER_BEHAVIOR_CENTER_ABSOLUTE));
        
        
  
      
        TextField idTroc = new TextField("", "idTroc", 20, TextField.ANY) ;       
        
       
        idTroc.getAllStyles().setMargin(LEFT, 0);
        
        
       
        
        Label idTrocIcon = new Label("", "TextField");
       

        
        idTroc.getAllStyles().setMargin(RIGHT, 0);
       
        
        FontImage.setMaterialIcon(idTrocIcon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        

        
        Button registerButton = new Button("passer la livraison");
        registerButton.setUIID("AddLivraison");
        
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
            Livraison u = new Livraison();
            
                         int id_Troc = Integer.parseInt(idTroc.getText());

            u.setIdTroc(id_Troc);
            
      ToastBar.Status status = ToastBar.getInstance().createStatus();        
            
           if (idTroc.getText().equals(""))
             {
                     status.setShowProgressIndicator(true);
                     
                    status.setMessage("id Troc cant be null");
                    status.setExpires(2000);
                    status.show();  
             }
         
           else
            {
                
            
            
            
            
               themes = UIManager.initFirstTheme("/theme");

        // Enable Toolbar on all Forms by default
        Toolbar.setGlobalToolbar(true);
        Toolbar.setCenteredDefault(false);
        Services.LivraisonService aa =new LivraisonService();

            service.addLivraison(themes, u);
                sms.sendsms();
            Toolbar.setGlobalToolbar(true);
       } });
        
       
       
        
  
        // We remove the extra space for low resolution devices so things fit better
     
        
        Container by = BoxLayout.encloseY(

                BorderLayout.center(idTroc).
                        add(BorderLayout.WEST, idTrocIcon),
                
                 
                registerButton  ,retour              
        );
        add(BorderLayout.CENTER, by);
        
        // for low res and landscape devices
        by.setScrollableY(true);
        by.setScrollVisible(false);
    }
}
