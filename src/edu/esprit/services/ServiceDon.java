/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edu.esprit.services;

import com.codename1.io.CharArrayReader;
import com.codename1.io.ConnectionRequest;
import com.codename1.io.JSONParser;
import com.codename1.io.NetworkEvent;
import com.codename1.io.NetworkManager;
import com.codename1.io.rest.Rest;
import com.codename1.ui.events.ActionListener;
import edu.esprit.entities.Don;
import edu.esprit.utils.Statics;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 *
 * @author hamza
 */
public class ServiceDon {

    public static ServiceDon instance = null;

    public static boolean resultOk = true;

    //initilisation connection request 
    private ConnectionRequest req;

    public static ServiceDon getInstance() {
        if (instance == null) {
            instance = new ServiceDon();
        }
        return instance;
    }

    public ServiceDon() {
        req = new ConnectionRequest();
    }

    public void ajoutDon(Don d) {
        String url = Statics.BASE_URL + "/addDon?desc=" + d.getDesc()+ "&nom=" + d.getNom()
                +"&prod="+d.getProduit()+"&asso=1&jeton="+d.getJeton();
        req.setUrl(url);
        req.addResponseListener((e) -> {
            String str = new String(req.getResponseData());
            System.out.println("data == " + str);
        });
        NetworkManager.getInstance().addToQueueAndWait(req);
    }

    public ArrayList<Don> affichageDons() {
        ArrayList<Don> result = new ArrayList<>();
        String url = Statics.BASE_URL + "/all";
        req.setUrl(url);
        req.addResponseListener(new ActionListener<NetworkEvent>() {
            @Override
            public void actionPerformed(NetworkEvent evt) {
                JSONParser jsonp;
                jsonp = new JSONParser();
                try {
                    Map<String, Object> mapDonss = jsonp.parseJSON(new CharArrayReader(new String(req.getResponseData()).toCharArray()));

                    List<Map<String, Object>> listOfMaps = (List<Map<String, Object>>) mapDonss.get("root");

                    for (Map<String, Object> obj : listOfMaps) {
                        Don d = new Don();

                        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                        float id = Float.parseFloat(obj.get("idDon").toString());
                        float jeton = Float.parseFloat(obj.get("jeton").toString());
                        String produit = obj.get("produit").toString();
                        String image = obj.get("image").toString();
                        String nom = obj.get("nom").toString();
                        String description = obj.get("description").toString();
                        String DateConverter = obj.get("date").toString().substring(obj.get("date").toString().indexOf("timestamp") + 10, obj.get("date").toString().lastIndexOf("}"));
                        Date currentTime = new Date(Double.valueOf(DateConverter).longValue() * 1000);
                        String dateString = formatter.format(currentTime);

                        d.setIdDon((int) id);
                        d.setDate(dateString);
                        d.setDesc(description);
                        d.setJeton((int)jeton);
                        d.setProduit(produit);
                        d.setImage(image);
                        d.setNom(nom);
                        
                        result.add(d);
                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        NetworkManager.getInstance().addToQueueAndWait(req);
        return result;

    }
    
    public static boolean deleteDon(int id) {
        Rest.delete(Statics.BASE_URL + "/delDon/" + id).jsonContent().acceptJson().getAsJsonMap().getResponseData();
        return true;
    }

    //Update 
    public boolean modifierDon(Don d) {
        String url = Statics.BASE_URL + "/upDon/" + d.getIdDon()+ "?desc=" + d.getDesc()+ "&nom=" + d.getNom()
                +"&prod="+d.getProduit()+"&asso=1&jeton="+d.getJeton();
        req.setUrl(url);

        req.addResponseListener(new ActionListener<NetworkEvent>() {
            @Override
            public void actionPerformed(NetworkEvent evt) {
                resultOk = req.getResponseCode() == 200;
                req.removeResponseListener(this);
            }
        });
        NetworkManager.getInstance().addToQueueAndWait(req);
        return resultOk;
    }

}
