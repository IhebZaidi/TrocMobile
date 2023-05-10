/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.myapp;

import Entities.Troc;
import Services.TrocService;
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


public class ModifierTrocForm extends Form{
     private Resources themes;
     public ModifierTrocForm(Resources theme,Troc t) {
        super(new BorderLayout(BorderLayout.CENTER_BEHAVIOR_CENTER_ABSOLUTE));
        
       
        System.out.println(t.getIdTroc());
  
        TextField produit1ref = new TextField("", "produit1ref", 20, TextField.EMAILADDR) ;
        produit1ref.setText(String.valueOf(t.getProduit1ref()));
       
        TextField produit2ref = new TextField("", "produit2ref", 20, TextField.EMAILADDR) ;
        produit2ref.setText(String.valueOf(t.getProduit2ref()));
        
       
        TextField Nom1 = new TextField("", "Nom1", 20, TextField.ANY) ;
        Nom1.setText(t.getNom1());
        
        TextField Nom2 = new TextField("", "Nom2", 20, TextField.ANY) ;
        Nom2.setText(t.getNom2());
        
        TextField numtel1 = new TextField("", "numtel1", 20, TextField.EMAILADDR) ;
        numtel1.setText(String.valueOf(t.getNumtel1()));
        
        TextField numtel2 = new TextField("", "numtel2", 20, TextField.EMAILADDR) ;
        numtel2.setText(String.valueOf(t.getNumtel2()));
        
        TextField ShippingAdress1 = new TextField("", "ShippingAdress1", 20, TextField.ANY) ;
        ShippingAdress1.setText(t.getShippingAdress1());
        
        TextField ShippingAdress2 = new TextField("", "ShippingAdress2", 20, TextField.ANY) ;
        ShippingAdress2.setText(t.getShippingAdress2());
        
        TextField Description = new TextField("", "description", 20, TextField.ANY) ;
        Description.setText(t.getDescription());
        
       
        produit1ref.getAllStyles().setMargin(LEFT, 0);
        produit2ref.getAllStyles().setMargin(LEFT, 0);
        Nom1.getAllStyles().setMargin(LEFT, 0);
        Nom2.getAllStyles().setMargin(LEFT, 0);
        numtel1.getAllStyles().setMargin(LEFT, 0);
        numtel2.getAllStyles().setMargin(LEFT, 0);
        ShippingAdress1.getAllStyles().setMargin(LEFT, 0);
        ShippingAdress2.getAllStyles().setMargin(LEFT, 0);
        Description.getAllStyles().setMargin(LEFT, 0);
        
       
        
        Label produit1refIcon = new Label("", "TextField");
        Label produit2refIcon = new Label("", "TextField");
        Label Nom1Icon = new Label("", "TextField");
        Label Nom2Icon = new Label("", "TextField");
        Label numtel1Icon = new Label("", "TextField");
        Label numtel2Icon = new Label("", "TextField");
        Label ShippingAdress1Icon = new Label("", "TextField");
        Label ShippingAdress2Icon = new Label("", "TextField");
        Label DescriptionIcon = new Label("", "TextField");

        
        produit1refIcon.getAllStyles().setMargin(RIGHT, 0);
        produit2refIcon.getAllStyles().setMargin(RIGHT, 0);
        Nom1Icon.getAllStyles().setMargin(RIGHT, 0);
        Nom2Icon.getAllStyles().setMargin(RIGHT, 0);
        numtel1Icon.getAllStyles().setMargin(RIGHT, 0);
        numtel2Icon.getAllStyles().setMargin(RIGHT, 0);
        ShippingAdress1Icon.getAllStyles().setMargin(RIGHT, 0);
        ShippingAdress2Icon.getAllStyles().setMargin(RIGHT, 0);
        DescriptionIcon.getAllStyles().setMargin(RIGHT, 0);

        

        
        FontImage.setMaterialIcon(produit1refIcon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(produit2refIcon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(Nom1Icon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(Nom2Icon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(numtel1Icon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(numtel2Icon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(ShippingAdress1Icon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(ShippingAdress2Icon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(DescriptionIcon, FontImage.MATERIAL_PERSON_OUTLINE, 3);

        
        
        Button registerButton = new Button("modifier troc");
        registerButton.setUIID("modifier");
        
          Button retour = new Button("retour");
        retour.setUIID("retour");
        
        retour.addActionListener((evtt) -> {
       
              themes = UIManager.initFirstTheme("/theme");
                new  TrocFrom(themes).show();
             Toolbar.setGlobalToolbar(true);
        });
        registerButton.addActionListener(e -> {
            Toolbar.setGlobalToolbar(false);
            TrocService service= new TrocService();
            Troc u = new Troc();

                         int num_tel1 = Integer.parseInt(numtel1.getText());
                         int num_tel2 = Integer.parseInt(numtel2.getText());
                         int produit1_ref = Integer.parseInt(produit1ref.getText());
                         int produit2_ref = Integer.parseInt(produit2ref.getText());

            u.setIdTroc(t.getIdTroc());
            u.setProduit1ref(produit1_ref);
            u.setProduit2ref(produit2_ref);
            u.setNom1(Nom1.getText());
            u.setNom2(Nom2.getText());
            u.setNumtel1(num_tel1);
            u.setNumtel2(num_tel2);
            u.setShippingAdress1(ShippingAdress1.getText());
            u.setShippingAdress2(ShippingAdress2.getText());
            u.setDescription(Description.getText());
       
               themes = UIManager.initFirstTheme("/theme");

        // Enable Toolbar on all Forms by default
        Toolbar.setGlobalToolbar(true);
        Toolbar.setCenteredDefault(false);
        Services.TrocService aa =new TrocService();

            aa.update(themes,u);
            Toolbar.setGlobalToolbar(true);
        });
        
       
       
        
  
        // We remove the extra space for low resolution devices so things fit better
     
        
        Container by = BoxLayout.encloseY(
                BorderLayout.center(produit1ref).
                        add(BorderLayout.WEST, produit1refIcon),
                BorderLayout.center(produit2ref).
                        add(BorderLayout.WEST, produit2refIcon),
                BorderLayout.center(Nom1Icon).
                        add(BorderLayout.WEST, Nom1),
                BorderLayout.center(Nom2Icon).
                        add(BorderLayout.WEST, Nom2),
                BorderLayout.center(numtel1Icon).
                        add(BorderLayout.WEST, numtel1),
                BorderLayout.center(numtel2Icon).
                        add(BorderLayout.WEST, numtel2),
                BorderLayout.center(ShippingAdress1Icon).
                        add(BorderLayout.WEST, ShippingAdress1),
                BorderLayout.center(ShippingAdress2Icon).
                        add(BorderLayout.WEST, ShippingAdress2),
                BorderLayout.center(DescriptionIcon).
                        add(BorderLayout.WEST, Description),
                
                registerButton  ,retour              
        );
        add(BorderLayout.CENTER, by);
        
        // for low res and landscape devices
        by.setScrollableY(true);
        by.setScrollVisible(false);
   
    }
}
