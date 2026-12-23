/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edu.esprit.gui;

import com.codename1.components.FloatingHint;
import com.codename1.ui.Button;
import com.codename1.ui.ComboBox;
import com.codename1.ui.Container;
import com.codename1.ui.Form;
import com.codename1.ui.Label;
import com.codename1.ui.TextField;
import com.codename1.ui.Toolbar;
import com.codename1.ui.layouts.BoxLayout;
import com.codename1.ui.util.Resources;
import edu.esprit.entities.Don;
import edu.esprit.services.ServiceDon;

/**
 *
 * @author Lenovo
 */
public class UpdateDonForm extends BaseForm {

    Form current;

    public UpdateDonForm(Resources res, Don r) {
        super("Newsfeed", BoxLayout.y()); //herigate men Newsfeed w l formulaire vertical

        Toolbar tb = new Toolbar(true);
        current = this;
        setToolbar(tb);
        getTitleArea().setUIID("Container");
        setTitle("Ajout Reclamation");
        getContentPane().setScrollVisible(false);

        super.addSideMenu(res);

        TextField produit = new TextField(r.getProduit(), "entrer produit!!");
        produit.setUIID("TextFieldBlack");

        TextField nom = new TextField(r.getNom(), "Indiquer le nom!!");
        nom.setUIID("TextFieldBlack");

        TextField jeton = new TextField(String.valueOf(r.getJeton()), "Nombre des jetons!!", 2, TextField.NUMERIC);
        jeton.setUIID("TextFieldBlack");

        TextField description = new TextField(r.getDesc(), "entrer description!!");
        description.setUIID("TextFieldBlack");

        Button btnModifier = new Button("Modifier");
        btnModifier.setUIID("Button");

        //Event onclick btnModifer
        btnModifier.addPointerPressedListener(l -> {

            r.setProduit(produit.getText().toString());
            r.setNom(nom.getText().toString());
            r.setDesc(description.getText().toString());
            r.setJeton(Integer.parseInt(jeton.getText()));

            if (ServiceDon.getInstance().modifierDon(r)) { // if true
                new ListDonForm(res).show();
            }
        });
        Button btnAnnuler = new Button("Annuler");
        btnAnnuler.addActionListener(e -> {
            new ListDonForm(res).show();
        });

        Label l2 = new Label("");

        Label l3 = new Label("");

        Label l4 = new Label("");

        Label l5 = new Label("");

        Label l1 = new Label();

        Container content = BoxLayout.encloseY(
                l1, l2,
                new FloatingHint(produit),
                createLineSeparator(),
                new FloatingHint(description),
                createLineSeparator(),
                new FloatingHint(nom),
                createLineSeparator(),
                new FloatingHint(jeton),
                createLineSeparator(),
                createLineSeparator(),//ligne de séparation
                btnModifier,
                btnAnnuler
        );

        add(content);
        show();

    }
}
