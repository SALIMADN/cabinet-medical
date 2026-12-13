<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:layout titre="Tableau de bord" actif="dashboard">
    <div class="mb-6 grid gap-4 sm:grid-cols-3">
        <div class="card"><p class="text-sm text-slate-500">Rendez-vous aujourd'hui</p><p class="text-3xl font-bold text-teal-600">${fn:length(duJour)}</p></div>
        <div class="card"><p class="text-sm text-slate-500">Patients</p><p class="text-3xl font-bold">${nbPatients}</p></div>
        <div class="card"><p class="text-sm text-slate-500">Consultations</p><p class="text-3xl font-bold">${nbConsultations}</p></div>
    </div>
    <div class="card mb-6">
        <h2 class="mb-3 font-semibold">Aujourd'hui</h2>
        <t:rdvTable liste="${duJour}"/>
    </div>
    <div class="card">
        <h2 class="mb-3 font-semibold">À venir</h2>
        <t:rdvTable liste="${aVenir}"/>
    </div>
</t:layout>
