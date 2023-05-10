/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Services;

import Entities.Livraison;
import com.codename1.components.ToastBar;
import com.codename1.io.CharArrayReader;
import com.codename1.io.ConnectionRequest;
import com.codename1.io.JSONParser;
import com.codename1.io.NetworkEvent;
import com.codename1.io.NetworkManager;
import com.codename1.ui.events.ActionListener;
import com.codename1.ui.util.Resources;
import com.mycompany.myapp.ClubsearchformForm;
import com.mycompany.myapp.LivraisonForm;
import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;



public class LivraisonService {
    public static Livraison currentLivraison=new Livraison();
     public ArrayList<Livraison> getAllLivraisons() {
        ArrayList<Livraison> listTasks = new ArrayList<>();
        ConnectionRequest con = new ConnectionRequest();
        con.setUrl("http://127.0.0.1:8000/LivraisonForm");
        con.addResponseListener(new ActionListener<NetworkEvent>() {
            @Override
            public void actionPerformed(NetworkEvent evt) {
                //listTasks = getListTask(new String(con.getResponseData()));
                JSONParser jsonp = new JSONParser();
                
                try {
                    Map<String, Object> taskss = jsonp.parseJSON(new CharArrayReader(new String(con.getResponseData()).toCharArray()));
                    System.out.println(taskss);
                    //System.out.println(tasks);
                    List<Map<String, Object>> list = (List<Map<String, Object>>) taskss.get("root");
                    System.out.println(list.toString());
                    System.out.println("list end here");
                    for (Map<String, Object> obj : list) {
                        Livraison l = new Livraison();
                        /*if (obj.get("image")!=null)*/
                        l.setIdLivreur(((int)(double) obj.get("idLivreur")));
                        l.setIdTroc(((int)(double) obj.get("idTroc")));
                        l.setDateDemande(Date.valueOf("dateDemande"));  
                        l.setDateLivraison(Date.valueOf("dateLivraison"));  
                        l.setEtatLivraison(obj.get("etatLivraison").toString());
                        

                        
                        
                     //   user.setId((int)((double) obj.get("id")));
                     //   user.setRole(obj.get("role").toString());
                       
                        
                        /*if (obj.get("confirmationToken")!=null)*/
                     
                        listTasks.add(l);
                    }
                } catch (IOException ex) {
                }

            }
        });
        NetworkManager.getInstance().addToQueueAndWait(con);
        return listTasks;
    }
     
    
     
      public void getAllLivraisons(Resources res,String s) {
        ArrayList<Livraison> listTasks = new ArrayList<>();
        ConnectionRequest con = new ConnectionRequest();
        con.setUrl("http://127.0.0.1:8000/searched?search="+s);
        con.addResponseListener(new ActionListener<NetworkEvent>() {
            @Override
            public void actionPerformed(NetworkEvent evt) {
                //listTasks = getListTask(new String(con.getResponseData()));
                JSONParser jsonp = new JSONParser();
                
                try {
                    Map<String, Object> taskss = jsonp.parseJSON(new CharArrayReader(new String(con.getResponseData()).toCharArray()));
                    System.out.println(taskss);
                    
                    System.out.println(taskss);
                    List<Map<String, Object>> list = (List<Map<String, Object>>) taskss.get("root");
                    System.out.println(list.toString());
                    System.out.println("list end here");
                    for (Map<String, Object> obj : list) {
                        Livraison l = new Livraison();
                        /*if (obj.get("image")!=null)*/
                        /*if (obj.get("image")!=null)*/
                        l.setIdLivreur(((int)(double) obj.get("idLivreur")));
                        l.setIdTroc(((int)(double) obj.get("idTroc")));
                        l.setDateDemande(Date.valueOf("dateDemande"));  
                        l.setDateLivraison(Date.valueOf("dateLivraison"));  
                        l.setEtatLivraison(obj.get("etatLivraison").toString());
                        
                        
                        
                      
                     //   user.setId((int)((double) obj.get("id")));
                     //   user.setRole(obj.get("role").toString());
                       
                        
                        /*if (obj.get("confirmationToken")!=null)*/
                      
                        
                        
                        
                        listTasks.add(l);
                    }
                } catch (IOException ex) {
                }

            }
        });
        NetworkManager.getInstance().addToQueueAndWait(con);
       new  ClubsearchformForm(res,s).show();
    }
    
 
       
     /***************************************************************************/
     public void addLivraison(Resources res,Livraison Livraison){
       
                 
                ConnectionRequest r = new ConnectionRequest();
                 String url =  "http://127.0.0.1:8000/ajoutlivraison?idTroc="+Livraison.getIdTroc()+"&idLivreur=7&dateDemande=23/08/2023&dateLivraison=23/08/2023&etatLivraison=EnAttente";
            r.setUrl(url);
           
            
            r.setPost(true);
             r.addArgument("encoding", "json");
            r.setContentType("application/json");
            r.addResponseListener(resp -> {
                JSONParser jsonp = new JSONParser();
                
                try {
                    Map<String, Object> tasks = jsonp.parseJSON(new CharArrayReader(new String(r.getResponseData()).toCharArray()));
                    System.out.println("tasks :"+tasks);
                        try{
                           
                          
                        
                        
                        Livraison.setIdLivraison((int)((double) tasks.get("idLivraison")));
                         
                         
                        
                        
                         
                        }
                        catch(ArrayIndexOutOfBoundsException exs)
                        {
                            ToastBar.Status status = ToastBar.getInstance().createStatus();
                    status.setShowProgressIndicator(true);
                     
                    status.setMessage("no user found");
                    status.setExpires(2000);
                    status.show();
                        return ;
                        }
                } catch (IOException | NumberFormatException | NullPointerException | ArrayIndexOutOfBoundsException ex) {
                    ToastBar.Status status = ToastBar.getInstance().createStatus();
                    status.setShowProgressIndicator(true);
                     
                    status.setMessage("no internet.... ");
                    status.setExpires(3000);
                     
                    
                }
            });
            ToastBar.Status status = ToastBar.getInstance().createStatus();
            status.setShowProgressIndicator(true);
            status.setMessage("progress.... ");
            status.show();
            NetworkManager.getInstance().addToQueueAndWait(r);
            new  LivraisonForm(res).show();
             
         
     }
    
     public void update(Resources res ,Livraison t){
          
                 
                ConnectionRequest r = new ConnectionRequest();
                String url =   "http://127.0.0.1:8000/updatet?id="+t.getIdTroc()+
                               "&produit1ref="+t.getIdLivraison()
                                                   ;            
                 r.setUrl(url);
           
            
            r.setPost(true);
             r.addArgument("encoding", "json");
            r.setContentType("application/json");
            NetworkManager.getInstance().addToQueueAndWait(r);
            r.addResponseListener(resp -> {
           new LivraisonForm(res).show();
            });
            ToastBar.Status status = ToastBar.getInstance().createStatus();
            status.setShowProgressIndicator(true);
            status.setMessage("progress.... ");
            status.show();
         new LivraisonForm(res).show();

             
             
            }
                  
 
    
    
     }

