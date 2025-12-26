<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Création de compte patient</title>
    
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.8.1/font/bootstrap-icons.css">
    
    <style>
        body { background-color: #f8f9fa; }
        .form-container {
            max-width: 800px; margin: 40px auto; padding: 30px;
            background-color: white; border-radius: 10px;
            box-shadow: 0 0 15px rgba(0,0,0,0.1);
        }
        .form-header { text-align: center; margin-bottom: 30px; color: #0d6efd; border-bottom: 2px solid #0d6efd; padding-bottom: 15px; }
        .form-row { margin-bottom: 20px; }
        .btn-container { display: flex; justify-content: center; gap: 20px; margin-top: 30px; }
        .required { color: red; }
    </style>
</head>
<body>
    <div class="container">
        <div class="form-container">
            <h2 class="form-header">Créer compte et Prenez rendez-vous en ligne</h2>
            
            <form action="<c:url value='/patient' />" method="post" enctype="multipart/form-data" id="patientForm">
                
                <!-- Champ caché pour indiquer l'action au servlet -->
                <input type="hidden" name="action" value="ajouter">

                <!-- Ligne 1 : Nom et Prénom -->
                <div class="row form-row">
                    <div class="col-md-6">
                        <label for="nomP" class="form-label">Nom <span class="required">*</span></label>
                        <input type="text" class="form-control" id="nomP" name="nomP" placeholder="Saisir votre nom.." required>
                    </div>
                    <div class="col-md-6">
                        <label for="prenomP" class="form-label">Prénom <span class="required">*</span></label>
                        <input type="text" class="form-control" id="prenomP" name="prenomP" placeholder="Saisir votre prénom.." required>
                    </div>
                </div>
                
                <!-- Ligne 2 : Adresse et Téléphone -->
                <div class="row form-row">
                    <div class="col-md-6">
                        <label for="adresse" class="form-label">Adresse</label>
                        <input type="text" class="form-control" id="adresse" name="adresse" placeholder="Saisir votre adresse..">
                    </div>
                    <div class="col-md-6">
                        <label for="telephone" class="form-label">Téléphone</label>
                        <input type="tel" class="form-control" id="telephone" name="telephone" placeholder="Saisir votre téléphone..">
                    </div>
                </div>
                
                <!-- Ligne 3 : Email et Mot de passe -->
                <div class="row form-row">
                    <div class="col-md-6">
                        <label for="emailP" class="form-label">Email <span class="required">*</span></label>
                        <input type="email" class="form-control" id="emailP" name="emailP" placeholder="Saisir votre E-mail.." required>
                    </div>
                    <div class="col-md-6">
                        <label for="mdpP" class="form-label">Mot de passe <span class="required">*</span></label>
                        <input type="password" class="form-control" id="mdpP" name="mdpP" placeholder="Saisir votre mot de passe.." required maxlength="10">
                        <small class="text-muted">Maximum 10 caractères</small>
                    </div>
                </div>
                
                <!-- Ligne 4 : Date de naissance et Recouvrement -->
                <div class="row form-row">
                    <div class="col-md-6">
                        <label for="dateNP" class="form-label">Date de naissance</label>
                        <input type="date" class="form-control" id="dateNP" name="dateNP">
                    </div>
                    <div class="col-md-6">
                        <label for="recouvrementP" class="form-label">Recouvrement</label>
                        <select class="form-select" id="recouvrementP" name="recouvrementP">
                            <option value="" selected>[Choisir]</option>
                            <option value="CNAM">CNAM</option>
                            <option value="Mutuelle">Mutuelle</option>
                            <option value="Assurance">Assurance privée</option>
                            <option value="Personnel">Personnel</option>
                            <option value="Autre">Autre</option>
                        </select>
                    </div>
                </div>
                
                <!-- Ligne 5 : Groupe sanguin et Sexe -->
                <div class="row form-row">
                    <div class="col-md-6">
                        <label for="groupSanguinP" class="form-label">Groupe sanguin</label>
                        <select class="form-select" id="groupSanguinP" name="groupSanguinP">
                            <option value="" selected>Sélectionner</option>
                            <option value="A">A</option>
                            <option value="B">B</option>
                            <option value="O">O</option>
                            <option value="AB">AB</option>
                        </select>
                    </div>
                    <div class="col-md-6">
                        <label for="sexeP" class="form-label">Sexe</label>
                        <select class="form-select" id="sexeP" name="sexeP">
                            <option value="" selected>Sélectionner</option>
                            <option value="M">Masculin</option>
                            <option value="F">Féminin</option>
                        </select>
                    </div>
                </div>
                
                <!-- Photo de profil -->
                <div class="row form-row">
                    <div class="col-md-12">
                        <label for="photoP" class="form-label">Photo de profil (optionnel)</label>
                        <input type="file" class="form-control" id="photoP" name="photoP" accept="image/*">
                    </div>
                </div>
                
                <!-- Boutons -->
                <div class="btn-container">
                    <button type="submit" class="btn btn-success btn-lg">
                        <i class="bi bi-check-circle"></i> Enregistrer
                    </button>
                    <button type="reset" class="btn btn-secondary btn-lg">
                        <i class="bi bi-x-circle"></i> Annuler
                    </button>
                </div>
                
            </form>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
