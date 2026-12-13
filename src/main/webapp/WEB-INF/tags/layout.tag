<%@ tag pageEncoding="UTF-8" %>
<%@ attribute name="titre" required="true" %>
<%@ attribute name="actif" required="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:set var="lien" value="block rounded-lg px-4 py-2 text-sm font-medium"/>
<c:set var="on" value="bg-teal-600 text-white"/>
<c:set var="off" value="text-slate-300 hover:bg-slate-800"/>
<!DOCTYPE html>
<html lang="fr">
<head><t:head titre="${titre}"/></head>
<body class="min-h-screen bg-slate-50 text-slate-800 md:flex">

<aside class="flex flex-col gap-1 bg-slate-900 p-4 md:min-h-screen md:w-60">
    <div class="mb-6 px-2 text-xl font-bold text-white">🩺 Cabinet</div>
    <a class="${lien} ${actif == 'dashboard' ? on : off}" href="${ctx}/dashboard">Tableau de bord</a>
    <a class="${lien} ${actif == 'patients' ? on : off}" href="${ctx}/patients">Patients</a>
    <a class="${lien} ${actif == 'rendezvous' ? on : off}" href="${ctx}/rendezvous">Rendez-vous</a>
    <c:if test="${sessionScope.utilisateur.docteur}">
        <a class="${lien} ${actif == 'utilisateurs' ? on : off}" href="${ctx}/utilisateurs">Utilisateurs</a>
    </c:if>
    <a class="${lien} ${actif == 'profil' ? on : off}" href="${ctx}/profil">Mon mot de passe</a>

    <div class="mt-auto border-t border-slate-700 pt-4 px-2">
        <p class="text-sm font-semibold text-white"><c:out value="${sessionScope.utilisateur.nom}"/></p>
        <p class="text-xs text-slate-400">${sessionScope.utilisateur.role}</p>
        <p class="mt-2 text-xs text-emerald-400">● ${applicationScope.utilisateursActifs} utilisateur(s) actif(s)</p>
        <a class="mt-3 inline-block text-sm text-red-300 hover:text-red-200" href="${ctx}/logout">Se déconnecter</a>
    </div>
</aside>

<main class="flex-1 p-6 md:p-10">
    <h1 class="mb-6 text-2xl font-bold">${titre}</h1>
    <c:if test="${not empty sessionScope.flash}">
        <div class="mb-4 rounded-lg bg-emerald-50 px-4 py-3 text-sm text-emerald-700">${sessionScope.flash}</div>
        <c:remove var="flash" scope="session"/>
    </c:if>
    <c:if test="${not empty erreur}">
        <div class="mb-4 rounded-lg bg-red-50 px-4 py-3 text-sm text-red-700"><c:out value="${erreur}"/></div>
    </c:if>
    <jsp:doBody/>
</main>
</body>
</html>
