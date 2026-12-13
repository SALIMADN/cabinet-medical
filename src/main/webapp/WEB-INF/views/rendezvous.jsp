<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:layout titre="Rendez-vous" actif="rendezvous">
    <div class="mb-4 flex flex-wrap justify-between gap-3">
        <form method="get" action="${pageContext.request.contextPath}/rendezvous" class="flex flex-wrap gap-2">
            <input class="input w-64" name="q" value="${fn:escapeXml(param.q)}" placeholder="Patient ou motif...">
            <input class="input w-44" type="date" name="date" value="${fn:escapeXml(param.date)}">
            <button class="btn-light">Rechercher</button>
            <a class="btn-light" href="${pageContext.request.contextPath}/rendezvous">Tout afficher</a>
        </form>
        <a class="btn" href="${pageContext.request.contextPath}/rendezvous?action=new">+ Nouveau rendez-vous</a>
    </div>
    <div class="card"><t:rdvTable liste="${liste}"/></div>
</t:layout>
