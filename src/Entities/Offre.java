/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Entities;

import java.util.Date;
/*import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;*/
import com.codename1.l10n.*;
import java.io.*;
import com.codename1.l10n.SimpleDateFormat;
import java.util.*;

/**
 *
 * @author Root
 */
public class Offre {
    private int id ; 
    private String titre ; 
    private String type ; 
    private String description; 
    private String date;
    //private File imageFile = null;
    private String imageFilename = null;
    private String nomCategorie;
    //private Categorie categorie; 
    private int id_user; 
//  private User user;
    public Offre(){
        //categorie.setNom(type);
        
    }


    /*public Offre(int id, String titre, String type, String description, String date, Categorie categorie, int id_user) {
    this.id = id;
    this.titre = titre;
    this.type = type;
    this.description = description;
    this.date = date;
    this.categorie = categorie;
    this.id_user = id_user;
}
*/
public Offre(String titre, String type, String description,String date, String imageFilename , String nomCategorie, int id_user) {
    this.titre = titre;
    this.type = type;
    this.description = description;
    this.date = date;
    this.imageFilename=imageFilename;
    this.nomCategorie = nomCategorie;
    this.id_user = id_user;
}


    public int getId() {
        return id;
    }


    public void setId(int id) {
        this.id = id;
    }


    public String getTitre() {
        return titre;
    }


    public void setTitre(String titre) {
        this.titre = titre;
    }


    public String getType() {
        return type;
    }


    public void setType(String type) {
        this.type = type;
    }


    public String getDescription() {
        return description;
    }


    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    
    public String getNomCategorie() {
        return nomCategorie;
    }

    /* public Categorie getCategorie() {
    return categorie;
    }
    public void setCategorie(Categorie categorie) {
    this.categorie = categorie;
    }
     */
    public void setNomCategorie(String nomCategorie) {
        this.nomCategorie = nomCategorie;
    }

    public int getId_user() {
        return id_user;
    }

    /* public User getUser() {
    return user;
    }
    public void setUser(User user) {
    this.user = user;
    }*/
    public void setId_user(int id_user) {
        this.id_user = id_user;
    }

    /*  public void setImageFile(File imageFile) {
    this.imageFile = imageFile;
    }
    public File getImageFile() {
    return imageFile;
    }*/
    public void setImageFilename(String imageFilename) {
        this.imageFilename = imageFilename;
    }

    public String getImageFilename() {
        return imageFilename;
    }

/*public void uploadImage() {
    if (imageFile == null) {
        return;
    }

    String originalFilename = imageFile.getName();

    try {
        Path destination = getUploadsRootDir().resolve(originalFilename);
        Files.copy(imageFile.toPath(), destination, StandardCopyOption.REPLACE_EXISTING);
    } catch (IOException e) {
        e.printStackTrace();
    }

    setImageFilename(originalFilename);
    setImageFile(null);
}

  private String generateUniqueFilename(String extension) {
    return UUID.randomUUID().toString() + "." + extension;
}

    private String getFileExtension(File file) {
        String fileName = file.getName();
        int dotIndex = fileName.lastIndexOf(".");
        if (dotIndex > 0 && dotIndex < fileName.length() - 1) {
            return fileName.substring(dotIndex + 1);
        }
        return "";
    }

    private Path getUploadsRootDir() {
        
    return Paths.get("E:\\aa\\pi\\web\\trocit\\public\\uploads");
    }
*/

    @Override
    public String toString() {
        return "Offre{" + "titre=" + titre + ", type=" + type + ", description=" + description + ", date=" + date + ", imageFilename=" + imageFilename + ", nomCategorie=" + nomCategorie + ", id_user=" + id_user + '}';
    }
   

    

    








  
    
    
}
  
    
    


