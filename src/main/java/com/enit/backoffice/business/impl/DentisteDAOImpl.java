package com.enit.backoffice.business.impl;

import java.util.List;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import com.enit.backoffice.business.IDentisteDAO;
import com.enit.backoffice.entity.Dentiste;

@Stateless
public class DentisteDAOImpl implements IDentisteDAO {

    @PersistenceContext(unitName = "dentisteUnit")
    private EntityManager em;

    @Override
    public void addDentiste(Dentiste d) {
        em.persist(d);
    }

    @Override
    public Dentiste findDentisteById(Long id) {
        return em.find(Dentiste.class, id);
    }

    @Override
    public Dentiste findDentisteByEmail(String email) {
        TypedQuery<Dentiste> query = em.createQuery(
            "SELECT d FROM Dentiste d WHERE d.emailD = :email", 
            Dentiste.class
        );
        query.setParameter("email", email);
        List<Dentiste> result = query.getResultList();
        return result.isEmpty() ? null : result.get(0);
    }

    @Override
    public List<Dentiste> findAllDentistes() {
        TypedQuery<Dentiste> query = em.createQuery(
            "SELECT d FROM Dentiste d ORDER BY d.nomD, d.prenomD", 
            Dentiste.class
        );
        return query.getResultList();
    }

    @Override
    public Dentiste updateDentiste(Dentiste d) {
        return em.merge(d);
    }

    @Override
    public void deleteDentiste(Long id) {
        Dentiste d = em.find(Dentiste.class, id);
        if (d != null) {
            em.remove(d);
        }
    }

    @Override
    public List<Dentiste> findDentistesBySpecialite(String specialite) {
        TypedQuery<Dentiste> query = em.createQuery(
            "SELECT d FROM Dentiste d WHERE d.specialiteD LIKE :specialite ORDER BY d.nomD", 
            Dentiste.class
        );
        query.setParameter("specialite", "%" + specialite + "%");
        return query.getResultList();
    }

    @Override
    public List<Dentiste> findDentistesByNom(String nom) {
        TypedQuery<Dentiste> query = em.createQuery(
            "SELECT d FROM Dentiste d WHERE d.nomD LIKE :nom OR d.prenomD LIKE :nom ORDER BY d.nomD", 
            Dentiste.class
        );
        query.setParameter("nom", "%" + nom + "%");
        return query.getResultList();
    }

    @Override
    public boolean emailExists(String email) {
        TypedQuery<Long> query = em.createQuery(
            "SELECT COUNT(d) FROM Dentiste d WHERE d.emailD = :email", 
            Long.class
        );
        query.setParameter("email", email);
        return query.getSingleResult() > 0;
    }

    @Override
    public Long countDentistes() {
        TypedQuery<Long> query = em.createQuery(
            "SELECT COUNT(d) FROM Dentiste d", 
            Long.class
        );
        return query.getSingleResult();
    }
}