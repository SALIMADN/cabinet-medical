<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout titre="Consultation" actif="patients">
    <form method="post" action="${ctx}/consultations" class="card max-w-3xl space-y-4">
        <p class="text-sm text-slate-500"><b><c:out value="${patient.nomComplet}"/></b> · ${consultation.date}</p>
        <c:if test="${not empty patient.antecedents}">
            <p class="rounded-lg bg-amber-50 px-3 py-2 text-sm text-amber-800"><b>Antécédents :</b> <c:out value="${patient.antecedents}"/></p>
        </c:if>
        <input type="hidden" name="id" value="${consultation.id}">
        <input type="hidden" name="patientId" value="${patient.id}">
        <input type="hidden" name="rdvId" value="${fn:escapeXml(param.rdvId)}">
        <div><label class="label">Motif *</label><input class="input" name="motif" required value="${fn:escapeXml(consultation.motif)}"></div>
        <div><label class="label">Diagnostic</label><input class="input" name="diagnostic" value="${fn:escapeXml(consultation.diagnostic)}"></div>
        <div><label class="label">Notes</label><textarea class="input" name="notes" rows="3"><c:out value="${consultation.notes}"/></textarea></div>
        <div><label class="label">Traitement (ordonnance) : un médicament par ligne</label>
            <textarea class="input" name="traitement" rows="5" placeholder="Paracétamol 1 g - 3 fois par jour pendant 5 jours"><c:out value="${consultation.traitement}"/></textarea></div>
        <div class="flex gap-2">
            <button class="btn">Enregistrer</button>
            <a class="btn-light" href="${ctx}/dossier?patientId=${patient.id}">Annuler</a>
        </div>
    </form>
</t:layout>
