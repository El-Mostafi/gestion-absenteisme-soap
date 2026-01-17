package org.example.model;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.io.Serializable;

/**
 * Classe représentant un étudiant avec ses informations d'absentéisme
 * Conformément aux spécifications du TP3
 */
@XmlRootElement(name = "Student")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Student", propOrder = {
    "cne",
    "nom",
    "prenom",
    "niveau",
    "heuresAbsence",
    "tauxAbsence"
})
public class Student implements Serializable, Comparable<Student> {
    private static final long serialVersionUID = 1L;
    
    // Nombre total d'heures de cours (pour calculer le taux)
    private static final double TOTAL_HEURES_COURS = 100.0; // Configurable selon le semestre
    
    private String cne;              // Code National de l'Étudiant (identifiant unique)
    private String nom;              // Nom de l'étudiant
    private String prenom;           // Prénom de l'étudiant
    private String niveau;           // Niveau (L1, L2, L3, M1, M2...)
    private double heuresAbsence;    // Nombre d'heures d'absentéisme
    private double tauxAbsence;      // Taux d'absence en pourcentage (calculé)
    
    // Constructeurs
    public Student() {
    }
    
    public Student(String cne, String nom, String prenom, String niveau, double heuresAbsence) {
        this.cne = cne;
        this.nom = nom;
        this.prenom = prenom;
        this.niveau = niveau;
        this.heuresAbsence = heuresAbsence;
        this.tauxAbsence = calculerTauxAbsence();
    }
    
    // Getters et Setters
    public String getCne() {
        return cne;
    }
    
    public void setCne(String cne) {
        this.cne = cne;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public String getNiveau() {
        return niveau;
    }
    
    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }
    
    public double getHeuresAbsence() {
        return heuresAbsence;
    }
    
    public void setHeuresAbsence(double heuresAbsence) {
        this.heuresAbsence = heuresAbsence;
        this.tauxAbsence = calculerTauxAbsence();
    }
    
    public double getTauxAbsence() {
        return tauxAbsence;
    }
    
    public void setTauxAbsence(double tauxAbsence) {
        this.tauxAbsence = tauxAbsence;
    }
    
    /**
     * Calculer le taux d'absence en pourcentage
     * @return Le taux d'absence
     */
    private double calculerTauxAbsence() {
        if (TOTAL_HEURES_COURS == 0) return 0;
        return (heuresAbsence / TOTAL_HEURES_COURS) * 100.0;
    }
    
    /**
     * Méthode pour comparer les étudiants selon les critères du TP:
     * 1. Par nombre d'heures d'absentéisme (décroissant)
     * 2. En cas d'égalité, par ordre alphabétique des noms
     */
    @Override
    public int compareTo(Student other) {
        // D'abord comparer par heures d'absence (décroissant)
        int compareHeures = Double.compare(other.heuresAbsence, this.heuresAbsence);
        if (compareHeures != 0) {
            return compareHeures;
        }
        // En cas d'égalité, tri alphabétique par nom
        return this.nom.compareToIgnoreCase(other.nom);
    }
    
    @Override
    public String toString() {
        return "Student{" +
                "cne='" + cne + '\'' +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", niveau='" + niveau + '\'' +
                ", heuresAbsence=" + heuresAbsence +
                ", tauxAbsence=" + String.format("%.2f", tauxAbsence) + "%" +
                '}';
    }
}

