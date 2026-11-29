<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
    if (session.getAttribute("usuarioId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    if (!"ADMIN".equals(session.getAttribute("usuarioTipo"))) {
        response.sendError(403);
        return;
    }
%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Administração | CriArte</title>

    <jsp:include page="head.jsp" />
</head>

<body>

    <jsp:include page="header.jsp" />

    <main class="admin-container">

        <section class="admin-boas-vindas">

            <span class="perfil-tipo">Administrador</span>

            <h1>Painel administrativo</h1>

            <p>Gerencie os usuários e os conteúdos da comunidade CriArte.</p>

        </section>

        <h2>Gerenciamento do sistema</h2>

        <div class="admin-grid">

            <a class="admin-card"
               href="${pageContext.request.contextPath}/formulario_usuario.jsp">

                <span class="admin-icone">&#128100;</span>

                <h3>Usuários</h3>

                <p>Cadastre, consulte, altere e remova usuários.</p>

                <span class="admin-acessar">Gerenciar usuários &rarr;</span>

            </a>

            <a class="admin-card"
               href="${pageContext.request.contextPath}/formulario_loja.jsp">

                <span class="admin-icone">&#127978;</span>

                <h3>Lojas</h3>

                <p>Gerencie as lojas cadastradas na plataforma.</p>

                <span class="admin-acessar">Gerenciar lojas &rarr;</span>

            </a>

            <a class="admin-card"
               href="${pageContext.request.contextPath}/formulario_receita.jsp">

                <span class="admin-icone">&#128214;</span>

                <h3>Receitas</h3>

                <p>Gerencie as receitas e projetos de artesanato.</p>

                <span class="admin-acessar">Gerenciar receitas &rarr;</span>

            </a>

            <a class="admin-card"
               href="${pageContext.request.contextPath}/formulario_galeria.jsp">

                <span class="admin-icone">&#128444;</span>

                <h3>Galerias</h3>

                <p>Gerencie as imagens vinculadas às receitas.</p>

                <span class="admin-acessar">Gerenciar galerias &rarr;</span>

            </a>

        </div>

    </main>

    <jsp:include page="footer.jsp" />

</body>

</html>