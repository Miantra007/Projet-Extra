<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Consultation" %>
<%@ page import="model.Parametre" %>
<%@ page import="model.Ordonnance" %>
<%@ page import="model.OrdonnanceDetails" %>

<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8">
        <title>Liste des consultations</title>

        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/header.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/sidebar.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/liste-consultation.css">
    </head>

    <body>

        <jsp:include page="layout/header.jsp" />

        <div class="page-container">

            <jsp:include page="layout/sidebar.jsp" />

            <main class="contenu">

                <h1>Liste des consultations</h1>

                <%
                    List<Consultation> consultations =   (List<Consultation>) request.getAttribute("consultations");
                    
                    if (consultations != null && !consultations.isEmpty()) {
                        
                        for (Consultation c : consultations) {
                        %>

                        <div class="consultation">

                            <h2>Consultation N° <%= c.getId() %></h2>

                            <h3>Informations générales</h3>

                            <div class="informations">

                                <div class="information">
                                    <strong>Patient :</strong>
                                    <%= c.getPatient().getNom() %>
                                    <%= c.getPatient().getPrenom() %>
                                </div>

                                <div class="information">
                                    <strong>Médecin :</strong>
                                    <%= c.getMedecin().getNom() %>
                                </div>

                                <div class="information">
                                    <strong>Hôpital :</strong>
                                    <%= c.getHopital().getNom() %>
                                </div>

                                <div class="information">
                                    <strong>Date :</strong>
                                    <%= c.getDateConsultation() %>
                                </div>

                                <div class="information">
                                    <strong>Heure :</strong>
                                    <%= c.getHeure() %>
                                </div>

                            </div>

                            <h3>Paramètres médicaux</h3>

                            <%
                                Parametre p = c.getParametre();
                                
                                if (p != null) {
                                %>

                                <div class="informations">

                                    <div class="information">
                                        <strong>Température :</strong>
                                        <%= p.getTemperature() %> °C
                                    </div>

                                    <div class="information">
                                        <strong>Tension systolique :</strong>
                                        <%= p.getTensionSystolique() %> mmHg
                                    </div>

                                    <div class="information">
                                        <strong>Tension diastolique :</strong>
                                        <%= p.getTensionDiastolique() %> mmHg
                                    </div>

                                    <div class="information">
                                        <strong>Pulsation :</strong>
                                        <%= p.getPulsation() %> bpm
                                    </div>

                                    <div class="information">
                                        <strong>Poids :</strong>
                                        <%= p.getPoids() %> kg
                                    </div>

                                    <div class="information">
                                        <strong>Taille :</strong>
                                        <%= p.getTaille() %> cm
                                    </div>

                                </div>

                                <%
                                } else {
                                %>

                                <p class="vide">Aucun paramètre médical enregistré.</p>

                                <%
                                }
                            %>

                            <h3>Ordonnance</h3>

                            <%
                                Ordonnance o = c.getOrdonnance();
                                
                                if (o != null) {
                                %>

                                <p>
                                    <strong>Date de création :</strong>
                                    <%= o.getDateCreation() %>
                                </p>

                                <p class="observation">
                                    <strong>Observation :</strong><br>
                                    <%= o.getObservation() != null
                                    ? o.getObservation()
                                    : "Aucune observation" %>
                                </p>

                                <h3>Médicaments prescrits</h3>

                                <%
                                    List<OrdonnanceDetails> details = o.getDetails();
                                    
                                    if (details != null && !details.isEmpty()) {
                                    %>

                                    <table>
                                        <thead>
                                            <tr>
                                                <th>Médicament</th>
                                                <th>Matin</th>
                                                <th>Midi</th>
                                                <th>Soir</th>
                                                <th>Durée (jours)</th>
                                            </tr>
                                        </thead>

                                        <tbody>

                                            <%
                                                for (OrdonnanceDetails d : details) {
                                                %>

                                                <tr>
                                                    <td><%= d.getMedicament().getLibelle() %></td>
                                                    <td><%= d.getMatin() %></td>
                                                    <td><%= d.getMidi() %></td>
                                                    <td><%= d.getSoir() %></td>
                                                    <td><%= d.getDuree() %></td>
                                                </tr>

                                                <%
                                                }
                                            %>

                                        </tbody>
                                    </table>

                                    <%
                                    } else {
                                    %>

                                    <p class="vide">Aucun médicament enregistré.</p>

                                    <%
                                    }
                                %>

                                <%
                                } else {
                                %>

                                <p class="vide">Aucune ordonnance enregistrée.</p>

                                <%
                                }
                            %>

                        </div>

                        <%
                        }
                    } else {
                    %>

                    <p class="vide">Aucune consultation enregistrée.</p>

                    <%
                    }
                %>

            </main>

        </div>

    </body>
</html>