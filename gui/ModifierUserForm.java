/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import com.codename1.components.FloatingHint;
import com.codename1.ui.Button;
import com.codename1.ui.ComboBox;
import com.codename1.ui.Component;
import com.codename1.ui.Container;
import com.codename1.ui.Form;
import com.codename1.ui.Label;
import com.codename1.ui.TextField;
import com.codename1.ui.Toolbar;
import com.codename1.ui.layouts.BorderLayout;
import com.codename1.ui.layouts.BoxLayout;
import com.codename1.ui.util.Resources;
import entities.User;
import services.UserServices;

/**
 *
 * @author ncib
 */
public class ModifierUserForm extends BaseForm {
    
    Form current;
    public ModifierUserForm(Resources res , User r) {
         super("Newsfeed",BoxLayout.y()); //herigate men Newsfeed w l formulaire vertical
    
        Toolbar tb = new Toolbar(true);
        current = this ;
        setToolbar(tb);
        getTitleArea().setUIID("Container");
        setTitle("Ajout Reclamation");
        getContentPane().setScrollVisible(false);
        
        
        super.addSideMenu(res);
        
        TextField nom = new TextField("", "entrer nom");
        nom.setUIID("TextFieldBlack");
        addStringValue("Nom",nom);
        
        TextField prenom = new TextField("", "entrer prenom!!");
        prenom.setUIID("TextFieldBlack");
        addStringValue("Prenom",prenom);
        
        
        TextField email = new TextField("", "entrer email");
        email.setUIID("TextFieldBlack");
        addStringValue("Email",email);
        
        
         TextField numero = new TextField("", "entrer Numero!!");
        numero.setUIID("TextFieldBlack");
        addIntegerValue("Numero",numero);
        
        
        TextField password= new TextField("", "entrer password!!");
        password.setUIID("TextFieldBlack");
        addStringValue("Password",password);
        
        
        TextField adresse= new TextField("", "entrer adresse!!");
        adresse.setUIID("TextFieldBlack");
        addStringValue("Adresse",adresse);
        
        
        
        TextField role = new TextField("", "entrer Role!!");
        role.setUIID("TextFieldBlack");
        addStringValue("Role",role);
        
        TextField genre = new TextField("", "entrer Genre!!");
        genre.setUIID("TextFieldBlack");
        addStringValue("Genre",genre);
        
        Button btnModifier = new Button("Modifier");
        btnModifier.setUIID("Button");
       
       //Event onclick btnModifer
       
       btnModifier.addPointerPressedListener(l ->   { 
           
           r.setNom(nom.getText());
           r.setPrenom(prenom.getText());
           
           
          
      
       
       //appel fonction modfier reclamation men service
       
       if(UserServices.getInstance().modifierUser(r)) { // if true
           new ListUserForm(res).show();
       }
        });
       Button btnAnnuler = new Button("Annuler");
       btnAnnuler.addActionListener(e -> {
           new ListUserForm(res).show();
       });
       
       
       Label l2 = new Label("");
       
       Label l3 = new Label("");
       
       Label l4 = new Label("");
       
       Label l5 = new Label("");
       
        Label l1 = new Label();
        
        Container content = BoxLayout.encloseY(
                l1, l2, 
                new FloatingHint(nom),
                createLineSeparator(),
                new FloatingHint(prenom),
                createLineSeparator(),
               
                createLineSeparator(),//ligne de séparation
                btnModifier,
                btnAnnuler
                
               
        );
        
        add(content);
        show();
        
        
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
