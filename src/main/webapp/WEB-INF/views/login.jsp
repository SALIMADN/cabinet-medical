<%@ page contentType="text/html; charset=UTF-8" session="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<!DOCTYPE html>
<html lang="fr">
<head><t:head titre="Connexion"/></head>
<body class="flex min-h-screen items-center justify-center bg-gradient-to-br from-teal-600 to-slate-900 p-4">
<form method="post" action="${pageContext.request.contextPath}/login" class="card w-full max-w-sm space-y-4">
    <div class="text-center">
        <div class="text-4xl">🩺</div>
        <h1 class="mt-2 text-2xl font-bold">Cabinet Médical</h1>
        <p class="text-sm text-slate-500">Docteur et assistante</p>
    </div>
    <c:if test="${not empty erreur}">
        <div class="rounded-lg bg-red-50 px-4 py-2 text-sm text-red-700"><c:out value="${erreur}"/></div>
    </c:if>
    <div><label class="label">E-mail</label><input class="input" type="email" name="email" required autofocus></div>
    <div><label class="label">Mot de passe</label><input class="input" type="password" name="motDePasse" required></div>
    <button class="btn w-full">Se connecter</button>
</form>
</body>
</html>
