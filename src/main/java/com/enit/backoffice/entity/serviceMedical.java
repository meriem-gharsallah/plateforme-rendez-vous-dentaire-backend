package com.enit.backoffice.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "ServiceMedical")
public class serviceMedical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "numSM")
    private int numSM;

    @Column(name = "nomSM", nullable = false, length = 100)
    private String nomSM;

    @Column(name = "typeSM", nullable = false, length = 100)
    private String typeSM;

    @Column(name = "descriptionSM")
    private String descriptionSM;

    @Column(name = "tarifSM", precision = 6, scale = 2)
    private BigDecimal tarifSM;

    // Constructeurs
    public serviceMedical() {
    }

    public serviceMedical(String nomSM, String typeSM, String descriptionSM, BigDecimal tarifSM) {
        this.nomSM = nomSM;
        this.typeSM = typeSM;
        this.descriptionSM = descriptionSM;
        this.tarifSM = tarifSM;
    }

    // Getters et Setters
    public int getNumSM() {
        return numSM;
    }

    public void setNumSM(int numSM) {
        this.numSM = numSM;
    }

    public String getNomSM() {
        return nomSM;
    }

    public void setNomSM(String nomSM) {
        this.nomSM = nomSM;
    }

    public String getTypeSM() {
        return typeSM;
    }

    public void setTypeSM(String typeSM) {
        this.typeSM = typeSM;
    }

    public String getDescriptionSM() {
        return descriptionSM;
    }

    public void setDescriptionSM(String descriptionSM) {
        this.descriptionSM = descriptionSM;
    }

    public BigDecimal getTarifSM() {
        return tarifSM;
    }

    public void setTarifSM(BigDecimal tarifSM) {
        this.tarifSM = tarifSM;
    }

    // Méthode toString
    @Override
    public String toString() {
        return "ServiceMedical{" +
                "numSM=" + numSM +
                ", nomSM='" + nomSM + '\'' +
                ", typeSM='" + typeSM + '\'' +
                ", descriptionSM='" + descriptionSM + '\'' +
                ", tarifSM=" + tarifSM +
                '}';
    }
}