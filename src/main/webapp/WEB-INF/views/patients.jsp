<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout titre="Patients" actif="patients">
    <div class="mb-4 flex flex-wrap justify-between gap-3">
        <form method="get" action="${ctx}/patients" class="flex gap-2">
            <input class="input w-72" name="q" value="${fn:escapeXml(param.q)}" placeholder="Nom, CIN, téléphone...">
            <button class="btn-light">Rechercher</button>
        </form>
        <a class="btn" href="${ctx}/patients?action=new">+ Nouveau patient</a>
    </div>
    <div class="card overflow-x-auto">
        <c:if test="${empty patients}"><p class="text-sm text-slate-500">Aucun patient trouvé.</p></c:if>
        <c:if test="${not empty patients}">
        <table class="table">
            <tr><th>Patient</th><th>CIN</th><th>Téléphone</th><th>Âge</th><th></th></tr>
            <c:forEach var="p" items="${patients}">
                <tr>
                    <td class="font-semibold"><c:out value="${p.nomComplet}"/></td>
                    <td><c:out value="${p.cin}"/></td>
                    <td><c:out value="${p.telephone}"/></td>
                    <td>${p.age}</td>
                    <td class="whitespace-nowrap text-right">
                        <c:if test="${sessionScope.utilisateur.docteur}">
                            <a class="btn" href="${ctx}/dossier?patientId=${p.id}">Dossier</a>
                        </c:if>
                        <a class="btn-light" href="${ctx}/rendezvous?action=new&patientId=${p.id}">Rendez-vous</a>
                        <a class="btn-light" href="${ctx}/patients?action=edit&id=${p.id}">Modifier</a>
                        <c:if test="${sessionScope.utilisateur.docteur}">
                            <form class="inline" method="post" action="${ctx}/patients"
                                  onsubmit="return confirm('Supprimer ce patient et tout son dossier ?')">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="id" value="${p.id}">
                                <button class="btn-red">Supprimer</button>
                            </form>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
        </table>
        </c:if>
    </div>
</t:layout>
