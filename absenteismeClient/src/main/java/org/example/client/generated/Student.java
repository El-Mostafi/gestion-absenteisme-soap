package org.example.client.generated;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

/**
 * Classe Student générée pour le client
 * Conformément aux spécifications du TP3
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "student", propOrder = {
    "cne",
    "nom",
    "prenom",
    "niveau",
    "heuresAbsence",
    "tauxAbsence"
})
public class Student {

    protected String cne;
    protected String nom;
    protected String prenom;
    protected String niveau;
    protected double heuresAbsence;
    protected double tauxAbsence;

    public String getCne() {
        return cne;
    }

    public void setCne(String value) {
        this.cne = value;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String value) {
        this.nom = value;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String value) {
        this.prenom = value;
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String value) {
        this.niveau = value;
    }

    public double getHeuresAbsence() {
        return heuresAbsence;
    }

    public void setHeuresAbsence(double value) {
        this.heuresAbsence = value;
    }

    public double getTauxAbsence() {
        return tauxAbsence;
    }

    public void setTauxAbsence(double value) {
        this.tauxAbsence = value;
    }
}

