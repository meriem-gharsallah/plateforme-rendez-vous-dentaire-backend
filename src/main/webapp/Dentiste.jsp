<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Inscription Dentiste</title>
    
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.8.1/font/bootstrap-icons.css">
    
    <style>
        body {
            background-color: #f8f9fa;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }
        .form-container {
            max-width: 900px;
            margin: 40px auto;
            padding: 40px;
            background: linear-gradient(135deg, #ffffff 0%, #f8f9fa 100%);
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
            border: 1px solid #e0e0e0;
        }
        .form-header {
            text-align: center;
            margin-bottom: 40px;
            color: #2c6fb7;
            border-bottom: 3px solid #2c6fb7;
            padding-bottom: 20px;
        }
        .form-header h2 {
            font-weight: 600;
            margin-bottom: 10px;
        }
        .form-header p {
            color: #666;
            font-size: 1.1rem;
        }
        .form-row {
            margin-bottom: 25px;
        }
        .form-label {
            font-weight: 600;
            color: #444;
            margin-bottom: 8px;
        }
        .required {
            color: #dc3545;
        }
        .btn-container {
            display: flex;
            justify-content: center;
            gap: 20px;
            margin-top: 40px;
            padding-top: 25px;
            border-top: 1px solid #eee;
        }
        .btn-submit {
            padding: 12px 40px;
            font-size: 1.1rem;
            font-weight: 600;
            border-radius: 8px;
            transition: all 0.3s ease;
        }
        .btn-submit:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
        }
        .form-control, .form-select {
            border-radius: 8px;
            border: 1px solid #ced4da;
            padding: 12px 15px;
            transition: all 0.3s ease;
        }
        .form-control:focus, .form-select:focus {
            border-color: #2c6fb7;
            box-shadow: 0 0 0 0.25rem rgba(44, 111, 183, 0.25);
        }
        .info-box {
            background-color: #e8f4fd;
            border-left: 4px solid #2c6fb7;
            padding: 15px;
            margin-bottom: 25px;
            border-radius: 8px;
        }
        .specialite-badges {
            display: flex;
            flex-wrap: wrap;
            gap: 10px;
            margin-top: 10px;
        }
        .badge-specialite {
            background-color: #e8f4fd;
            color: #2c6fb7;
            padding: 5px 15px;
            border-radius: 20px;
            cursor: pointer;
            transition: all 0.3s ease;
            border: 1px solid #b8d4f0;
        }
        .badge-specialite:hover {
            background-color: #2c6fb7;
            color: white;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="form-container">
            <div class="form-header">
                <h2><i class="bi bi-person-badge"></i> Inscription Dentiste</h2>
                <p>Rejoignez notre plateforme médicale pour gérer vos rendez-vous en ligne</p>
            </div>
            
            <!-- Messages d'alerte -->
            <c:if test="${not empty message}">
                <div class="alert alert-${messageType == 'success' ? 'success' : 'danger'} alert-dismissible fade show" role="alert">
                    ${message}
                    <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                </div>
            </c:if>
            
            <div class="info-box">
                <h5><i class="bi bi-info-circle"></i> Informations importantes</h5>
                <p class="mb-0">Tous les champs marqués d'un <span class="required">*</span> sont obligatoires.</p>
            </div>
            
            <form action="${pageContext.request.contextPath}/dentiste" method="post" id="dentisteForm">
                <input type="hidden" name="action" value="ajouter">
                
                <!-- Section 1 : Informations personnelles -->
                <h4 class="mb-4" style="color: #2c6fb7;"><i class="bi bi-person"></i> Informations Personnelles</h4>
                
                <!-- Ligne 1 : Nom et Prénom -->
                <div class="row form-row">
                    <div class="col-md-6">
                        <label for="nomD" class="form-label">Nom <span class="required">*</span></label>
                        <input type="text" class="form-control" id="nomD" name="nomD" 
                               placeholder="Entrez votre nom de famille" required>
                    </div>
                    <div class="col-md-6">
                        <label for="prenomD" class="form-label">Prénom <span class="required">*</span></label>
                        <input type="text" class="form-control" id="prenomD" name="prenomD" 
                               placeholder="Entrez votre prénom" required>
                    </div>
                </div>
                
                <!-- Ligne 2 : Email et Mot de passe -->
                <div class="row form-row">
                    <div class="col-md-6">
                        <label for="emailD" class="form-label">Email professionnel <span class="required">*</span></label>
                        <input type="email" class="form-control" id="emailD" name="emailD" 
                               placeholder="exemple@clinique.com" required>
                        <small class="text-muted">Utilisez votre email professionnel</small>
                    </div>
                    <div class="col-md-6">
                        <label for="mdpD" class="form-label">Mot de passe <span class="required">*</span></label>
                        <input type="password" class="form-control" id="mdpD" name="mdpD" 
                               placeholder="Mot de passe (max 10 caractères)" required maxlength="10">
                        <small class="text-muted">Maximum 10 caractères</small>
                    </div>
                </div>
                
                <!-- Section 2 : Informations professionnelles -->
                <h4 class="mb-4 mt-5" style="color: #2c6fb7;"><i class="bi bi-briefcase"></i> Informations Professionnelles</h4>
                
                <!-- Ligne 3 : Spécialité et Sexe -->
                <div class="row form-row">
                    <div class="col-md-6">
                        <label for="specialiteD" class="form-label">Spécialité</label>
                        <input type="text" class="form-control" id="specialiteD" name="specialiteD" 
                               placeholder="Ex: Orthodontie, Implantologie...">
                        
                        <div class="specialite-badges">
                            <span class="badge-specialite" onclick="setSpecialite('Orthodontie')">Orthodontie</span>
                            <span class="badge-specialite" onclick="setSpecialite('Parodontie')">Parodontie</span>
                            <span class="badge-specialite" onclick="setSpecialite('Implantologie')">Implantologie</span>
                            <span class="badge-specialite" onclick="setSpecialite('Pédodontie')">Pédodontie</span>
                            <span class="badge-specialite" onclick="setSpecialite('Chirurgie')">Chirurgie</span>
                            <span class="badge-specialite" onclick="setSpecialite('Endodontie')">Endodontie</span>
                        </div>
                    </div>
                    <div class="col-md-6">
                        <label for="sexeD" class="form-label">Sexe</label>
                        <select class="form-select" id="sexeD" name="sexeD">
                            <option value="">Sélectionnez votre sexe</option>
                            <option value="M">Masculin</option>
                            <option value="F">Féminin</option>
                        </select>
                    </div>
                </div>
                
                <!-- Ligne 4 : Téléphone et Photo -->
                <div class="row form-row">
                    <div class="col-md-6">
                        <label for="telD" class="form-label">Téléphone</label>
                        <input type="tel" class="form-control" id="telD" name="telD" 
                               placeholder="Ex: 12345678" pattern="[0-9]{8}" 
                               title="Veuillez entrer 8 chiffres">
                        <small class="text-muted">8 chiffres uniquement</small>
                    </div>
                    <div class="col-md-6">
                        <label for="photoD" class="form-label">Photo de profil</label>
                        <div class="input-group">
                            <input type="file" class="form-control" id="photoFile" name="photoFile" 
                                   accept="image/*" style="display: none;">
                            <input type="text" class="form-control" id="photoD" name="photoD" 
                                   placeholder="Nom du fichier photo" readonly>
                            <button class="btn btn-outline-secondary" type="button" onclick="document.getElementById('photoFile').click()">
                                <i class="bi bi-upload"></i> Parcourir
                            </button>
                        </div>
                        <small class="text-muted">Format: JPG, PNG, GIF (max 2MB)</small>
                    </div>
                </div>
                
                <!-- Section 3 : Horaires de travail (optionnel) -->
                <h4 class="mb-4 mt-5" style="color: #2c6fb7;"><i class="bi bi-clock"></i> Horaires de Travail (Optionnel)</h4>
                
                <div class="row form-row">
                    <div class="col-md-6">
                        <label class="form-label">Heure d'ouverture</label>
                        <input type="time" class="form-control" id="heureOuverture" name="heureOuverture" value="08:00">
                    </div>
                    <div class="col-md-6">
                        <label class="form-label">Heure de fermeture</label>
                        <input type="time" class="form-control" id="heureFermeture" name="heureFermeture" value="18:00">
                    </div>
                </div>
                
                <div class="row form-row">
                    <div class="col-md-12">
                        <label class="form-label">Jours de travail</label>
                        <div class="d-flex flex-wrap gap-3">
                            <div class="form-check">
                                <input class="form-check-input" type="checkbox" id="lundi" name="jours" value="Lundi" checked>
                                <label class="form-check-label" for="lundi">Lundi</label>
                            </div>
                            <div class="form-check">
                                <input class="form-check-input" type="checkbox" id="mardi" name="jours" value="Mardi" checked>
                                <label class="form-check-label" for="mardi">Mardi</label>
                            </div>
                            <div class="form-check">
                                <input class="form-check-input" type="checkbox" id="mercredi" name="jours" value="Mercredi" checked>
                                <label class="form-check-label" for="mercredi">Mercredi</label>
                            </div>
                            <div class="form-check">
                                <input class="form-check-input" type="checkbox" id="jeudi" name="jours" value="Jeudi" checked>
                                <label class="form-check-label" for="jeudi">Jeudi</label>
                            </div>
                            <div class="form-check">
                                <input class="form-check-input" type="checkbox" id="vendredi" name="jours" value="Vendredi" checked>
                                <label class="form-check-label" for="vendredi">Vendredi</label>
                            </div>
                            <div class="form-check">
                                <input class="form-check-input" type="checkbox" id="samedi" name="jours" value="Samedi">
                                <label class="form-check-label" for="samedi">Samedi</label>
                            </div>
                        </div>
                    </div>
                </div>
                
                <!-- Conditions d'utilisation -->
                <div class="form-row mt-4">
                    <div class="form-check">
                        <input class="form-check-input" type="checkbox" id="conditions" required>
                        <label class="form-check-label" for="conditions">
                            J'accepte les <a href="#" data-bs-toggle="modal" data-bs-target="#conditionsModal">conditions d'utilisation</a> 
                            et la <a href="#" data-bs-toggle="modal" data-bs-target="#privacyModal">politique de confidentialité</a>
                            <span class="required">*</span>
                        </label>
                    </div>
                </div>
                
                <!-- Boutons d'action -->
                <div class="btn-container">
                    <button type="submit" class="btn btn-success btn-submit">
                        <i class="bi bi-check-circle"></i> S'inscrire
                    </button>
                    <button type="reset" class="btn btn-outline-secondary btn-submit">
                        <i class="bi bi-x-circle"></i> Réinitialiser
                    </button>
                    <a href="${pageContext.request.contextPath}/" class="btn btn-outline-primary btn-submit">
                        <i class="bi bi-house"></i> Retour à l'accueil
                    </a>
                </div>
                
                <div class="text-center mt-4">
                    <p class="text-muted">
                        Déjà inscrit ? <a href="${pageContext.request.contextPath}/loginDentiste.jsp">Connectez-vous ici</a>
                    </p>
                </div>
            </form>
        </div>
    </div>
    
    <!-- Modal Conditions d'utilisation -->
    <div class="modal fade" id="conditionsModal" tabindex="-1">
        <div class="modal-dialog modal-lg">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">Conditions d'Utilisation</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <h6>1. Acceptation des conditions</h6>
                    <p>En utilisant cette plateforme, vous acceptez ces conditions d'utilisation.</p>
                    
                    <h6>2. Responsabilités du dentiste</h6>
                    <p>Vous êtes responsable de la confidentialité des données patients et de l'exactitude des informations fournies.</p>
                    
                    <h6>3. Rendez-vous</h6>
                    <p>Vous vous engagez à respecter les rendez-vous pris par les patients via la plateforme.</p>
                    
                    <h6>4. Modification des conditions</h6>
                    <p>Nous nous réservons le droit de modifier ces conditions à tout moment.</p>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-primary" data-bs-dismiss="modal">Compris</button>
                </div>
            </div>
        </div>
    </div>
    
    <!-- Modal Confidentialité -->
    <div class="modal fade" id="privacyModal" tabindex="-1">
        <div class="modal-dialog modal-lg">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">Politique de Confidentialité</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <h6>1. Collecte des données</h6>
                    <p>Nous collectons uniquement les informations nécessaires au fonctionnement de la plateforme.</p>
                    
                    <h6>2. Protection des données</h6>
                    <p>Vos données sont cryptées et protégées conformément au RGPD.</p>
                    
                    <h6>3. Partage des données</h6>
                    <p>Vos données ne sont partagées qu'avec les patients ayant pris rendez-vous avec vous.</p>
                    
                    <h6>4. Droit d'accès et de rectification</h6>
                    <p>Vous avez le droit d'accéder et de rectifier vos données personnelles à tout moment.</p>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-primary" data-bs-dismiss="modal">Compris</button>
                </div>
            </div>
        </div>
    </div>
    
    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
    
    <script>
        // Initialisation
        document.addEventListener('DOMContentLoaded', function() {
            // Gestion du fichier photo
            document.getElementById('photoFile').addEventListener('change', function(e) {
                if (this.files && this.files[0]) {
                    document.getElementById('photoD').value = this.files[0].name;
                }
            });
            
            // Validation du formulaire
            document.getElementById('dentisteForm').addEventListener('submit', function(e) {
                const nom = document.getElementById('nomD').value.trim();
                const prenom = document.getElementById('prenomD').value.trim();
                const email = document.getElementById('emailD').value.trim();
                const mdp = document.getElementById('mdpD').value;
                const conditions = document.getElementById('conditions').checked;
                
                // Validation des champs obligatoires
                if (!nom || !prenom || !email || !mdp) {
                    e.preventDefault();
                    alert('Veuillez remplir tous les champs obligatoires (*)');
                    return false;
                }
                
                // Validation email
                const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
                if (!emailRegex.test(email)) {
                    e.preventDefault();
                    alert('Veuillez saisir une adresse email valide');
                    return false;
                }
                
                // Validation mot de passe
                if (mdp.length > 10) {
                    e.preventDefault();
                    alert('Le mot de passe ne doit pas dépasser 10 caractères');
                    return false;
                }
                
                // Validation téléphone
                const tel = document.getElementById('telD').value;
                if (tel && !/^\d{8}$/.test(tel)) {
                    e.preventDefault();
                    alert('Le numéro de téléphone doit contenir exactement 8 chiffres');
                    return false;
                }
                
                // Validation conditions
                if (!conditions) {
                    e.preventDefault();
                    alert('Veuillez accepter les conditions d\'utilisation');
                    return false;
                }
                
                return true;
            });
            
            // Auto-remplissage de l'email professionnel
            document.getElementById('nomD').addEventListener('blur', function() {
                const nom = this.value.toLowerCase().replace(/\s+/g, '.');
                const prenom = document.getElementById('prenomD').value.toLowerCase();
                if (nom && prenom) {
                    const email = prenom + '.' + nom + '@clinique.com';
                    document.getElementById('emailD').value = email;
                }
            });
            
            document.getElementById('prenomD').addEventListener('blur', function() {
                const prenom = this.value.toLowerCase();
                const nom = document.getElementById('nomD').value.toLowerCase().replace(/\s+/g, '.');
                if (nom && prenom) {
                    const email = prenom + '.' + nom + '@clinique.com';
                    document.getElementById('emailD').value = email;
                }
            });
        });
        
        // Fonction pour définir la spécialité
        function setSpecialite(specialite) {
            document.getElementById('specialiteD').value = specialite;
        }
        
        // Génération de mot de passe aléatoire
        function generatePassword() {
            const chars = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789';
            let password = '';
            for (let i = 0; i < 8; i++) {
                password += chars.charAt(Math.floor(Math.random() * chars.length));
            }
            document.getElementById('mdpD').value = password;
        }
    </script>
</body>
</html>