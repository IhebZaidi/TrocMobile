/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Services;

import Entities.Club;
import Entities.Troc;
import com.codename1.components.ToastBar;
import com.codename1.io.CharArrayReader;
import com.codename1.io.ConnectionRequest;
import com.codename1.io.JSONParser;
import com.codename1.io.NetworkEvent;
import com.codename1.io.NetworkManager;
import com.codename1.ui.events.ActionListener;
import com.codename1.ui.util.Resources;
import com.mycompany.myapp.ClubForm;
import com.mycompany.myapp.ClubsearchformForm;
import com.mycompany.myapp.TrocFrom;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;



public class TrocService {
    public static Troc currentTroc=new Troc();
     public ArrayList<Troc> getAllTrocs() {
        ArrayList<Troc> listTasks = new ArrayList<>();
        ConnectionRequest con = new ConnectionRequest();
        con.setUrl("http://127.0.0.1:8000/TrocForm");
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
                        Troc t = new Troc();
                        /*if (obj.get("image")!=null)*/
                        t.setProduit1ref(((int)(double) obj.get("produit1ref")));
                        t.setProduit1ref(((int)(double) obj.get("produit2ref")));
                        t.setNom1(obj.get("nom1").toString());
                        t.setNom2(obj.get("nom2").toString());
                        t.setNumtel1(((int)(double) obj.get("numtel1")));
                        t.setNumtel2(((int)(double) obj.get("numtel2")));
                        t.setShippingAdress1(obj.get("shippingAdress1").toString());
                        t.setShippingAdress2(obj.get("shippingAdress2").toString());
                        t.setDescription(obj.get("description").toString());
                        

                        
                        
                     //   user.setId((int)((double) obj.get("id")));
                     //   user.setRole(obj.get("role").toString());
                       
                        
                        /*if (obj.get("confirmationToken")!=null)*/
                     
                        listTasks.add(t);
                    }
                } catch (IOException ex) {
                }

            }
        });
        NetworkManager.getInstance().addToQueueAndWait(con);
        return listTasks;
    }
     
    
     
      public void getAlltrocs(Resources res,String s) {
        ArrayList<Troc> listTasks = new ArrayList<>();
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
                    //System.out.println(tasks);
                    List<Map<String, Object>> list = (List<Map<String, Object>>) taskss.get("root");
                    System.out.println(list.toString());
                    System.out.println("list end here");
                    for (Map<String, Object> obj : list) {
                        Troc t = new Troc();
                        /*if (obj.get("image")!=null)*/
                        t.setProduit1ref(((int)(double) obj.get("produit1ref")));
                        t.setProduit1ref(((int)(double) obj.get("produit2ref")));
                        t.setNom1(obj.get("nom1").toString());
                        t.setNom2(obj.get("nom2").toString());
                        t.setNumtel1(((int)(double) obj.get("numtel1")));
                        t.setNumtel2(((int)(double) obj.get("numtel2")));
                        t.setShippingAdress1(obj.get("shippingAdress1").toString());
                        t.setShippingAdress2(obj.get("shippingAdress2").toString());
                        t.setDescription(obj.get("description").toString());
                        
                        
                        
                        
                     //   user.setId((int)((double) obj.get("id")));
                     //   user.setRole(obj.get("role").toString());
                       
                        
                        /*if (obj.get("confirmationToken")!=null)*/
                      
                        
                        
                        
                        listTasks.add(t);
                    }
                } catch (IOException ex) {
                }

            }
        });
        NetworkManager.getInstance().addToQueueAndWait(con);
       new  ClubsearchformForm(res,s).show();
    }
    
 
       
     /***************************************************************************/
     public void addTroc(Resources res,Troc Troc){
       
                 
                ConnectionRequest r = new ConnectionRequest();
                 String url =  "http://127.0.0.1:8000/ajout?produit1ref="+Troc.getProduit1ref()+"&produit2ref="+Troc.getProduit2ref()+"&nom1="+Troc.getNom1()+"&nom2="+Troc.getNom2()+"&numtel1="+Troc.getNumtel1()+"&numtel2="+Troc.getNumtel2()+"&shippingAdress1="+Troc.getShippingAdress1()+"&shippingAdress2="+Troc.getShippingAdress2()+"&description="+Troc.getDescription();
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
                           
                          
                        
                        
                        Troc.setIdTroc((int)((double) tasks.get("idTroc")));
                         
                         
                        
                        
                         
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
            new  TrocFrom(res).show();
             
         
     }
    
     public void update(Resources res ,Troc t){
          
                 
                ConnectionRequest r = new ConnectionRequest();
                String url =   "http://127.0.0.1:8000/updatet?id="+t.getIdTroc()+
                               "&produit1ref="+t.getProduit1ref()+
                               "&produit2ref="+t.getProduit2ref()+
                               "&nom1="+t.getNom1()+
                               "&nom2="+t.getNom2()+
                               "&numtel1="+t.getNumtel1()+
                               "&numtel2="+t.getNumtel2()+
                               "&shippingAdress1="+t.getShippingAdress1()+
                               "&shippingAdress2="+t.getShippingAdress1()+
                               "&description="+t.getDescription()                     ;            
                 r.setUrl(url);
           
            
            r.setPost(true);
             r.addArgument("encoding", "json");
            r.setContentType("application/json");
            NetworkManager.getInstance().addToQueueAndWait(r);
            r.addResponseListener(resp -> {
           new TrocFrom(res).show();
            });
            ToastBar.Status status = ToastBar.getInstance().createStatus();
            status.setShowProgressIndicator(true);
            status.setMessage("progress.... ");
            status.show();
         new TrocFrom(res).show();

             
             
            }
                  
 
    
    
     }

