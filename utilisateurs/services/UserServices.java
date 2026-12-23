/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package services;
import com.codename1.io.CharArrayReader;
import com.codename1.io.ConnectionRequest;
import com.codename1.io.JSONParser;
import com.codename1.io.NetworkEvent;
import com.codename1.io.NetworkManager;
import com.codename1.ui.Dialog;
import com.codename1.ui.TextField;
import com.codename1.ui.events.ActionListener;
import com.codename1.ui.util.Resources;
import entities.User;
import gui.AjoutUserForm;
import gui.SessionManager;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import utils.Statics;
/**
 *
 * @author ncib
 */
public class UserServices {
    
    //singleton 
    public static UserServices instance = null ;
    
    public static boolean resultOk = true;
    String json;

    //initilisation connection request 
    private ConnectionRequest req;
    
    public static UserServices getInstance() {
        if(instance == null )
            instance = new UserServices();
        return instance ;
    }
    
    
    
    public UserServices() {
        req = new ConnectionRequest();
        
    }
    
     //ajout 
    public void ajoutUser(User user) {
        
        String url =Statics.BASE_URL + "/add_user?prenom=" + user.getPrenom()+ "&nom="+user.getNom()+ "&numero=" + user.getNumero() + "&email=" + user.getEmail()+"&adresse=" + user.getAdresse() + "&password=" + user.getPassword() + "&genre=" + user.getGenre() + "&role=" + user.getRole(); 
         
        req.setUrl(url);
        req.addResponseListener((e) -> {
            
            String str = new String(req.getResponseData());//Reponse json hethi lyrinaha fi navigateur 9bila
            System.out.println("data == "+str);
        });
        
        NetworkManager.getInstance().addToQueueAndWait(req);//execution ta3 request sinon yet3ada chy dima nal9awha
        
    }
    
    
     public boolean modifierUser(User user) {
        String url = Statics.BASE_URL +"/updateUser?id="+user.getId()+"prenom="+user.getPrenom()+"&nom="+user.getNom()+"&numero="+user.getNumero()+"&email="+user.getEmail()+"&adresse="+user.getAdresse()+"&password="+user.getPassword()+"&genre="+user.getGenre()+"&role="+user.getRole(); 
        req.setUrl(url);
        
        req.addResponseListener(new ActionListener<NetworkEvent>() {
            @Override
            public void actionPerformed(NetworkEvent evt) {
                resultOk = req.getResponseCode() == 200 ;  // Code response Http 200 ok
                req.removeResponseListener(this);
            }
        });
        
    NetworkManager.getInstance().addToQueueAndWait(req);//execution ta3 request sinon yet3ada chy dima nal9awha
    return resultOk;
        
    }
     
     
      public boolean modifierpwd(User user) {
        String url = Statics.BASE_URL +"/updatePassword?email="+user.getEmail()+"&password="+user.getPassword(); 
        req.setUrl(url);
        
        req.addResponseListener(new ActionListener<NetworkEvent>() {
            @Override
            public void actionPerformed(NetworkEvent evt) {
                resultOk = req.getResponseCode() == 200 ;  // Code response Http 200 ok
                req.removeResponseListener(this);
            }
        });
        
    NetworkManager.getInstance().addToQueueAndWait(req);//execution ta3 request sinon yet3ada chy dima nal9awha
    return resultOk;
        
    }
    
      //Delete 
    public boolean deleteUser(int id ) {
        String url = Statics.BASE_URL +"/deleteuser?id="+id;
        
        req.setUrl(url);
        
        req.addResponseListener(new ActionListener<NetworkEvent>() {
            @Override
            public void actionPerformed(NetworkEvent evt) {
                    
                    req.removeResponseCodeListener(this);
            }
        });
        
        NetworkManager.getInstance().addToQueueAndWait(req);
        return  resultOk;
    }
    
     //affichage
    
