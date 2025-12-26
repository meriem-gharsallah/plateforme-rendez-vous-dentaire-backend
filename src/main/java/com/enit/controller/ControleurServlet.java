package com.enit.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.enit.backoffice.entity.Patient;
import com.enit.backoffice.entity.Dentiste;
import com.enit.backoffice.business.IPatientDAO;
import com.enit.backoffice.business.IDentisteDAO;

@WebServlet(
	    name = "MainController",
	    urlPatterns = {"/patient", "/dentiste"}
	)
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024, // 1MB
    maxFileSize = 1024 * 1024 * 5,   // 5MB
    maxRequestSize = 1024 * 1024 * 10 // 10MB
)
public class ControleurServlet extends HttpServlet {

    @EJB 
    private IPatientDAO metierPatient;
    @EJB
    private IDentisteDAO metierDentiste;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String servletPath = request.getServletPath();

        if ("/patient".equals(servletPath)) {
            if ("ajouter".equals(action)) {
                ajouterPatient(request, response);
            }  else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Action non supportée en POST");
            }
        } 
        else if ("/dentiste".equals(servletPath)) {
            if ("ajouter".equals(action)) {
                ajouterDentiste(request, response);
            }  else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Action non supportée en POST");
            }
        }
    }

    private void ajouterPatient(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        try {
            // Récupération des données du formulaire
            String nomP = request.getParameter("nomP");
            String prenomP = request.getParameter("prenomP");
            String emailP = request.getParameter("emailP");
            String mdpP = request.getParameter("mdpP");
            String recouvrementP = request.getParameter("recouvrementP");
            String groupSanguinP = request.getParameter("groupSanguinP");
            String sexeP = request.getParameter("sexeP");
            String dateNP = request.getParameter("dateNP");

            // Création du patient
            Patient patient = new Patient();
            patient.setNomP(nomP);
            patient.setPrenomP(prenomP);
            patient.setEmailP(emailP);
            patient.setMdpP(mdpP);

            if (recouvrementP != null && !recouvrementP.isEmpty()) {
                patient.setRecouvrementP(recouvrementP);
            }

            if (groupSanguinP != null && !groupSanguinP.isEmpty()) {
                try {
                    patient.setGroupSanguinP(Patient.GroupeSanguin.valueOf(groupSanguinP));
                } catch (IllegalArgumentException e) {
                    patient.setGroupSanguinP(Patient.GroupeSanguin.O);
                }
            }

            if (sexeP != null && !sexeP.isEmpty()) {
                try {
                    patient.setSexeP(Patient.Sexe.valueOf(sexeP));
                } catch (IllegalArgumentException e) {
                    patient.setSexeP(Patient.Sexe.M);
                }
            }

            if (dateNP != null && !dateNP.isEmpty()) {
                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    patient.setDateNP(sdf.parse(dateNP));
                } catch (Exception e) {
                    // date reste null
                }
            }

            // Ajouter le patient via le DAO
            metierPatient.addPatient(patient);

            // Rediriger vers la liste
            response.sendRedirect(request.getContextPath() + "/patient?action=liste");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("message", "Erreur lors de l'ajout du patient: " + e.getMessage());
            request.setAttribute("messageType", "danger");
            // Forward vers le JSP avec P majuscule
            request.getRequestDispatcher("/Patient.jsp").forward(request, response);
        }
    }
    
    
    
    
    private void ajouterDentiste(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

    	try {
            // Récupération des données du formulaire
            String nomD = request.getParameter("nomD");
            String prenomD = request.getParameter("prenomD");
            String emailD = request.getParameter("emailD");
            String mdpD = request.getParameter("mdpD");
            String specialiteD = request.getParameter("specialiteD");
            String sexeD = request.getParameter("sexeD");
            String telD = request.getParameter("telD");
            String photoD = request.getParameter("photoD");

            // Création du dentiste
            Dentiste dentiste = new Dentiste();
            dentiste.setNomD(nomD);
            dentiste.setPrenomD(prenomD);
            dentiste.setEmailD(emailD);
            dentiste.setMdpD(mdpD);
            dentiste.setSpecialiteD(specialiteD);
            
            if (sexeD != null && !sexeD.isEmpty()) {
                try {
                    dentiste.setSexeD(Dentiste.Sexe.valueOf(sexeD));
                } catch (IllegalArgumentException e) {
                    dentiste.setSexeD(Dentiste.Sexe.M);
                }
            }
            
            dentiste.setTelD(telD);
            dentiste.setPhotoD(photoD);

            // Ajouter le dentiste via le DAO
            metierDentiste.addDentiste(dentiste);

            // Message de succès
            request.getSession().setAttribute("message", "Dentiste ajouté avec succès !");
            request.getSession().setAttribute("messageType", "success");
            
            // Rediriger vers la liste
            response.sendRedirect(request.getContextPath() + "/dentiste?action=liste");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("message", "Erreur lors de l'ajout du dentiste: " + e.getMessage());
            request.setAttribute("messageType", "danger");
            request.getRequestDispatcher("/Dentiste.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null || "liste".equals(action)) {
            // Afficher la liste des patients
            List<Patient> listePatients = metierPatient.findAllPatients();
            request.setAttribute("listePatients", listePatients);
            request.getRequestDispatcher("/listePatients.jsp").forward(request, response);

        } else if ("formAjout".equals(action)) {
            // Afficher le formulaire d'ajout avec P majuscule
            request.getRequestDispatcher("/Patient.jsp").forward(request, response);

        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Action non supportée en GET");
        }
    }
    
    
    private void handleDentisteActions(HttpServletRequest request, HttpServletResponse response, String action) 
            throws ServletException, IOException {
        
        if (action == null || "liste".equals(action)) {
            // Afficher la liste des dentistes
            List<Dentiste> listeDentistes = metierDentiste.findAllDentistes();
            request.setAttribute("listeDentistes", listeDentistes);
            request.getRequestDispatcher("/listeDentistes.jsp").forward(request, response);

        } else if ("formAjout".equals(action)) {
            // Afficher le formulaire d'ajout
            request.getRequestDispatcher("/Dentiste.jsp").forward(request, response);
            
        } 
        else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Action non supportée en GET");
        }
    }
    
    
}
    

