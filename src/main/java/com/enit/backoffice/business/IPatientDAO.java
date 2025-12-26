package com.enit.backoffice.business;

import java.util.List;
import jakarta.ejb.Local;
import com.enit.backoffice.entity.Patient;

@Local
public interface IPatientDAO {
    
    // CRUD basique
    void addPatient(Patient p);
    Patient findPatientById(Long id);
    Patient findPatientByEmail(String email);
    List<Patient> findAllPatients();
    Patient updatePatient(Patient p);
    
    
}