package com.enit.backoffice.business;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.enit.backoffice.entity.Rendezvous;

public interface IRendezvousDAO {
    
    // CRUD operations
    void addRendezvous(Rendezvous rendezvous);
    Rendezvous updateRendezvous(Rendezvous rendezvous);
    void deleteRendezvous(int idRv);
    Rendezvous findRendezvousById(int idRv);
    List<Rendezvous> findAllRendezvous();
    
    // Find operations
    List<Rendezvous> findRendezvousByPatientId(int idP);
    List<Rendezvous> findRendezvousByDocteurId(int idD);
    List<Rendezvous> findRendezvousByDate(LocalDate date);
    List<Rendezvous> findRendezvousByStatut(String statut);
    List<Rendezvous> findRendezvousByDateRange(LocalDate startDate, LocalDate endDate);
    List<Rendezvous> findRendezvousByPatientAndDocteur(int idP, int idD);
    List<Rendezvous> findRendezvousByDateAndStatut(LocalDate date, String statut);
    List<Rendezvous> findRendezvousByDateAndHeure(LocalDate date, LocalTime heure);
    
    // Complex queries
    int countRendezvousByPatient(int idP);
    int countRendezvousByDocteur(int idD);
    boolean existsRendezvousByPatientDateHeure(int idP, LocalDate date, LocalTime heure);
    boolean existsRendezvousByDocteurDateHeure(int idD, LocalDate date, LocalTime heure);
    
    // Update specific fields
    void updateRendezvousStatut(int id, String nouveauStatut);
    void updateRendezvousDateHeure(int id, LocalDate nouvelleDate, LocalTime nouvelleHeure);
    void updateRendezvousDescription(int id, String nouvelleDescription);
}