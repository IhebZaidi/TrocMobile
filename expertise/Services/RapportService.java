/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Services;

import Entities.Expertise;
import Entities.Rapport;
import com.codename1.components.ToastBar;
import com.codename1.io.CharArrayReader;
import com.codename1.io.ConnectionRequest;
import com.codename1.io.JSONParser;
import com.codename1.io.NetworkEvent;
import com.codename1.io.NetworkManager;
import com.codename1.ui.events.ActionListener;
import com.codename1.ui.util.Resources;
import com.mycompany.myapp.RapportForm;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;



public class RapportService {
    
    public static Rapport currentsponsor=new Rapport();
     public ArrayList<Rapport> getAllUsers() {
        ArrayList<Rapport> listTasks = new ArrayList<>();
        ConnectionRequest con = new ConnectionRequest();
        con.setUrl("http://127.0.0.1:8000/displayrapportJson");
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
                        Rapport r = new Rapport();
                        /*if (obj.get("image")!=null)*/
                        r.setTitre_rapport(obj.get("titre_rapport").toString());
                        r.setDescription_produit(obj.get("description_rapport").toString());
                        r.setDate_rapport(obj.get("date_rapport").toString());
                        r.setImage(obj.get("image").toString());
                        r.setId_expertise((int)((double) obj.get("id_expertise")));;
                        r.setEtat_rapport(obj.get("etat_rapport").toString());
                        
                        
                        
                        
                        
                     //   user.setId((int)((double) obj.get("id")));
                     //   user.setRole(obj.get("role").toString());
                       
                        
                        /*if (obj.get("confirmationToken")!=null)*/
                      
                        
                        
                        
                        listTasks.add(r);
                    }
                } catch (IOException ex) {
                }

            }
        });
        NetworkManager.getInstance().addToQueueAndWait(con);
        return listTasks;
    }
    
 
       
     /***************************************************************************/
     public void register(Resources res,Rapport r){
       
                 
                ConnectionRequest c = new ConnectionRequest();
                 String url =  "http://127.0.0.1:8000/add_rapport?titre_rarpport="+r.getTitre_rapport()+
               "&description_produit="+r.getDescription_produit()+
               "&date_rapport="+r.getDate_rapport()+
                "&image="+r.getImage()+
                  "&etat_rapport="+r.getEtat_rapport();
            c.setUrl(url);
           
            
            
            c.setPost(true);
             c.addArgument("encoding", "json");
            c.setContentType("application/json");
            c.addResponseListener(resp -> {
                JSONParser jsonp = new JSONParser();
                
                try {
                    Map<String, Object> tasks = jsonp.parseJSON(new CharArrayReader(new String(c.getResponseData()).toCharArray()));
                    System.out.println("tasks :"+tasks);
                        try{
                           
                          
                        
                        
                        currentsponsor.setReference((int)((double) tasks.get("id")));
                         
                         
                        
                        
                         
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
            NetworkManager.getInstance().addToQueueAndWait(c);
            new  RapportForm(res).show();
             
         
     }
    
     public void update(Resources res ,Rapport r){
          
            System.out.println(r.getReference());
                 
                ConnectionRequest c = new ConnectionRequest();
                 String url =  "http://127.0.0.1:8000/updaterapport?id="+r.getReference()+
                 "&titre_rapport="+r.getTitre_rapport()+
               "&description_produit="+r.getDescription_produit()+
               "&date_rapport="+r.getDate_rapport()+
                "&image="+r.getImage()+
                  "&etat_rapport="+r.getEtat_rapport();
            c.setUrl(url);
           
            
            c.setPost(true);
             c.addArgument("encoding", "json");
            c.setContentType("application/json");
            NetworkManager.getInstance().addToQueueAndWait(c);
            c.addResponseListener(resp -> {
           new RapportForm(res).show();
            });
            ToastBar.Status status = ToastBar.getInstance().createStatus();
            status.setShowProgressIndicator(true);
            status.setMessage("progress.... ");
            status.show();
         new RapportForm(res).show();

             
             
            }
                  
 
    
    
     }

