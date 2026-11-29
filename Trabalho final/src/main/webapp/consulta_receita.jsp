<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Locale, model.Receita" %>
<%! private String esc(String t) {
        if (t == null || t.trim().isEmpty()) return "(não informado)";
        return t;
    } %>
<%  Receita r = (Receita) request.getAttribute("receita");
    if (r == null) { response.sendRedirect("formulario_receita.jsp"); return; }
    String ctx = request.getContextPath(); %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Consulta de receita | CriArte</title>
    <jsp:include page="head.jsp" />
</head>
<body>
    <jsp:include page="header.jsp" />
    <main class="perfil-container">
        <h1><%= esc(r.getNome()) %></h1>
        <section class="perfil-informacoes">
            <div class="perfil-dados">
                <div><span>Código</span><p><%= esc(r.getCodigo()) %></p></div>
                <div><span>Tipo</span><p><%= esc(r.getTipo()) %></p></div>
                <div><span>Preço</span><p>R$ <%= String.format(new Locale("pt","BR"), "%,.2f", r.getPreco()) %></p></div>
                <div><span>ID do criador</span><p><%= r.getUsuarioId() %></p></div>
                <div><span>Resumo</span><p><%= esc(r.getResumo()) %></p></div>
                <div><span>Descrição</span><p><%= esc(r.getDescricao()) %></p></div>
                <div><span>Materiais</span><p><%= esc(r.getMateriais()) %></p></div>
                <div><span>Vídeo</span><p><%= esc(r.getUrlVideo()) %></p></div>
                <div><span>PDF</span><p>
                    <% if (r.getUrlPdf() != null) { %>
                        <a href="<%= ctx %>/<%= r.getUrlPdf() %>" download>Baixar PDF</a>
                    <% } else { %>(não enviado)<% } %>
                </p></div>
            </div>
        </section>
        <p><a href="formulario_receita.jsp">Voltar</a></p>
    </main>
    <jsp:include page="footer.jsp" />
</body>
</html>