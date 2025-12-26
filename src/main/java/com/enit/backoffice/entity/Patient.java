package com.enit.backoffice.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.json.bind.annotation.JsonbDateFormat;
import jakarta.persistence.*;

@Entity
@Table(name = "Patient")
public class Patient implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idP")
    private Long idP;

    @Column(name = "nomP", nullable = false, length = 100)
    private String nomP;

    @Column(name = "prenomP", nullable = false, length = 100)
    private String prenomP;

    @Column(name = "emailP", nullable = false, unique = true, length = 100)
    private String emailP;
 
    @JsonbDateFormat("yyyy-MM-dd")
    @Temporal(TemporalType.DATE)
    @Column(name = "dateNP")
    private Date dateNP;

    @Column(name = "photoP", length = 100)
    private String photoP;

    @Enumerated(EnumType.STRING)
    @Column(name = "groupSanguinP", length = 2)
    private GroupeSanguin groupSanguinP;

    @Enumerated(EnumType.STRING)
    @Column(name = "sexeP", length = 1)
    private Sexe sexeP;

    @Column(name = "mdpP", length = 10)
    private String mdpP;

    @Column(name = "recouvrementP", length = 100)
    private String recouvrementP;

    // Constructeurs
    public Patient() {
    	super();
    }

    public Patient(String nomP, String prenomP, String emailP, Date dateNP, String photoP, GroupeSanguin groupSanguinP, Sexe sexeP, String mdpP, String recouvrementP) {
        this.nomP = nomP;
        this.prenomP = prenomP;
        this.emailP = emailP;
        this.dateNP = dateNP;
        this.photoP = photoP;
        this.groupSanguinP = groupSanguinP;
        this.sexeP = sexeP;
        this.mdpP = mdpP;
        this.recouvrementP = recouvrementP;
    }

    // Getters et Setters
    public Long getIdP() {
        return idP;
    }

    public void setIdP(Long idP) {
        this.idP = idP;
    }

    public String getNomP() {
        return nomP;
    }

    public void setNomP(String nomP) {
        this.nomP = nomP;
    }

    public String getPrenomP() {
        return prenomP;
    }

    public void setPrenomP(String prenomP) {
        this.prenomP = prenomP;
    }

    public String getEmailP() {
        return emailP;
    }

    public void setEmailP(String emailP) {
        this.emailP = emailP;
    }

    public Date getDateNP() {
        return dateNP;
    }

    public void setDateNP(Date dateNP) {
        this.dateNP = dateNP;
    }

    public String getPhotoP() {
        return photoP;
    }

    public void setPhotoP(String bs) {
        this.photoP = bs;
    }

    public GroupeSanguin getGroupSanguinP() {
        return groupSanguinP;
    }

    public void setGroupSanguinP(GroupeSanguin groupSanguinP) {
        this.groupSanguinP = groupSanguinP;
    }

    public Sexe getSexeP() {
        return sexeP;
    }

    public void setSexeP(Sexe sexeP) {
        this.sexeP = sexeP;
    }

    public String getMdpP() {
        return mdpP;
    }

    public void setMdpP(String mdpP) {
        this.mdpP = mdpP;
    }

    public String getRecouvrementP() {
        return recouvrementP;
    }

    public void setRecouvrementP(String recouvrementP) {
        this.recouvrementP = recouvrementP;
    }

    // Enum pour le groupe sanguin
    public enum GroupeSanguin {
        A, B, O, AB
    }

    // Enum pour le sexe
    public enum Sexe {
        M, F
    }

    @Override
    public String toString() {
        return "Patient{" +
                "idP=" + idP +
                ", nomP='" + nomP + '\'' +
                ", prenomP='" + prenomP + '\'' +
                ", emailP='" + emailP + '\'' +
                ", dateNP=" + dateNP +
                ", photoP='" + photoP + '\'' +
                ", groupSanguinP=" + groupSanguinP +
                ", sexeP=" + sexeP +
                ", mdpP='" + mdpP + '\'' +
                ", recouvrementP='" + recouvrementP + '\'' +
                '}';
    }
}