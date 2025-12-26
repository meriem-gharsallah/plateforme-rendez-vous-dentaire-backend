package com.enit.backoffice.business.impl;

import java.util.List;

import com.enit.backoffice.business.IServiceMedicalDAO;
import com.enit.backoffice.entity.serviceMedical;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

@Stateless
public class ServiceMedicalDAOImpl implements IServiceMedicalDAO {

    @PersistenceContext(unitName = "serviceUnit")
    private EntityManager em;

    @Override
    public void addServiceMedical(serviceMedical sm) {
        em.persist(sm);
    }

    @Override
    public serviceMedical updateServiceMedical(serviceMedical sm) {
        return em.merge(sm);
    }

    @Override
    public void deleteServiceMedical(int numSM) {
        serviceMedical sm = em.find(serviceMedical.class, numSM);
        if (sm != null) {
            em.remove(sm);
        }
    }

    @Override
    public serviceMedical findServiceMedicalById(int numSM) {
        return em.find(serviceMedical.class, numSM);
    }

    @Override
    public List<serviceMedical> findAllServiceMedical() {
        TypedQuery<serviceMedical> query =
                em.createQuery("SELECT s FROM serviceMedical s", serviceMedical.class);
        return query.getResultList();
    }

    @Override
    public List<serviceMedical> findServiceMedicalByType(String typeSM) {
        TypedQuery<serviceMedical> query =
                em.createQuery(
                        "SELECT s FROM serviceMedical s WHERE s.typeSM = :type",
                        serviceMedical.class);
        query.setParameter("type", typeSM);
        return query.getResultList();
    }
}
