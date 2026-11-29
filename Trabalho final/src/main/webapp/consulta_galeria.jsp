<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, model.Galeria" %>
<%  List<Galeria> imagens = (List<Galeria>) request.getAttribute("imagens");
    if (imagens == null) { response.sendRedirect("formulario_galeria.jsp"); return; }
    String ctx = request.getContextPath(); %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Consulta de galeria | CriArte</title>
    <jsp:include page="head.jsp" />
</head>
<body>
    <jsp:include page="header.jsp" />
    <main class="perfil-container">
        <h1>Galeria da receita (ID <%= request.getAttribute("receitaId") %>)</h1>
        <div class="perfil-cards">
            <% for (Galeria img : imagens) { %>
                <article class="perfil-card">
                    <img class="galeria-imagem" src="<%= ctx %>/<%= img.getUrlImagem() %>" alt="Imagem da galeria">
                    <p>ID da imagem: <%= img.getId() %></p>
                    <a href="<%= ctx %>/<%= img.getUrlImagem() %>" download>Baixar imagem</a>
                </article>
            <% } %>
        </div>
        <p><a href="formulario_galeria.jsp">Voltar</a></p>
    </main>
    <jsp:include page="footer.jsp" />
</body>
</html>