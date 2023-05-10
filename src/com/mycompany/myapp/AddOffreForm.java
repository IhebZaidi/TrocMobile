/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.myapp;

import Entities.Categorie;
import Entities.Offre;
import Services.CategorieService;
import Services.OffreService;
import com.codename1.components.ToastBar;
import com.codename1.ui.Button;
import com.codename1.ui.ButtonGroup;
import com.codename1.ui.ComboBox;
import com.codename1.ui.Component;
import static com.codename1.ui.Component.LEFT;
import static com.codename1.ui.Component.RIGHT;
import com.codename1.ui.Container;
import com.codename1.ui.FontImage;
import com.codename1.ui.Form;
import com.codename1.ui.Label;
import com.codename1.ui.List;
import com.codename1.ui.RadioButton;
import com.codename1.ui.TextField;
import com.codename1.ui.Toolbar;
import com.codename1.ui.layouts.BorderLayout;
import com.codename1.ui.layouts.BoxLayout;
import com.codename1.ui.layouts.FlowLayout;
import com.codename1.ui.layouts.GridLayout;
import com.codename1.ui.plaf.UIManager;
import com.codename1.ui.util.Resources;
import java.util.ArrayList;
import com.codename1.l10n.SimpleDateFormat;
import java.util.Date;


/**
 *
 * @author Root
 */
public class AddOffreForm extends Form {
        private Resources themes;

    public AddOffreForm(Resources theme) {
        super(new BorderLayout(BorderLayout.CENTER_BEHAVIOR_CENTER_ABSOLUTE));
        
       
        TextField titre = new TextField("", "Titre", 20, TextField.ANY) ;
         TextField description = new TextField("", "Description", 20, TextField.ANY) ;
         TextField image = new TextField("", "Image", 20, TextField.ANY) ;
      /*  TextField image = new TextField("", "adresse", 20, TextField.EMAILADDR) ;
        TextField email = new TextField("", "email", 20, TextField.ANY) ;
        TextField num_tel = new TextField("0", "num_tel", 20, TextField.ANY) ;*/
RadioButton bienRadioButton = new RadioButton("Bien");
    RadioButton serviceRadioButton = new RadioButton("Service");
    ButtonGroup radioButtonGroup = new ButtonGroup(bienRadioButton, serviceRadioButton);
    Label typeLabel = new Label("Type :");

    Container radioButtonContainer = new Container(new GridLayout(2, 2));
    radioButtonContainer.add(typeLabel);
    radioButtonContainer.add(bienRadioButton);
    radioButtonContainer.add(new Label());
    radioButtonContainer.add(serviceRadioButton);
        titre.getAllStyles().setMargin(LEFT, 0);
        description.getAllStyles().setMargin(LEFT, 0);
        image.getAllStyles().setMargin(LEFT, 0);
        /*email.getAllStyles().setMargin(LEFT, 0);
        num_tel.getAllStyles().setMargin(LEFT, 0);*/
       
        
        Label titreIcon = new Label("", "TextField");
        Label descriptionIcon = new Label("", "TextField");
         Label imageIcon = new Label("", "TextField");
       /* Label emailIcon = new Label("", "TextField");
        Label num_telIcon = new Label("", "TextField");*/
       
        titreIcon.getAllStyles().setMargin(RIGHT, 0);
        descriptionIcon.getAllStyles().setMargin(RIGHT, 0);
        typeLabel.getAllStyles().setMargin(RIGHT, 0);
        /*emailIcon.getAllStyles().setMargin(RIGHT, 0);
        num_telIcon.getAllStyles().setMargin(RIGHT, 0);*/
ComboBox<String> categorie = new ComboBox<>();
CategorieService cs = new CategorieService(); 
ArrayList<String> categoryNames =  cs.AfficherCategorieNoms();
for (int i = 0; i < categoryNames.size(); i++) {
    categorie.addItem(categoryNames.get(i));
}
Container categorieContainer = new Container(new BoxLayout(BoxLayout.X_AXIS));
categorieContainer.add(new Label("Catégorie :"));
categorieContainer.add(categorie);
//this.add(categorieContainer);
// add the ComboBox to the form

        FontImage.setMaterialIcon(titreIcon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(descriptionIcon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(typeLabel, FontImage.MATERIAL_PERSON_OUTLINE, 3);
       /* FontImage.setMaterialIcon(emailIcon, FontImage.MATERIAL_PERSON_OUTLINE, 3);
        FontImage.setMaterialIcon(num_telIcon, FontImage.MATERIAL_PERSON_OUTLINE, 3);*/
        
        Button registerButton = new Button("Ajouter Offre");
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
       
            OffreService service= new OffreService();
            Offre o = new Offre();
            o.setTitre(titre.getText());
            if (bienRadioButton.isSelected()) {
                o.setType("Bien");
            } else if (serviceRadioButton.isSelected()) {
                o.setType("Service");
            }           
            o.setDescription(description.getText());
            /*LocalDate currentDate = LocalDate.now();
            o.setDate(currentDate);*/ 
            
 Date currentDate = new Date();
SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
String formattedDate = dateFormat.format(currentDate);
o.setDate(formattedDate);
            
           String selectedCategory = (String) categorie.getModel().getItemAt(categorie.getSelectedIndex());
           o.setNomCategorie(selectedCategory);
           o.setImageFilename(image.getText());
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
           if (titre.getText().equals("")) {
               status.setShowProgressIndicator(true);
               status.setMessage("Saisir le titre");
               status.setExpires(2000);
               status.show();
           } else if (description.getText().equals("")) {
               status.setShowProgressIndicator(true);
               status.setMessage("Saisir la description");
               status.setExpires(2000);
               status.show();
           } 
           else if (!bienRadioButton.isSelected() && !serviceRadioButton.isSelected()) {
                status.setShowProgressIndicator(true);
                status.setMessage("Saisir le type ");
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
        Services.OffreService aa =new OffreService();
        System.out.println(aa.AfficherOffre());
                       service.register(themes, o);

           // service.register(themes, u);
            Toolbar.setGlobalToolbar(true);
       } });
        
       
       
        
  
        // We remove the extra space for low resolution devices so things fit better
     
        
        Container by = BoxLayout.encloseY(

                BorderLayout.center(titre).
                        add(BorderLayout.WEST, titreIcon),
                BorderLayout.center(description).
                        add(BorderLayout.WEST, descriptionIcon),
              radioButtonContainer,
              categorieContainer,
               BorderLayout.center(image).
                        add(BorderLayout.WEST, imageIcon),
            registerButton,
            retour            
        );
        add(BorderLayout.CENTER, by);
        
        // for low res and landscape devices
        by.setScrollableY(true);
        by.setScrollVisible(false);
    }
}
