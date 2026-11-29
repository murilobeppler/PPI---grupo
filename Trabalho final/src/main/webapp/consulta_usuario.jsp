<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.Usuario" %>
<%! private String esc(String t) {
        if (t == null || t.trim().isEmpty()) return "(não informado)";
        return t;
    } %>
<%  Usuario u = (Usuario) request.getAttribute("usuario");
    if (u == null) { response.sendRedirect("formulario_usuario.jsp"); return; }
    String ctx = request.getContextPath(); %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Consulta de usuário | CriArte</title>
    <jsp:include page="head.jsp" />
</head>
<body>
    <jsp:include page="header.jsp" />
    <main class="perfil-container">
        <section class="perfil-cabecalho">
            <% if (u.getFotoPerfil() != null) { %>
                <img class="perfil-foto" src="<%= ctx %>/<%= u.getFotoPerfil() %>" alt="Foto de perfil">
            <% } %>
            <div class="perfil-identificacao">
                <h1><%= esc(u.getNome()) %></h1>
                <p>@<%= esc(u.getUsername()) %></p>
                <span class="perfil-tipo"><%= u.isAdmin() ? "Administrador" : "Membro da comunidade" %></span>
            </div>
        </section>
        <section class="perfil-informacoes">
            <div class="perfil-dados">
                <div><span>ID</span><p><%= u.getId() %></p></div>
                <div><span>E-mail</span><p><%= esc(u.getEmail()) %></p></div>
                <div><span>Gênero</span><p><%= esc(u.getSexo()) %></p></div>
                <div><span>Contato</span><p><%= esc(u.getContato()) %></p></div>
                <% if (u.getFotoPerfil() != null) { %>
                    <div><span>Foto</span><p><a href="<%= ctx %>/<%= u.getFotoPerfil() %>" download>Baixar foto</a></p></div>
                <% } %>
            </div>
        </section>
        <p><a href="formulario_usuario.jsp">Voltar</a></p>
    </main>
    <jsp:include page="footer.jsp" />
</body>
</html>