    public ArrayList<User>affichageUser() {
        ArrayList<User> result = new ArrayList<>();
        
        String url = Statics.BASE_URL+"/displayuserJson";
        req.setUrl(url);
        
        req.addResponseListener(new ActionListener<NetworkEvent>() {
            @Override
            public void actionPerformed(NetworkEvent evt) {
                JSONParser jsonp ;
                jsonp = new JSONParser();
                
                try {
                    Map<String,Object>mapReclamations = jsonp.parseJSON(new CharArrayReader(new String(req.getResponseData()).toCharArray()));
                    
                    List<Map<String,Object>> listOfMaps =  (List<Map<String,Object>>) mapReclamations.get("root");
                    
                    for(Map<String, Object> obj : listOfMaps) {
                        User re = new User();
                        
                        //dima id fi codename one float 5outhouha
                        float id = Float.parseFloat(obj.get("id").toString());
                        String nom = obj.get("nom").toString();
                        String prenom  = obj.get("prenom").toString();
                        float numero = Float.parseFloat(obj.get("numero").toString());
                        String password = obj.get("password").toString();
                        String email = obj.get("email").toString();
                        String adresse = obj.get("adresse").toString();
                        String role = obj.get("role").toString();
                        String genre = obj.get("genre").toString();
                        
                        re.setId((int)id);
                        re.setNom(nom);
                        re.setPrenom(prenom);
                        re.setNumero((int)numero);
                        re.setEmail(email);
                        re.setAdresse(adresse);
                        re.setPassword(password);
                        re.setGenre(genre);
                        re.setRole(role);

                        

                        
                        
                        //insert data into ArrayList result
                        result.add(re);
                       
                    
                    }
                    
                }catch(Exception ex) {
                    
                    ex.printStackTrace();
                }
            
            }
        });
        
      NetworkManager.getInstance().addToQueueAndWait(req);//execution ta3 request sinon yet3ada chy dima nal9awha

        return result;
        
        
    }
    
    
    
    
     public User DetailRecalamation( int id , User user) {
        
        String url = Statics.BASE_URL+"/user_getid__json?"+id;
        req.setUrl(url);
        
        String str  = new String(req.getResponseData());
        req.addResponseListener(((evt) -> {
        
            JSONParser jsonp = new JSONParser();
            try {
                
                Map<String,Object>obj = jsonp.parseJSON(new CharArrayReader(new String(str).toCharArray()));
                user.setPrenom(obj.get("prenom").toString());
                user.setNom(obj.get("nom").toString());
                user.setNumero(Integer.parseInt(obj.get("numero").toString()));
                user.setEmail(obj.get("email").toString());
                user.setAdresse(obj.get("adresse").toString());
                user.setPassword(obj.get("password").toString());
                user.setGenre(obj.get("genre").toString());
                user.setRole(obj.get("role").toString());
            }catch(IOException ex) {
                System.out.println("error related to sql :( "+ex.getMessage());
            }
            
            
            System.out.println("data === "+str);
            
            
            
        }));
        
              NetworkManager.getInstance().addToQueueAndWait(req);//execution ta3 request sinon yet3ada chy dima nal9awha

              return user;
        
        
    }
     
     
     public void signin(TextField email,TextField password, Resources rs ) {
        
        
        String url = Statics.BASE_URL+"/signin?email="+email.getText().toString()+"&password="+password.getText().toString();
        req = new ConnectionRequest(url, false); //false ya3ni url mazlt matba3thtich lel server
        req.setUrl(url);
        
        req.addResponseListener((e) ->{
            
            JSONParser j = new JSONParser();
            
            String json = new String(req.getResponseData()) + "";
            
            
            try {
            
            if(json.equals("failed")) {
                Dialog.show("Echec d'authentification","Username ou mot de passe éronné","OK",null);
            }
            else {
                System.out.println("data =="+json);
                
                Map<String,Object> user = j.parseJSON(new CharArrayReader(json.toCharArray()));
                
                
             
                //Session 
                float id = Float.parseFloat(user.get("id").toString());
                SessionManager.setId((int)id);//jibt id ta3 user ly3ml login w sajltha fi session ta3i
                
                SessionManager.setPassowrd(user.get("password").toString());
               
                SessionManager.setEmail(user.get("email").toString());
                
                //photo 
                
                
                
                
                if(user.size() >0 ) // l9a user
                   // new ListReclamationForm(rs).show();//yemchi lel list reclamation
                    new AjoutUserForm(rs).show();
                    
                    }
            
            }catch(Exception ex) {
                ex.printStackTrace();
            }
            
            
            
        });
    
         //ba3d execution ta3 requete ely heya url nestanaw response ta3 server.
        NetworkManager.getInstance().addToQueueAndWait(req);
    }
    
     
     
     public String getPasswordByEmail(String email, Resources rs ) {
        
        
        String url = Statics.BASE_URL+"/user/getPasswordByEmail?email="+email;
        req = new ConnectionRequest(url, false); 
        req.setUrl(url);
        
        req.addResponseListener((e) ->{
            
            JSONParser j = new JSONParser();
            
             json = new String(req.getResponseData()) + "";
            
            
            try {
            
          
                System.out.println("data =="+json);
                
                Map<String,Object> password = j.parseJSON(new CharArrayReader(json.toCharArray()));
                
                
            
            
            }catch(Exception ex) {
                ex.printStackTrace();
            }
            
            
            
        });
    
        
        NetworkManager.getInstance().addToQueueAndWait(req);
    return json;
    }
     
    
    
}
