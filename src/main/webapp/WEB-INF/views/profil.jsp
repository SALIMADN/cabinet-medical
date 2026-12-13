<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:layout titre="Mon mot de passe" actif="profil">
    <form method="post" action="${pageContext.request.contextPath}/profil" class="card max-w-sm space-y-4">
        <div><label class="label">Nouveau mot de passe (6 caractères minimum)</label>
            <input class="input" type="password" name="motDePasse" minlength="6" required autocomplete="new-password"></div>
        <button class="btn">Modifier</button>
    </form>
</t:layout>
