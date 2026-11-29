<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="dao.GaleriaDAO, dao.ReceitaDAO" %>
<%@ page import="model.Galeria, model.Receita, java.util.List" %>

<%!
    private String esc(String texto) {
        if (texto == null) {
            return "";
        }

        return texto;
    }
%>

<%
    boolean admin = "ADMIN".equals(
            session.getAttribute("usuarioTipo"));

    int usuarioLogado = (Integer) session.getAttribute("usuarioId");

    GaleriaDAO galeriaDAO = new GaleriaDAO();
    ReceitaDAO receitaDAO = new ReceitaDAO();

    boolean verMinhas = "minhas".equals(request.getParameter("ver"));

    List<Galeria> imagens = admin && !verMinhas
            ? galeriaDAO.listarTodas()
            : galeriaDAO.listarPorUsuario(usuarioLogado);

    List<Receita> receitas = admin
            ? receitaDAO.listarTodas()
            : receitaDAO.listarPorUsuario(usuarioLogado);
%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Gerenciamento de galeria | CriArte</title>

    <jsp:include page="head.jsp" />
</head>

<body>

    <jsp:include page="header.jsp" />

    <main class="perfil-container">

        <h1><%= admin ? "Gerenciamento de galeria" : "Minha galeria" %></h1>

        <% if ("true".equals(request.getParameter("alterada"))) { %>

            <p class="perfil-sucesso">
                Imagem alterada com sucesso!
            </p>

        <% } %>

        <% if ("true".equals(request.getParameter("removida"))) { %>

            <p class="perfil-sucesso">
                Imagem removida com sucesso!
            </p>

        <% } %>

        <% if (request.getParameter("erro") != null) { %>

            <p class="login-erro">
                Não foi possível realizar a operação.
            </p>

        <% } %>

        <section class="perfil-informacoes">

            <h2><%= admin && !verMinhas ? "Todas as imagens cadastradas" : "Minhas imagens cadastradas" %></h2>

            <% if (admin) { %>
                <p class="filtro-visao">
                    <a href="?ver=todas" class="<%= verMinhas ? "" : "filtro-ativo" %>">Todas</a>
                    <a href="?ver=minhas" class="<%= verMinhas ? "filtro-ativo" : "" %>">Somente as minhas</a>
                </p>
            <% } %>

            <% if (imagens.isEmpty()) { %>

                <p>Você ainda não possui imagens cadastradas.</p>

            <% } else { %>

                <div class="perfil-cards">

                    <% for (Galeria imagem : imagens) { %>

                        <article class="perfil-card">

                            <img class="galeria-imagem"
                                 src="<%= request.getContextPath() %>/<%= esc(imagem.getUrlImagem()) %>"
                                 alt="Imagem da galeria">

                            <p>ID da imagem: <%= imagem.getId() %></p>

                            <p>ID da receita: <%= imagem.getReceitaId() %></p>

                        </article>

                    <% } %>

                </div>

            <% } %>

        </section>

        <section class="perfil-informacoes">

            <details class="perfil-edicao">

                <summary>Cadastrar imagens</summary>

                <% if (receitas.isEmpty()) { %>

                    <p>Você precisa cadastrar uma receita primeiro.</p>

                    <a href="formulario_receita.jsp">
                        Cadastrar receita
                    </a>

                <% } else { %>

                    <form action="CadastrarGaleria" method="post"
                          enctype="multipart/form-data">

                        <label>Receita</label>

                        <select name="receita_id" required>

                            <option value="" disabled selected>
                                Selecione uma receita
                            </option>

                            <% for (Receita receita : receitas) { %>

                                <option value="<%= receita.getId() %>">
                                    <%= esc(receita.getNome()) %>
                                    - ID: <%= receita.getId() %>
                                </option>

                            <% } %>

                        </select>

                        <label>Imagens da galeria</label>

                        <input type="file" name="url_imagem"
                               accept="image/png, image/jpeg, image/gif"
                               multiple required>

                        <button type="submit" class="login-botao">
                            Cadastrar imagens
                        </button>

                    </form>

                <% } %>

            </details>

        </section>

        <section class="perfil-informacoes">

            <details class="perfil-edicao">

                <summary>Consultar galeria</summary>

                <form action="ConsultarGaleria" method="get">

                    <label>Receita</label>

                    <select name="receita_id" required>

                        <option value="" disabled selected>
                            Selecione uma receita
                        </option>

                        <% for (Receita receita : receitas) { %>

                            <option value="<%= receita.getId() %>">
                                <%= esc(receita.getNome()) %>
                                - ID: <%= receita.getId() %>
                            </option>

                        <% } %>

                    </select>

                    <button type="submit" class="login-botao">
                        Consultar
                    </button>

                </form>

            </details>

        </section>

        <section class="perfil-informacoes">

            <details class="perfil-edicao">

                <summary>Alterar imagem</summary>

                <form action="AlterarGaleria" method="post"
                      enctype="multipart/form-data">

                    <label>ID da imagem</label>

                    <input type="number" name="imagem_id"
                           min="1" required>

                    <label>Nova imagem</label>

                    <input type="file" name="url_imagem"
                           accept="image/png, image/jpeg, image/gif"
                           required>

                    <button type="submit" class="login-botao">
                        Salvar alterações
                    </button>

                </form>

            </details>

        </section>

        <section class="perfil-informacoes">

            <details class="perfil-edicao">

                <summary>Remover imagem</summary>

                <form action="RemoverGaleria" method="post"
                      onsubmit="return confirm('Deseja remover esta imagem?');">

                    <label>ID da imagem</label>

                    <input type="number" name="imagem_id"
                           min="1" required>

                    <button type="submit" class="perfil-sair">
                        Remover imagem
                    </button>

                </form>

            </details>

        </section>

        <p>
            <a href="${pageContext.request.contextPath}/perfil">
                Voltar ao meu perfil
            </a>
        </p>

    </main>

    <jsp:include page="footer.jsp" />

</body>

</html>