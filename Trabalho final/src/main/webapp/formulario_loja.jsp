<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="dao.LojaDAO, model.Loja, java.util.List" %>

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

    LojaDAO lojaDAO = new LojaDAO();

    boolean verMinhas = "minhas".equals(request.getParameter("ver"));

    List<Loja> minhasLojas = admin && !verMinhas
            ? lojaDAO.listarTodas()
            : lojaDAO.listarPorUsuario(usuarioLogado);
%>

<!doctype html>
<html lang="pt-br">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Gerenciamento de lojas | CriArte</title>

    <jsp:include page="head.jsp" />
</head>

<body>

    <jsp:include page="header.jsp" />

    <main class="perfil-container">

        <h1><%= admin ? "Gerenciamento de lojas" : "Minhas lojas" %></h1>

        <% if ("true".equals(request.getParameter("alterada"))) { %>
            <p class="perfil-sucesso">Loja alterada com sucesso!</p>
        <% } %>

        <% if ("true".equals(request.getParameter("removida"))) { %>
            <p class="perfil-sucesso">Loja removida com sucesso!</p>
        <% } %>

        <% if (request.getParameter("erro") != null) { %>
            <p class="login-erro">Não foi possível realizar a operação.</p>
        <% } %>

        <section class="perfil-informacoes">

            <h2><%= admin && !verMinhas ? "Todas as lojas cadastradas" : "Minhas lojas cadastradas" %></h2>

            <% if (admin) { %>
                <p class="filtro-visao">
                    <a href="?ver=todas" class="<%= verMinhas ? "" : "filtro-ativo" %>">Todas</a>
                    <a href="?ver=minhas" class="<%= verMinhas ? "filtro-ativo" : "" %>">Somente as minhas</a>
                </p>
            <% } %>

            <% if (minhasLojas.isEmpty()) { %>

                <p>Você ainda não possui lojas cadastradas.</p>

            <% } else { %>

                <div class="perfil-cards">

                    <% for (Loja loja : minhasLojas) { %>

                        <article class="perfil-card">

                            <h3><%= esc(loja.getNome()) %></h3>

                            <p>ID: <%= loja.getId() %></p>

                            <p><%= esc(loja.getDescricao()) %></p>

                        </article>

                    <% } %>

                </div>

            <% } %>

        </section>

        <section class="perfil-informacoes">

            <details class="perfil-edicao">

                <summary>Cadastrar loja</summary>

                <form action="CadastrarLoja" method="post"
                      enctype="multipart/form-data">

                    <% if (admin) { %>

                        <label for="usuario_id">ID do proprietário</label>
                        <input type="number" name="usuario_id"
                               id="usuario_id" required>

                    <% } %>

                    <label for="nome">Nome da loja</label>
                    <input type="text" name="nome"
                           id="nome" required>

                    <label for="descricao">Descrição</label>
                    <textarea name="descricao" id="descricao"
                              rows="5"></textarea>

                    <label for="foto_perfil">Foto da loja</label>
                    <input type="file" name="foto_perfil"
                           id="foto_perfil" accept="image/*">

                    <button type="submit" class="login-botao">
                        Cadastrar
                    </button>

                </form>

            </details>

        </section>

        <section class="perfil-informacoes">

            <details class="perfil-edicao">

                <summary>Consultar loja</summary>

                <form action="ConsultarLoja" method="get">

                    <label for="loja_id_consulta">ID da loja</label>
                    <input type="number" name="loja_id"
                           id="loja_id_consulta" required>

                    <button type="submit" class="login-botao">
                        Consultar
                    </button>

                </form>

            </details>

        </section>

        <section class="perfil-informacoes">

            <details class="perfil-edicao">

                <summary>Alterar loja</summary>

                <form action="AlterarLoja" method="post"
                      enctype="multipart/form-data">

                    <label for="loja_id_alteracao">ID da loja</label>
                    <input type="number" name="loja_id"
                           id="loja_id_alteracao" required>

                    <% if (admin) { %>

                        <label for="usuario_id_alteracao">
                            Novo ID do proprietário
                        </label>

                        <input type="number" name="usuario_id"
                               id="usuario_id_alteracao">

                    <% } %>

                    <label for="nome_alteracao">Novo nome</label>
                    <input type="text" name="nome"
                           id="nome_alteracao">

                    <label for="descricao_alteracao">Nova descrição</label>
                    <textarea name="descricao" id="descricao_alteracao"
                              rows="5"></textarea>

                    <label for="foto_perfil_alteracao">Nova foto</label>
                    <input type="file" name="foto_perfil"
                           id="foto_perfil_alteracao" accept="image/*">

                    <button type="submit" class="login-botao">
                        Salvar alterações
                    </button>

                </form>

            </details>

        </section>

        <section class="perfil-informacoes">

            <details class="perfil-edicao">

                <summary>Remover loja</summary>

                <form action="RemoverLoja" method="post"
                      onsubmit="return confirm('Deseja remover esta loja?');">

                    <label for="loja_id_remocao">ID da loja</label>
                    <input type="number" name="loja_id"
                           id="loja_id_remocao" required>

                    <button type="submit" class="perfil-sair">
                        Remover loja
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