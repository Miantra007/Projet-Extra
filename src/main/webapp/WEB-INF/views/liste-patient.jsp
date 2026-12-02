<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Patient" %>

<!DOCTYPE html>
<html lang="fr">

    <head>
        <meta charset="UTF-8">
        <title>Liste des patients</title>

        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/header.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/sidebar.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/liste-patient.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
    </head>

    <body>

        <jsp:include page="layout/header.jsp" />

        <div class="page-container">

            <jsp:include page="layout/sidebar.jsp" />

            <main class="main-content">

                <h1>Liste des patients</h1>

                <div class="table-container">
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Nom</th>
                                <th>Prénom</th>
                                <th>Sexe</th>
                                <th>État civil</th>
                                <th>Action</th>

                            </tr>
                        </thead>

                        <tbody>
                            <%
                                List<Patient> patients = (List<Patient>) request.getAttribute("patients");
                                
                                for (Patient p : patients) {
                                %>
                                <tr>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/fichePatient?id=<%= p.getId() %>">
                                            <%= p.getId() %>
                                        </a>
                                    </td>
                                    <td><%= p.getNom() %></td>
                                    <td><%= p.getPrenom() %></td>
                                    <td><%= p.getSexe().getLibelle() %></td>
                                    <td><%= p.getEtatCivil().getLibelle() %></td>
                                    <td><a href="${pageContext.request.contextPath}/supprimerPatient?id=<%= p.getId() %>"
                                        title="Supprimer"
                                        style="color: red; margin-right:20px ">
                                        <i class="fa-solid fa-trash"></i>
                                    </a>
                                    <a href="${pageContext.request.contextPath}/ajoutPatient?id=<%= p.getId() %>&param=modif"
                                        title="Modifier"
                                        style="color: #007bff;">
                                        <i class="fa-solid fa-pen-to-square"></i>
                                    </a></td>
                                </tr>
                                <% } %>
                            </tbody>
                        </table>
                    </div>

                    <a class="btn-primary" href="${pageContext.request.contextPath}/ajoutPatient">
                        + Ajouter un patient
                    </a>

                </main>
            </div>

        </body>
    </html>