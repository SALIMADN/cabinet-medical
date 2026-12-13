<%@ tag pageEncoding="UTF-8" %>
<%@ attribute name="titre" required="true" %>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>${titre} · Cabinet Médical</title>
<script src="https://cdn.tailwindcss.com"></script>
<style type="text/tailwindcss">
  @layer components {
    .btn       { @apply inline-flex items-center justify-center rounded-lg bg-teal-600 px-4 py-2 text-sm font-semibold text-white shadow-sm transition hover:bg-teal-700; }
    .btn-light { @apply inline-flex items-center justify-center rounded-lg border border-slate-300 bg-white px-3 py-1.5 text-sm font-medium text-slate-700 transition hover:bg-slate-100; }
    .btn-red   { @apply inline-flex items-center justify-center rounded-lg px-3 py-1.5 text-sm font-medium text-red-600 transition hover:bg-red-50; }
    .input     { @apply w-full rounded-lg border border-slate-300 bg-white px-3 py-2 text-sm focus:border-teal-500 focus:outline-none focus:ring-2 focus:ring-teal-200; }
    .label     { @apply mb-1 block text-sm font-medium text-slate-600; }
    .card      { @apply rounded-2xl border border-slate-200 bg-white p-6 shadow-sm; }
    .table     { @apply w-full text-left text-sm; }
    .table th  { @apply border-b border-slate-200 px-3 py-2 text-xs font-semibold uppercase tracking-wide text-slate-500; }
    .table td  { @apply border-b border-slate-100 px-3 py-3 align-middle; }
  }
</style>
