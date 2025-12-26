package com.enit.backoffice.entity;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "Dentiste")
public class Dentiste implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idD")
    private Long idD;

    @Column(name = "nomD", nullable = false, length = 100)
    private String nomD;

    @Column(name = "prenomD", nullable = false, length = 100)
    private String prenomD;

    @Column(name = "emailD", nullable = false, unique = true, length = 100)
    private String emailD;

    @Column(name = "mdpD", length = 10)
    private String mdpD;

    @Column(name = "specialiteD", length = 100)
    private String specialiteD;

    @Enumerated(EnumType.STRING)
    @Column(name = "sexeD", length = 1, nullable=true)
    private Sexe sexeD;

    @Column(name = "telD", length = 8)
    private String telD;  // Changé en String pour préserver les 0 initiaux

    @Column(name = "photoD", length = 100)
    private String photoD;

    // Constructeurs
    public Dentiste() {
    }

    public Dentiste(String nomD, String prenomD, String emailD, String mdpD, 
                   String specialiteD, Sexe sexeD, String telD, String photoD) {
        this.nomD = nomD;
        this.prenomD = prenomD;
        this.emailD = emailD;
        this.mdpD = mdpD;
        this.specialiteD = specialiteD;
        this.sexeD = sexeD;
        this.telD = telD;
        this.photoD = photoD;
    }

    // Getters et Setters
    public Long getIdD() {
        return idD;
    }

    public void setIdD(Long idD) {
        this.idD = idD;
    }

    public String getNomD() {
        return nomD;
    }

    public void setNomD(String nomD) {
        this.nomD = nomD;
    }

    public String getPrenomD() {
        return prenomD;
    }

    public void setPrenomD(String prenomD) {
        this.prenomD = prenomD;
    }

    public String getEmailD() {
        return emailD;
    }

    public void setEmailD(String emailD) {
        this.emailD = emailD;
    }

    public String getMdpD() {
        return mdpD;
    }

    public void setMdpD(String mdpD) {
        this.mdpD = mdpD;
    }

    public String getSpecialiteD() {
        return specialiteD;
    }

    public void setSpecialiteD(String specialiteD) {
        this.specialiteD = specialiteD;
    }

    public Sexe getSexeD() {
        return sexeD;
    }

    public void setSexeD(Sexe sexeD) {
        this.sexeD = sexeD;
    }

    public String getTelD() {
        return telD;
    }

    public void setTelD(String telD) {
        this.telD = telD;
    }

    public String getPhotoD() {
        return photoD;
    }

    public void setPhotoD(String photoD) {
        this.photoD = photoD;
    }

    // Enum pour le sexe
    public enum Sexe {
        M, F
    }

    // Méthode utilitaire pour afficher le nom complet
    public String getNomComplet() {
        return prenomD + " " + nomD;
    }

    @Override
    public String toString() {
        return "Dentiste{" +
                "idD=" + idD +
                ", nomD='" + nomD + '\'' +
                ", prenomD='" + prenomD + '\'' +
                ", emailD='" + emailD + '\'' +
                ", specialiteD='" + specialiteD + '\'' +
                ", sexeD=" + sexeD +
                ", telD='" + telD + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dentiste dentiste = (Dentiste) o;
        return idD != null && idD.equals(dentiste.idD);
    }

    @Override
    public int hashCode() {
        return idD != null ? idD.hashCode() : 0;
    }
}