<%@ tag pageEncoding="UTF-8" %>
<%@ attribute name="liste" required="true" type="java.util.List" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:choose>
<c:when test="${empty liste}"><p class="text-sm text-slate-500">Aucun rendez-vous.</p></c:when>
<c:otherwise>
<div class="overflow-x-auto">
<table class="table">
    <tr><th>Date</th><th>Heure</th><th>Patient</th><th>Motif</th><th>Statut</th><th></th></tr>
    <c:forEach var="r" items="${liste}">
        <tr>
            <td class="whitespace-nowrap">${r.date}</td>
            <td class="font-semibold">${r.heure}</td>
            <td class="whitespace-nowrap"><c:out value="${r.patientNom}"/></td>
            <td><c:out value="${r.motif}"/></td>
            <td><t:statut valeur="${r.statut}"/></td>
            <td class="whitespace-nowrap text-right">
                <c:if test="${sessionScope.utilisateur.docteur}">
                    <a class="btn-light" href="${ctx}/dossier?patientId=${r.patientId}">Dossier</a>
                    <c:if test="${r.statut == 'PLANIFIE'}">
                        <a class="btn" href="${ctx}/consultations?patientId=${r.patientId}&rdvId=${r.id}">Consulter</a>
                    </c:if>
                </c:if>
                <a class="btn-light" href="${ctx}/rendezvous?action=edit&id=${r.id}">Modifier</a>
                <form class="inline" method="post" action="${ctx}/rendezvous" onsubmit="return confirm('Supprimer ce rendez-vous ?')">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="id" value="${r.id}">
                    <button class="btn-red">Supprimer</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>
</div>
</c:otherwise>
</c:choose>
