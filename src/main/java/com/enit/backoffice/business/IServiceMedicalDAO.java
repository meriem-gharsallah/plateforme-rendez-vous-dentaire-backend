package com.enit.backoffice.business;

import java.util.List;
import com.enit.backoffice.entity.serviceMedical;

public interface IServiceMedicalDAO {

    // Ajouter un service médical
    void addServiceMedical(serviceMedical sm);

    // Modifier un service médical
    serviceMedical updateServiceMedical(serviceMedical sm);

    // Supprimer un service médical
    void deleteServiceMedical(int numSM);

    // Trouver par ID
    serviceMedical findServiceMedicalById(int numSM);

    // Lister tous les services
    List<serviceMedical> findAllServiceMedical();

    // Lister par type
    List<serviceMedical> findServiceMedicalByType(String typeSM);
}
