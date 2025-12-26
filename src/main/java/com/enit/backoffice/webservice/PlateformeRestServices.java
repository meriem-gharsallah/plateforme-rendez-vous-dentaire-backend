package com.enit.backoffice.webservice;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import com.enit.backoffice.business.IPatientDAO;
import com.enit.backoffice.business.IRendezvousDAO;
import com.enit.backoffice.business.IDentisteDAO;
import com.enit.backoffice.business.IServiceMedicalDAO;
import com.enit.backoffice.entity.Patient;
import com.enit.backoffice.entity.Dentiste;
import com.enit.backoffice.entity.serviceMedical;
import com.enit.backoffice.entity.Rendezvous;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.jws.WebParam;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Stateless
@Path("/plateformeREST")
public class PlateformeRestServices {
	@PersistenceContext(unitName = "rendezvousUnit")
    private EntityManager em;
    @EJB
    IPatientDAO patientDAO;

    @EJB
    IDentisteDAO dentisteDAO;
    @EJB
    IServiceMedicalDAO serviceMedicalDAO;
    @EJB
    IRendezvousDAO rendezvousDAO;
    @GET
    @Path("patient")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Patient> getAllPatientsWEB() {
        return patientDAO.findAllPatients();
    }

    @POST
    @Path("patientadd")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Patient addPatientWEB(Patient p) {
        patientDAO.addPatient(p);
        return p;
    }

    // ✅ ENDPOINT DENTISTE
    @POST
    @Path("dentisteadd")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Dentiste addDentisteWEB(Dentiste d) {
        dentisteDAO.addDentiste(d);
        return d;
    }
    @POST
    @Path("findAllDentistes")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public List<Dentiste> searchDentisteWEB() {
    	return dentisteDAO.findAllDentistes();
        
    }
    @GET
    @Path("findAllDentistes")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Dentiste> findAllDentistesWEB() {
        return dentisteDAO.findAllDentistes();
    }
    @GET
    @Path("findAllServiceMedical")
    @Produces(MediaType.APPLICATION_JSON)
    public List<serviceMedical> findAllServiceMedicalWEB() {
        return serviceMedicalDAO.findAllServiceMedical();
    }
    @GET
    @Path("creneauxDisponibles")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getCreneauxDisponibles(
            @QueryParam("dentisteId") Integer dentisteId,
            @QueryParam("date") String date) {  // plus de serviceId

        try {
            // Validation des paramètres
            if (dentisteId == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\":\"Dentiste requis\"}")
                        .build();
            }
            if (date == null || date.isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\":\"Date requise\"}")
                        .build();
            }

            // Parse de la date
            LocalDate localDate;
            try {
                localDate = LocalDate.parse(date);
            } catch (Exception e) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\":\"Format de date invalide. Utiliser yyyy-MM-dd\"}")
                        .build();
            }

            // Liste de tous les créneaux possibles
            List<LocalTime> tousLesCreneaux = List.of(
                LocalTime.of(9,0), LocalTime.of(9,30), LocalTime.of(10,0),
                LocalTime.of(10,30), LocalTime.of(11,0),
                LocalTime.of(14,0), LocalTime.of(14,30), LocalTime.of(15,0), LocalTime.of(15,30)
            );

            // Récupérer les rendez-vous déjà pris pour ce dentiste et date
            List<Rendezvous> rvPris = em.createQuery(
                "SELECT r FROM Rendezvous r " +
                "WHERE r.idD = :dentisteId " +
                "AND r.dateRv = :date",  // suppression du serviceId
                Rendezvous.class
            )
            .setParameter("dentisteId", dentisteId)
            .setParameter("date", localDate)
            .getResultList();

            System.out.println("Rendez-vous existants: " + rvPris.size());
            rvPris.forEach(r -> System.out.println("📌 Heure prise: " + r.getHeureRv()));

            // Extraire les heures déjà réservées
            List<LocalTime> creneauxPris = rvPris.stream()
                .map(Rendezvous::getHeureRv)
                .toList();

            // Filtrer les créneaux disponibles
            List<String> disponibles = tousLesCreneaux.stream()
                .filter(c -> !creneauxPris.contains(c))
                .map(LocalTime::toString)
                .toList();

            System.out.println("Créneaux disponibles: " + disponibles);

            return Response.ok(disponibles).build();

        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        }
    }








    



    
    @POST
    @Path("serviceadd")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public serviceMedical addServiceWEB(serviceMedical s) {
        serviceMedicalDAO.addServiceMedical(s);;
        return s;
    }
    @POST
    @Path("addRendezvous")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Rendezvous addRendezvousWEB(Rendezvous r) {
        rendezvousDAO.addRendezvous(r);
        return r;
    }

    @DELETE
    @Path("delete/{id}")
    public void findByIdAndDeleteWEB(@PathParam("id") long id) {
        patientDAO.findPatientById(id);
    }
}
