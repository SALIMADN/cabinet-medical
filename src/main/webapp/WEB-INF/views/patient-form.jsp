<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout titre="${empty patient.id ? 'Nouveau patient' : 'Modifier le patient'}" actif="patients">
    <form method="post" action="${ctx}/patients" class="card grid max-w-3xl gap-4 sm:grid-cols-2">
        <input type="hidden" name="id" value="${patient.id}">
        <div><label class="label">Nom *</label><input class="input" name="nom" required value="${fn:escapeXml(patient.nom)}"></div>
        <div><label class="label">Prénom *</label><input class="input" name="prenom" required value="${fn:escapeXml(patient.prenom)}"></div>
        <div><label class="label">CIN</label><input class="input" name="cin" value="${fn:escapeXml(patient.cin)}"></div>
        <div><label class="label">Téléphone</label><input class="input" name="telephone" value="${fn:escapeXml(patient.telephone)}"></div>
        <div><label class="label">Date de naissance</label><input class="input" type="date" name="dateNaissance" value="${fn:escapeXml(patient.dateNaissance)}"></div>
        <div><label class="label">Sexe</label>
            <select class="input" name="sexe">
                <option value="F" ${patient.sexe == 'F' ? 'selected' : ''}>Femme</option>
                <option value="M" ${patient.sexe == 'M' ? 'selected' : ''}>Homme</option>
            </select>
        </div>
        <div class="sm:col-span-2"><label class="label">Adresse</label><input class="input" name="adresse" value="${fn:escapeXml(patient.adresse)}"></div>
        <c:if test="${sessionScope.utilisateur.docteur}">
            <div class="sm:col-span-2"><label class="label">Antécédents / allergies</label>
                <textarea class="input" name="antecedents" rows="3"><c:out value="${patient.antecedents}"/></textarea></div>
        </c:if>
        <div class="flex gap-2 sm:col-span-2">
            <button class="btn">Enregistrer</button>
            <a class="btn-light" href="${ctx}/patients">Annuler</a>
        </div>
    </form>
</t:layout>
