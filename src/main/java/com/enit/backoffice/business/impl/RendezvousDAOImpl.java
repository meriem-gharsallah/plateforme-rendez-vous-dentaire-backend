package com.enit.backoffice.business.impl;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.enit.backoffice.business.IRendezvousDAO;
import com.enit.backoffice.entity.Rendezvous;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@Stateless
public class RendezvousDAOImpl implements IRendezvousDAO {

    @PersistenceContext(unitName = "rendezvousUnit")
    private EntityManager em;

    @Override
    public void addRendezvous(Rendezvous rendezvous) {
        em.persist(rendezvous);
    }

    @Override
    public Rendezvous updateRendezvous(Rendezvous rendezvous) {
        return em.merge(rendezvous);
    }

    @Override
    public void deleteRendezvous(int idRv) {
        Rendezvous rendezvous = em.find(Rendezvous.class, idRv);
        if (rendezvous != null) {
            em.remove(rendezvous);
        }
    }

    @Override
    public Rendezvous findRendezvousById(int idRv) {
        return em.find(Rendezvous.class, idRv);
    }

    @Override
    public List<Rendezvous> findAllRendezvous() {
        TypedQuery<Rendezvous> query = em.createQuery(
            "SELECT r FROM Rendezvous r ORDER BY r.dateRv DESC, r.heureRv DESC", 
            Rendezvous.class
        );
        return query.getResultList();
    }

    @Override
    public List<Rendezvous> findRendezvousByPatientId(int idP) {
        TypedQuery<Rendezvous> query = em.createQuery(
            "SELECT r FROM Rendezvous r WHERE r.idP = :idP ORDER BY r.dateRv DESC, r.heureRv DESC", 
            Rendezvous.class
        );
        query.setParameter("idP", idP);
        return query.getResultList();
    }

    @Override
    public List<Rendezvous> findRendezvousByDocteurId(int idD) {
        TypedQuery<Rendezvous> query = em.createQuery(
            "SELECT r FROM Rendezvous r WHERE r.idD = :idD ORDER BY r.dateRv ASC, r.heureRv ASC", 
            Rendezvous.class
        );
        query.setParameter("idD", idD);
        return query.getResultList();
    }

    @Override
    public List<Rendezvous> findRendezvousByDate(LocalDate date) {
        TypedQuery<Rendezvous> query = em.createQuery(
            "SELECT r FROM Rendezvous r WHERE r.dateRv = :date ORDER BY r.heureRv ASC", 
            Rendezvous.class
        );
        query.setParameter("date", date);
        return query.getResultList();
    }

    @Override
    public List<Rendezvous> findRendezvousByStatut(String statut) {
        TypedQuery<Rendezvous> query = em.createQuery(
            "SELECT r FROM Rendezvous r WHERE r.statutRv = :statut ORDER BY r.dateRv DESC", 
            Rendezvous.class
        );
        query.setParameter("statut", statut);
        return query.getResultList();
    }

    @Override
    public List<Rendezvous> findRendezvousByDateRange(LocalDate startDate, LocalDate endDate) {
        TypedQuery<Rendezvous> query = em.createQuery(
            "SELECT r FROM Rendezvous r WHERE r.dateRv BETWEEN :startDate AND :endDate ORDER BY r.dateRv ASC, r.heureRv ASC", 
            Rendezvous.class
        );
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);
        return query.getResultList();
    }

    @Override
    public List<Rendezvous> findRendezvousByPatientAndDocteur(int idP, int idD) {
        TypedQuery<Rendezvous> query = em.createQuery(
            "SELECT r FROM Rendezvous r WHERE r.idP = :idP AND r.idD = :idD ORDER BY r.dateRv DESC", 
            Rendezvous.class
        );
        query.setParameter("idP", idP);
        query.setParameter("idD", idD);
        return query.getResultList();
    }

    @Override
    public List<Rendezvous> findRendezvousByDateAndStatut(LocalDate date, String statut) {
        TypedQuery<Rendezvous> query = em.createQuery(
            "SELECT r FROM Rendezvous r WHERE r.dateRv = :date AND r.statutRv = :statut ORDER BY r.heureRv ASC", 
            Rendezvous.class
        );
        query.setParameter("date", date);
        query.setParameter("statut", statut);
        return query.getResultList();
    }

    @Override
    public List<Rendezvous> findRendezvousByDateAndHeure(LocalDate date, LocalTime heure) {
        TypedQuery<Rendezvous> query = em.createQuery(
            "SELECT r FROM Rendezvous r WHERE r.dateRv = :date AND r.heureRv = :heure", 
            Rendezvous.class
        );
        query.setParameter("date", date);
        query.setParameter("heure", heure);
        return query.getResultList();
    }

    @Override
    public int countRendezvousByPatient(int idP) {
        Query query = em.createQuery(
            "SELECT COUNT(r) FROM Rendezvous r WHERE r.idP = :idP"
        );
        query.setParameter("idP", idP);
        Long count = (Long) query.getSingleResult();
        return count.intValue();
    }

    @Override
    public int countRendezvousByDocteur(int idD) {
        Query query = em.createQuery(
            "SELECT COUNT(r) FROM Rendezvous r WHERE r.idD = :idD"
        );
        query.setParameter("idD", idD);
        Long count = (Long) query.getSingleResult();
        return count.intValue();
    }

    @Override
    public boolean existsRendezvousByPatientDateHeure(int idP, LocalDate date, LocalTime heure) {
        Query query = em.createQuery(
            "SELECT COUNT(r) FROM Rendezvous r WHERE r.idP = :idP AND r.dateRv = :date AND r.heureRv = :heure"
        );
        query.setParameter("idP", idP);
        query.setParameter("date", date);
        query.setParameter("heure", heure);
        Long count = (Long) query.getSingleResult();
        return count > 0;
    }

    @Override
    public boolean existsRendezvousByDocteurDateHeure(int idD, LocalDate date, LocalTime heure) {
        Query query = em.createQuery(
            "SELECT COUNT(r) FROM Rendezvous r WHERE r.idD = :idD AND r.dateRv = :date AND r.heureRv = :heure"
        );
        query.setParameter("idD", idD);
        query.setParameter("date", date);
        query.setParameter("heure", heure);
        Long count = (Long) query.getSingleResult();
        return count > 0;
    }

    @Override
    public void updateRendezvousStatut(int id, String nouveauStatut) {
        Query query = em.createQuery(
            "UPDATE Rendezvous r SET r.statutRv = :statut WHERE r.idRv = :id"
        );
        query.setParameter("statut", nouveauStatut);
        query.setParameter("id", id);
        query.executeUpdate();
    }

    @Override
    public void updateRendezvousDateHeure(int id, LocalDate nouvelleDate, LocalTime nouvelleHeure) {
        Query query = em.createQuery(
            "UPDATE Rendezvous r SET r.dateRv = :date, r.heureRv = :heure WHERE r.idRv = :id"
        );
        query.setParameter("date", nouvelleDate);
        query.setParameter("heure", nouvelleHeure);
        query.setParameter("id", id);
        query.executeUpdate();
    }

    @Override
    public void updateRendezvousDescription(int id, String nouvelleDescription) {
        Query query = em.createQuery(
            "UPDATE Rendezvous r SET r.descriptionRv = :description WHERE r.idRv = :id"
        );
        query.setParameter("description", nouvelleDescription);
        query.setParameter("id", id);
        query.executeUpdate();
    }
}