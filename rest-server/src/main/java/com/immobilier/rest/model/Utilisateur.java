package com.immobilier.rest.model;
public class Utilisateur {
    public long id;
    public String nom;
    public String role; // agent | acheteur
    public Utilisateur() {}
    public Utilisateur(long id, String nom, String role) { this.id=id; this.nom=nom; this.role=role;}
}
