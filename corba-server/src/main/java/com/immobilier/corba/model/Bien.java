package com.immobilier.corba.model;
import java.io.Serializable;

public class Bien implements Serializable {
    private long id;
    private String titre;
    private String description;
    private boolean disponible;

    public Bien() {}
    public Bien(long id, String titre, String description, boolean disponible) {
        this.id = id; this.titre = titre; this.description = description; this.disponible = disponible;
    }
    public long getId(){return id;}
    public void setId(long id){this.id=id;}
    public String getTitre(){return titre;}
    public void setTitre(String titre){this.titre=titre;}
    public String getDescription(){return description;}
    public void setDescription(String description){this.description=description;}
    public boolean isDisponible(){return disponible;}
    public void setDisponible(boolean disponible){this.disponible=disponible;}
}
