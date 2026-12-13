<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout titre="Dossier patient" actif="patients">
    <div class="card mb-6 flex flex-wrap items-start justify-between gap-4">
        <div>
            <h2 class="text-xl font-bold"><c:out value="${patient.nomComplet}"/></h2>
            <p class="text-sm text-slate-500">
                ${patient.sexe == 'F' ? 'Femme' : 'Homme'}<c:if test="${patient.age != null}">, ${patient.age} ans</c:if>
                · CIN <c:out value="${patient.cin}"/> · Tél. <c:out value="${patient.telephone}"/>
            </p>
            <p class="text-sm text-slate-500"><c:out value="${patient.adresse}"/></p>
            <c:if test="${not empty patient.antecedents}">
                <p class="mt-3 rounded-lg bg-amber-50 px-3 py-2 text-sm text-amber-800"><b>Antécédents :</b> <c:out value="${patient.antecedents}"/></p>
            </c:if>
        </div>
        <div class="flex gap-2">
            <a class="btn-light" href="${ctx}/patients?action=edit&id=${patient.id}">Modifier la fiche</a>
            <a class="btn" href="${ctx}/consultations?patientId=${patient.id}">+ Consultation</a>
        </div>
    </div>

    <h2 class="mb-3 font-semibold">Historique des consultations</h2>
    <c:if test="${empty consultations}"><p class="text-sm text-slate-500">Aucune consultation.</p></c:if>
    <c:forEach var="x" items="${consultations}">
        <div class="card mb-4">
            <div class="flex flex-wrap justify-between gap-2">
                <p class="font-semibold">${x.date} — <c:out value="${x.motif}"/></p>
                <div class="flex gap-2">
                    <c:if test="${not empty x.traitement}">
                        <a class="btn" href="${ctx}/ordonnance?id=${x.id}" target="_blank">Ordonnance PDF</a>
                    </c:if>
                    <a class="btn-light" href="${ctx}/consultations?id=${x.id}">Modifier</a>
                    <form method="post" action="${ctx}/consultations" onsubmit="return confirm('Supprimer cette consultation ?')">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${x.id}">
                        <input type="hidden" name="patientId" value="${patient.id}">
                        <button class="btn-red">Supprimer</button>
                    </form>
                </div>
            </div>
            <c:if test="${not empty x.diagnostic}"><p class="mt-2 text-sm"><b>Diagnostic :</b> <c:out value="${x.diagnostic}"/></p></c:if>
            <c:if test="${not empty x.notes}"><p class="mt-1 whitespace-pre-line text-sm text-slate-600"><c:out value="${x.notes}"/></p></c:if>
            <c:if test="${not empty x.traitement}">
                <p class="mt-2 text-sm font-semibold">Traitement</p>
                <p class="whitespace-pre-line text-sm"><c:out value="${x.traitement}"/></p>
            </c:if>
        </div>
    </c:forEach>
</t:layout>
