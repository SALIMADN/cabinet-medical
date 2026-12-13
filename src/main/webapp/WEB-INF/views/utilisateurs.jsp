<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout titre="Utilisateurs" actif="utilisateurs">
    <form method="post" action="${ctx}/utilisateurs" class="card mb-6 grid items-end gap-3 md:grid-cols-5">
        <div><label class="label">Nom</label><input class="input" name="nom" required></div>
        <div><label class="label">E-mail</label><input class="input" type="email" name="email" required></div>
        <div><label class="label">Mot de passe</label><input class="input" type="password" name="motDePasse" minlength="6" required autocomplete="new-password"></div>
        <div><label class="label">Rôle</label>
            <select class="input" name="role"><option value="ASSISTANTE">Assistante</option><option value="DOCTEUR">Docteur</option></select></div>
        <button class="btn">Ajouter</button>
    </form>
    <div class="card overflow-x-auto">
        <table class="table">
            <tr><th>Nom</th><th>E-mail</th><th>Rôle</th><th>Nouveau mot de passe</th><th></th></tr>
            <c:forEach var="u" items="${utilisateurs}">
                <tr>
                    <td class="font-semibold"><c:out value="${u.nom}"/></td>
                    <td><c:out value="${u.email}"/></td>
                    <td>${u.role}</td>
                    <td>
                        <form method="post" action="${ctx}/utilisateurs" class="flex gap-2">
                            <input type="hidden" name="action" value="password">
                            <input type="hidden" name="id" value="${u.id}">
                            <input class="input w-48" type="password" name="motDePasse" minlength="6" required autocomplete="new-password">
                            <button class="btn-light">Changer</button>
                        </form>
                    </td>
                    <td class="text-right">
                        <c:if test="${u.id != sessionScope.utilisateur.id}">
                            <form method="post" action="${ctx}/utilisateurs" onsubmit="return confirm('Supprimer cet utilisateur ?')">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="id" value="${u.id}">
                                <button class="btn-red">Supprimer</button>
                            </form>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>
</t:layout>
