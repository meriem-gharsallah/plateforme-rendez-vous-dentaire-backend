package com.enit.backoffice.business;

import java.util.List;
import jakarta.ejb.Local;
import com.enit.backoffice.entity.Dentiste;

@Local
public interface IDentisteDAO {
    
    // CRUD basique
    void addDentiste(Dentiste d);
    Dentiste findDentisteById(Long id);
    Dentiste findDentisteByEmail(String email);
    List<Dentiste> findAllDentistes();
    Dentiste updateDentiste(Dentiste d);
    void deleteDentiste(Long id);
    
    // Méthodes spécifiques
    List<Dentiste> findDentistesBySpecialite(String specialite);
    List<Dentiste> findDentistesByNom(String nom);
    boolean emailExists(String email);
    Long countDentistes();
}