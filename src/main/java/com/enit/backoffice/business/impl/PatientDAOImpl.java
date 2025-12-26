package com.enit.backoffice.business.impl;

import java.util.List;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import com.enit.backoffice.business.IPatientDAO;
import com.enit.backoffice.entity.Patient;

@Stateless
public class PatientDAOImpl implements IPatientDAO {

    @PersistenceContext(unitName = "patientUnit")
    private EntityManager em;

    // 🔹 Ajouter un patient
    public void addPatient(Patient p) {
        em.persist(p);
    }

    // 🔹 Trouver un patient par ID
    public Patient findPatientById(Long id) {
        return em.find(Patient.class, id);
    }

    // 🔹 Trouver un patient par email
    public Patient findPatientByEmail(String email) {
        return em.createQuery(
                "SELECT p FROM Patient p WHERE p.emailP = :email",
                Patient.class)
                .setParameter("email", email)
                .getSingleResult();
    }

    // 🔹 Lister tous les patients
    public List<Patient> findAllPatients() {
        return em.createQuery(
                "SELECT p FROM Patient p",
                Patient.class)
                .getResultList();
    }

    // 🔹 Mettre à jour un patient
    public Patient updatePatient(Patient p) {
        return em.merge(p);
    }

    // 🔹 Supprimer un patient
    public void deletePatient(Long id) {
        Patient p = em.find(Patient.class, id);
        if (p != null) {
            em.remove(p);
        }
    }
}
