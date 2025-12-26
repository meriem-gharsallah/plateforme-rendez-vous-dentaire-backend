package com.enit.backoffice.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "Rendezvous")
public class Rendezvous {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idRv")
    private int idRv;

    @Column(name = "idP", nullable = false)
    private int idP;

    
    @Column(name = "idD", nullable = false)
    private int idD;

    
    @Column(name = "serviceId", nullable = false)
    private int serviceId;

    @Column(name = "dateRv", nullable = false)
    private LocalDate dateRv;

    @Column(name = "heureRv", nullable = false)
    private LocalTime heureRv;

    @Column(name = "statutRv", nullable = false, length = 100)
    private String statutRv;

    @Column(name = "descriptionRv", columnDefinition = "TEXT")
    private String descriptionRv;

    // Constructeurs
    public Rendezvous() { }

    public Rendezvous(int idP, int idD, int serviceId, LocalDate dateRv, LocalTime heureRv, String statutRv, String descriptionRv) {
        this.idP = idP;
        this.idD = idD;
        this.serviceId= serviceId;
        this.dateRv = dateRv;
        this.heureRv = heureRv;
        this.statutRv = statutRv;
        this.descriptionRv = descriptionRv;
    }

    // Getters & Setters
    public int getIdRv() { return idRv; }
    public void setIdRv(int idRv) { this.idRv = idRv; }

    public int getIdP() { return idP; }
    public void setIdP(int idP) { this.idP = idP; }

    public int getIdD() { return idD; }
    public void setIdD(int idD) { this.idD = idD; }

    public int getIdservice() { return serviceId; }
    public void setIdservice(int serviceId) { this.serviceId = serviceId; }

    public LocalDate getDateRv() { return dateRv; }
    public void setDateRv(LocalDate dateRv) { this.dateRv = dateRv; }

    public LocalTime getHeureRv() { return heureRv; }
    public void setHeureRv(LocalTime heureRv) { this.heureRv = heureRv; }

    public String getStatutRv() { return statutRv; }
    public void setStatutRv(String statutRv) { this.statutRv = statutRv; }

    public String getDescriptionRv() { return descriptionRv; }
    public void setDescriptionRv(String descriptionRv) { this.descriptionRv = descriptionRv; }

    @Override
    public String toString() {
        return "Rendezvous{" +
                "idRv=" + idRv +
                ", idP=" + idP +
                ", dentiste=" + dentiste +
                ", serviceMedical=" + serviceMedical +
                ", dateRv=" + dateRv +
                ", heureRv=" + heureRv +
                ", statutRv='" + statutRv + '\'' +
                ", descriptionRv='" + descriptionRv + '\'' +
                '}';
    }
}
