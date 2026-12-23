/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Services;

import com.codename1.io.CharArrayReader;
import com.codename1.io.ConnectionRequest;
import com.codename1.io.JSONParser;
import com.codename1.io.NetworkEvent;
import com.codename1.io.NetworkManager;
import com.codename1.ui.events.ActionListener;
import Entities.Offre;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import Entities.Categorie;
import static Services.CategorieService.currentPublicite;
import com.codename1.components.ToastBar;
import com.codename1.ui.util.Resources;
import com.mycompany.myapp.CategorieForm;
import com.mycompany.myapp.OffreForm;
import com.mycompany.myapp.OffreSearchForm;
import java.util.Calendar;
/**
 *
 * @author Root
 */
public class OffreService {
    
        public static OffreService instance = null ;
    public int iduser=41;
    public static boolean resultOk = true;

    //initilisation connection request 
    private ConnectionRequest req;
    
    
    public static OffreService getInstance() {
        if(instance == null )
            instance = new OffreService();
        return instance ;
    }
    
    
    
    public OffreService() {
        req = new ConnectionRequest();
        
    }

    public static Offre currentsponsor=new Offre();
     public ArrayList<Offre> AfficherOffre() {
        ArrayList<Offre> listTasks = new ArrayList<>();
        ConnectionRequest con = new ConnectionRequest();
        con.setUrl("http://127.0.0.1:8000/trocitmobile/showoffres");
        con.addResponseListener(new ActionListener<NetworkEvent>() {
            @Override
            public void actionPerformed(NetworkEvent evt) {
                //listTasks = getListTask(new String(con.getResponseData()));
                JSONParser jsonp = new JSONParser();
                
                try {
                    Map<String, Object> tasks = jsonp.parseJSON(new CharArrayReader(new String(con.getResponseData()).toCharArray()));
                    //System.out.println(tasks);
                    //System.out.println(tasks);
                    List<Map<String, Object>> list = (List<Map<String, Object>>) tasks.get("root");
                    System.out.println(list.toString());
                    System.out.println("list end here");
                    for (Map<String, Object> obj : list) {
                        Offre sponsor = new Offre();
                        /*if (obj.get("image")!=null)*/
                    /*    sponsor.setNom(obj.get("nom").toString());
                        sponsor.setAdresse(obj.get("adresse").toString());
                        sponsor.setEmail(obj.get("email").toString());
                        sponsor.setId(((int)(double) obj.get("id")));
                        sponsor.setNum_tel((((int)(double) obj.get("numTel"))));*/
                        sponsor.setTitre(obj.get("titre").toString());
                        sponsor.setType(obj.get("type").toString());
                        sponsor.setDescription(obj.get("description").toString());
                       
                         
                        //Date 
                        /*String DateConverter =  obj.get("date").toString().substring(obj.get("date").toString().indexOf("timestamp") + 10 , obj.get("date").toString().lastIndexOf("}"));
                        
                        Date currentTime = new Date(Double.valueOf(DateConverter).longValue() * 1000);*/
                        
                        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                        //String dateString = formatter.format(currentTime);
                       // Date currentDate = Calendar.getInstance().getTime();
                        String imageFilename = obj.get("imageFilename").toString();
                        String nomCategorie=obj.get("nomCategorie").toString(); 
                        sponsor.setImageFilename(imageFilename);
                        sponsor.setNomCategorie(nomCategorie);
                        
                        
                  
                     
                     //   user.setId((int)((double) obj.get("id")));
                     //   user.setRole(obj.get("role").toString());
                       
                        
                        /*if (obj.get("confirmationToken")!=null)*/
                      
                        
                        
                        
                        listTasks.add(sponsor);
                    }
                } catch (IOException ex) {
                }

            }
        });
        NetworkManager.getInstance().addToQueueAndWait(con);
        return listTasks;
    }
      public void register(Resources res,Offre o){
       
                 
                ConnectionRequest r = new ConnectionRequest();
                //http://127.0.0.1:8000/trocitmobile/newmobile/41?titre=Test&type=Bien&description=Offretest&date=2023-05-06&imageFilename=644b02052dc54.jpg&nomCategorie=Sport
                    System.out.println("date !!!! : "+o.getDate());
                 String url = "http://127.0.0.1:8000/trocitmobile/newmobile/41?titre="+o.getTitre()+"&type="+o.getType()+"&description="+o.getDescription()+"&date="+o.getDate()+"&imageFilename="+o.getImageFilename()+"&nomCategorie="+o.getNomCategorie();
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
                           
                          
                        
                        
                        currentPublicite.setNom((String) tasks.get("id"));
                         
                         
                        
                        
                         
                        }
                        catch(ArrayIndexOutOfBoundsException exs)
                        {
                            ToastBar.Status status = ToastBar.getInstance().createStatus();
                    status.setShowProgressIndicator(true);
                     
                    status.setMessage("no offre");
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
            status.setMessage("progress... ");
            status.show();
            NetworkManager.getInstance().addToQueueAndWait(r);
            new  CategorieForm(res).show();
             
         
     }
           public void update(Resources res ,Offre o){
          
     
                 //http://127.0.0.1:8000/trocitmobile/updatemobile/95?titre=Test&type=Bien&description=Offretest&date=2023-05-06&imageFilename=644b02052dc54.jpg&nomCategorie=Sport
                ConnectionRequest r = new ConnectionRequest();
                 String url =  "http://127.0.0.1:8000/trocitmobile/updatemobile/"+o.getId()+"?titre="+o.getTitre()+"&type="+o.getType()+"&description="+o.getDescription()+"&date="+o.getDate()+"&imageFilename="+o.getImageFilename()+"&nomCategorie="+o.getNomCategorie();
     
              
            r.setUrl(url);
           
            
            r.setPost(true);
             r.addArgument("encoding", "json");
            r.setContentType("application/json");
            NetworkManager.getInstance().addToQueueAndWait(r);
            r.addResponseListener(resp -> {
           new OffreForm(res).show();
            });
            ToastBar.Status status = ToastBar.getInstance().createStatus();
            status.setShowProgressIndicator(true);
            status.setMessage("progress.... ");
            status.show();
         new OffreForm(res).show();

             
             
            }
                 public void getallsearched(Resources res,String s) {
        ArrayList<Offre> listTasks = new ArrayList<>();
        ConnectionRequest con = new ConnectionRequest();
        con.setUrl("http://127.0.0.1:8000/trocitmobile/searchoffre/"+s);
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
                        Offre o = new Offre();
                        /*if (obj.get("image")!=null)*/
                        o.setTitre(obj.get("titre").toString());

                        
                        
                        
                     //   user.setId((int)((double) obj.get("id")));
                     //   user.setRole(obj.get("role").toString());
                       
                        
                        /*if (obj.get("confirmationToken")!=null)*/
                      
                        
                        
                        
                        listTasks.add(o);
                    }
                } catch (IOException ex) {
                }

            }
        });
        NetworkManager.getInstance().addToQueueAndWait(con);
       new  OffreSearchForm(res,s).show();
    }
    
    
}
