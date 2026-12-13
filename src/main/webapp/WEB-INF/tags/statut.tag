<%@ tag pageEncoding="UTF-8" %>
<%@ attribute name="valeur" required="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:choose>
    <c:when test="${valeur == 'TERMINE'}"><span class="rounded-full bg-emerald-100 px-2 py-1 text-xs font-semibold text-emerald-700">Terminé</span></c:when>
    <c:when test="${valeur == 'ANNULE'}"><span class="rounded-full bg-red-100 px-2 py-1 text-xs font-semibold text-red-700">Annulé</span></c:when>
    <c:otherwise><span class="rounded-full bg-amber-100 px-2 py-1 text-xs font-semibold text-amber-700">Planifié</span></c:otherwise>
</c:choose>
