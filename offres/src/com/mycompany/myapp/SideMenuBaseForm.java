/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.myapp;

 

import Services.OffreService;
import com.codename1.ui.Container;
import com.codename1.ui.FontImage;
import com.codename1.ui.Form;
import com.codename1.ui.Image;
import com.codename1.ui.Label;
import com.codename1.ui.layouts.BorderLayout;
import com.codename1.ui.layouts.Layout;
import com.codename1.ui.util.Resources;



public abstract class SideMenuBaseForm extends Form {

    public SideMenuBaseForm(String title, Layout contentPaneLayout) {
        super(title, contentPaneLayout);
    }

    public SideMenuBaseForm(String title) {
        super(title);
    }

    public SideMenuBaseForm() {
    }

    public SideMenuBaseForm(Layout contentPaneLayout) {
        super(contentPaneLayout);
    }
    
    public  void setupSideMenu(Resources res) {
        Image profilePic = res.getImage("aaaa.jpg");
        Image mask = res.getImage("round-mask.png");
        mask = mask.scaledHeight(mask.getHeight() / 4 * 3);
        profilePic = profilePic.fill(mask.getWidth(), mask.getHeight());
        Label profilePicLabel = new Label(OffreService.currentsponsor.getTitre(), profilePic, "SideMenuTitle");
        profilePicLabel.setMask(mask.createMask());

        Container sidemenuTop = BorderLayout.center(profilePicLabel);
        sidemenuTop.setUIID("SidemenuTop");
        
        getToolbar().addComponentToSideMenu(sidemenuTop);
        getToolbar().addMaterialCommandToSideMenu("Offre", FontImage.MATERIAL_ACCESS_TIME,  e -> new OffreForm(res).show());

        getToolbar().addMaterialCommandToSideMenu("Categorie", FontImage.MATERIAL_ACCESS_TIME,  e -> new CategorieForm(res).show());
          getToolbar().addMaterialCommandToSideMenu("Proposer une categorie", FontImage.MATERIAL_ACCESS_TIME,  e -> new AddCategorieForm(res).show());
        getToolbar().addMaterialCommandToSideMenu("ajouter offre", FontImage.MATERIAL_ACCESS_TIME,  e -> new AddOffreForm(res).show());


      
        
    }
    
    protected abstract void showOtherForm(Resources res);
}

