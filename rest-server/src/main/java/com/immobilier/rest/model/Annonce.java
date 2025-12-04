package com.immobilier.rest.model;
public class Annonce {
    public long id;
    public long bienId;
    public String description;
    public Annonce() {}
    public Annonce(long id, long bienId, String description){
        this.id=id; this.bienId=bienId; this.description=description;
    }
}
