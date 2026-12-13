<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout titre="${empty rdv.id ? 'Nouveau rendez-vous' : 'Modifier le rendez-vous'}" actif="rendezvous">
    <form method="post" action="${ctx}/rendezvous" class="card grid max-w-2xl gap-4 sm:grid-cols-2">
        <input type="hidden" name="id" value="${rdv.id}">
        <div class="sm:col-span-2"><label class="label">Patient *</label>
            <select class="input" name="patientId" required>
                <option value="">-- Choisir --</option>
                <c:forEach var="p" items="${patients}">
                    <option value="${p.id}" ${p.id == rdv.patientId ? 'selected' : ''}><c:out value="${p.nomComplet}"/></option>
                </c:forEach>
            </select>
            <a class="mt-1 inline-block text-sm text-teal-700 hover:underline" href="${ctx}/patients?action=new">Patient absent de la liste ? Créer sa fiche</a>
        </div>
        <div><label class="label">Date *</label><input class="input" type="date" name="date" required value="${fn:escapeXml(rdv.date)}"></div>
        <div><label class="label">Heure *</label><input class="input" type="time" name="heure" required value="${fn:escapeXml(rdv.heure)}"></div>
        <div class="sm:col-span-2"><label class="label">Motif</label><input class="input" name="motif" value="${fn:escapeXml(rdv.motif)}"></div>
        <div><label class="label">Statut</label>
            <select class="input" name="statut">
                <option value="PLANIFIE" ${rdv.statut == 'PLANIFIE' ? 'selected' : ''}>Planifié</option>
                <option value="TERMINE" ${rdv.statut == 'TERMINE' ? 'selected' : ''}>Terminé</option>
                <option value="ANNULE" ${rdv.statut == 'ANNULE' ? 'selected' : ''}>Annulé</option>
            </select>
        </div>
        <div class="flex gap-2 sm:col-span-2">
            <button class="btn">Enregistrer</button>
            <a class="btn-light" href="${ctx}/rendezvous">Annuler</a>
        </div>
    </form>
</t:layout>
