<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.Patient" %>
<%@ page import="model.Medecin" %>
<%@ page import="model.Hopital" %>
<%@ page import="model.Medicament" %>
<%@ page import="java.util.List" %>

<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Ajouter une consultation</title>

        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/header.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/sidebar.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/form-patient.css">
    </head>

    <body>

        <jsp:include page="layout/header.jsp" />

        <div class="page-container">

            <jsp:include page="layout/sidebar.jsp" />

            <main class="main-content">

                <%
                    List<Patient> patients = (List<Patient>) request.getAttribute("patients");
                    List<Medecin> medecins = (List<Medecin>) request.getAttribute("medecins");
                    List<Hopital> hopitals = (List<Hopital>) request.getAttribute("hopitals");
                    List<Medicament> medicaments = (List<Medicament>) request.getAttribute("medicaments");
                %>

                <div class="page-title">
                    <h1>Ajouter une consultation</h1>
                    <p>Remplissez les informations de la consultation, les paramètres et l'ordonnance.</p>
                </div>

                <div class="form-container">

                    <form action="${pageContext.request.contextPath}/enregisterConsultation" method="POST">

                        <!-- CONSULTATION -->
                        <h2>Informations de la consultation</h2>

                        <div class="form-group">
                            <label for="patient">Patient</label>

                            <select id="patient" name="consultation.patient.id" required>
                                <option value="">Choisir un patient</option>

                                <% if (patients != null) {
                                for (Patient p : patients) { %>
                                <option value="<%= p.getId() %>">
                                    <%= p.getNom() + " " + p.getPrenom() %>
                                </option>
                                <%  }
                                } %>
                            </select>
                        </div>

                        <div class="form-group">
                            <label for="medecin">Médecin</label>

                            <select id="medecin" name="consultation.medecin.id" required>
                                <option value="">Choisir un médecin</option>

                                <% if (medecins != null) {
                                for (Medecin m : medecins) { %>
                                <option value="<%= m.getId() %>">
                                    <%= m.getNom() %>
                                </option>
                                <%  }
                                } %>
                            </select>
                        </div>

                        <div class="form-group">
                            <label for="hopital">Hôpital</label>

                            <select id="hopital" name="consultation.hopital.id" required>
                                <option value="">Choisir un hôpital</option>

                                <% if (hopitals != null) {
                                for (Hopital h : hopitals) { %>
                                <option value="<%= h.getId() %>">
                                    <%= h.getNom() %>
                                </option>
                                <%  }
                                } %>
                            </select>
                        </div>

                        <div class="form-group">
                            <label for="dateConsultation">Date de consultation</label>
                            <input type="date"
                            id="dateConsultation"
                            name="consultation.dateConsultation"
                            required>
                        </div>

                        <div class="form-group">
                            <label for="heure">Heure</label>
                            <input type="time"
                            id="heure"
                            name="consultation.heure"
                            required>
                        </div>


                        <!-- PARAMETRES -->
                        <h2>Paramètres du patient</h2>

                        <div class="form-group">
                            <label for="temperature">Température (°C)</label>
                            <input type="number"
                            id="temperature"
                            name="parametre.temperature"
                            step="0.1"
                            min="0">
                        </div>

                        <div class="form-group">
                            <label for="tensionSystolique">Tension systolique</label>
                            <input type="number"
                            id="tensionSystolique"
                            name="parametre.tensionSystolique"
                            min="0">
                        </div>

                        <div class="form-group">
                            <label for="tensionDiastolique">Tension diastolique</label>
                            <input type="number"
                            id="tensionDiastolique"
                            name="parametre.tensionDiastolique"
                            min="0">
                        </div>

                        <div class="form-group">
                            <label for="pulsation">Pulsation (bpm)</label>
                            <input type="number"
                            id="pulsation"
                            name="parametre.pulsation"
                            min="0">
                        </div>

                        <div class="form-group">
                            <label for="poids">Poids (kg)</label>
                            <input type="number"
                            id="poids"
                            name="parametre.poids"
                            step="0.01"
                            min="0">
                        </div>

                        <div class="form-group">
                            <label for="taille">Taille (cm)</label>
                            <input type="number"
                            id="taille"
                            name="parametre.taille"
                            step="0.01"
                            min="0">
                        </div>


                        <!-- ORDONNANCE -->
                        <h2>Ordonnance</h2>

                        <div class="form-group">
                            <label for="observation">Observation</label>
                            <textarea id="observation"
                            name="ordonnance.observation"
                            rows="4"></textarea>
                        </div>


                        <!-- MEDICAMENTS -->
                        <h2>Médicaments prescrits</h2>

                        <div id="liste-medicaments">

                            <div class="ligne-medicament">

                                <div class="form-group">
                                    <label>Médicament</label>

                                    <select name="ordonnancedetails[0].medicament.id" required>
                                        <option value="">Choisir un médicament</option>

                                        <% if (medicaments != null) {
                                        for (Medicament m : medicaments) { %>
                                        <option value="<%= m.getId() %>">
                                            <%= m.getLibelle() %>
                                        </option>
                                        <%  }
                                        } %>
                                    </select>
                                </div>

                                <div class="form-group">
                                    <label>Matin</label>
                                    <input type="number"
                                    name="ordonnancedetails[0].matin"
                                    min="0"
                                    value="0">
                                </div>

                                <div class="form-group">
                                    <label>Midi</label>
                                    <input type="number"
                                    name="ordonnancedetails[0].midi"
                                    min="0"
                                    value="0">
                                </div>

                                <div class="form-group">
                                    <label>Soir</label>
                                    <input type="number"
                                    name="ordonnancedetails[0].soir"
                                    min="0"
                                    value="0">
                                </div>

                                <div class="form-group">
                                    <label>Durée (jours)</label>
                                    <input type="number"
                                    name="ordonnancedetails[0].duree"
                                    min="1"
                                    required>
                                </div>

                                <button type="button"
                                class="btn-remove"
                                onclick="supprimerMedicament(this)">
                                Supprimer
                            </button>

                        </div>

                    </div>

                    <button type="button" id="ajouterMedicament">
                        + Ajouter un médicament
                    </button>


                    <!-- ACTIONS -->
                    <div class="form-actions">

                        <a href="${pageContext.request.contextPath}/" class="btn-cancel">
                            Annuler
                        </a>

                        <button type="submit" class="btn-submit">
                            Enregistrer la consultation
                        </button>

                    </div>

                </form>

            </div>

        </main>

    </div>


    <!-- JAVASCRIPT -->
    <script>
        
        const listeMedicaments = document.getElementById("liste-medicaments");
        const boutonAjouter = document.getElementById("ajouterMedicament");
        
        let compteur = 1;
        
        boutonAjouter.addEventListener("click", function () {
            
            const premiereLigne = listeMedicaments.querySelector(".ligne-medicament");
            const nouvelleLigne = premiereLigne.cloneNode(true);
            
            const select = nouvelleLigne.querySelector("select");
            const inputs = nouvelleLigne.querySelectorAll("input");
            
            select.selectedIndex = 0;
            
            inputs[0].value = 0;
            inputs[1].value = 0;
            inputs[2].value = 0;
            inputs[3].value = "";
            
            listeMedicaments.appendChild(nouvelleLigne);
            
            actualiserIndices();
        });
        
        
        function supprimerMedicament(bouton) {
            
            const lignes = listeMedicaments.querySelectorAll(".ligne-medicament");
            
            if (lignes.length > 1) {
                
                bouton.closest(".ligne-medicament").remove();
                
                actualiserIndices();
            }
        }
        
        
        function actualiserIndices() {
            
            const lignes = listeMedicaments.querySelectorAll(".ligne-medicament");
            
            lignes.forEach(function (ligne, index) {
                
                const select = ligne.querySelector("select");
                const inputs = ligne.querySelectorAll("input");
                
                select.name = "ordonnancedetails[" + index + "].medicament.id";
                
                inputs[0].name = "ordonnancedetails[" + index + "].matin";
                inputs[1].name = "ordonnancedetails[" + index + "].midi";
                inputs[2].name = "ordonnancedetails[" + index + "].soir";
                inputs[3].name = "ordonnancedetails[" + index + "].duree";
                
            });
            
            compteur = lignes.length;
        }
        
    </script>

</body>
</html>