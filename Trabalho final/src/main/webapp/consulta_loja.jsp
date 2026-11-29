<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.Loja" %>
<%! private String esc(String t) {
        if (t == null || t.trim().isEmpty()) return "(não informado)";
        return t;
    } %>
<%  Loja l = (Loja) request.getAttribute("loja");
    if (l == null) { response.sendRedirect("formulario_loja.jsp"); return; }
    String ctx = request.getContextPath(); %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Consulta de loja | CriArte</title>
    <jsp:include page="head.jsp" />
</head>
<body>
    <jsp:include page="header.jsp" />
    <main class="perfil-container">
        <section class="perfil-cabecalho">
            <% if (l.getFotoPerfil() != null) { %>
                <img class="perfil-foto" src="<%= ctx %>/<%= l.getFotoPerfil() %>" alt="Foto da loja">
            <% } %>
            <div class="perfil-identificacao">
                <h1><%= esc(l.getNome()) %></h1>
                <p>ID da loja: <%= l.getId() %> | ID do dono: <%= l.getUsuarioId() %></p>
            </div>
        </section>
        <section class="perfil-informacoes">
            <div class="perfil-dados">
                <div><span>Descrição</span><p><%= esc(l.getDescricao()) %></p></div>
                <% if (l.getFotoPerfil() != null) { %>
                    <div><span>Foto</span><p><a href="<%= ctx %>/<%= l.getFotoPerfil() %>" download>Baixar foto</a></p></div>
                <% } %>
            </div>
        </section>
        <p><a href="formulario_loja.jsp">Voltar</a></p>
    </main>
    <jsp:include page="footer.jsp" />
</body>
</html>