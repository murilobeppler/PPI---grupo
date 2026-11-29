<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="dao.ReceitaDAO, model.Receita, java.util.List" %>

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

    ReceitaDAO receitaDAO = new ReceitaDAO();

    boolean verMinhas = "minhas".equals(request.getParameter("ver"));

    List<Receita> receitas = admin && !verMinhas
            ? receitaDAO.listarTodas()
            : receitaDAO.listarPorUsuario(usuarioLogado);

    String[] tipos = {
        "Costura", "Crochê", "Tricô", "Bordado",
        "Cerâmica", "Escultura", "Desenho", "Outros"
    };
%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Gerenciamento de receitas | CriArte</title>

    <jsp:include page="head.jsp" />
</head>

<body>

    <jsp:include page="header.jsp" />

    <main class="perfil-container">

        <h1><%= admin ? "Gerenciamento de receitas" : "Minhas receitas" %></h1>

        <% if ("true".equals(request.getParameter("removida"))) { %>
            <p class="perfil-sucesso">Receita removida com sucesso!</p>
        <% } %>

        <% if (request.getParameter("erro") != null) { %>
            <p class="login-erro">Não foi possível realizar a operação.</p>
        <% } %>

        <section class="perfil-informacoes">

            <h2><%= admin && !verMinhas ? "Todas as receitas cadastradas" : "Minhas receitas cadastradas" %></h2>

            <% if (admin) { %>
                <p class="filtro-visao">
                    <a href="?ver=todas" class="<%= verMinhas ? "" : "filtro-ativo" %>">Todas</a>
                    <a href="?ver=minhas" class="<%= verMinhas ? "filtro-ativo" : "" %>">Somente as minhas</a>
                </p>
            <% } %>

            <% if (receitas.isEmpty()) { %>

                <p>Nenhuma receita cadastrada.</p>

            <% } else { %>

                <div class="perfil-cards">

                    <% for (Receita receita : receitas) { %>

                        <article class="perfil-card">

                            <h3><%= esc(receita.getNome()) %></h3>

                            <p>Código: <%= esc(receita.getCodigo()) %></p>

                            <p>Tipo: <%= esc(receita.getTipo()) %></p>

                            <p>Preço: R$ <%= String.format("%.2f", receita.getPreco()) %></p>

                            <p><%= esc(receita.getResumo()) %></p>

                        </article>

                    <% } %>

                </div>

            <% } %>

        </section>

        <section class="perfil-informacoes">

            <details class="perfil-edicao">

                <summary>Cadastrar receita</summary>

                <form action="CadastrarReceita" method="post"
                      enctype="multipart/form-data">

                    <label>Nome da receita</label>
                    <input type="text" name="nome" required>

                    <label>Tipo de artesanato</label>
                    <select name="tipo" required>

                        <option value="" disabled selected>
                            Selecione o artesanato
                        </option>

                        <% for (String tipo : tipos) { %>
                            <option value="<%= tipo %>">
                                <%= tipo %>
                            </option>
                        <% } %>

                    </select>

                    <% if (admin) { %>

                        <label>ID do criador</label>
                        <input type="number" name="usuario_id" required>

                    <% } %>

                    <label>Preço</label>
                    <input type="number" name="preco"
                           step="0.01" min="0" required>

                    <label>Descrição</label>
                    <textarea name="descricao" rows="5" required></textarea>

                    <label>Resumo</label>
                    <textarea name="resumo" rows="3"
                              maxlength="100" required></textarea>

                    <label>Lista de materiais</label>
                    <textarea name="materiais" rows="5" required></textarea>

                    <label>Link do vídeo</label>
                    <input type="url" name="url_video">

                    <label>PDF da receita</label>
                    <input type="file" name="url_pdf"
                           accept="application/pdf">

                    <button type="submit" class="login-botao">
                        Cadastrar receita
                    </button>

                </form>

            </details>

        </section>

        <section class="perfil-informacoes">

            <details class="perfil-edicao">

                <summary>Consultar receita</summary>

                <form action="ConsultarReceita" method="get">

                    <label>Código da receita</label>
                    <input type="text" name="codigo" required>

                    <button type="submit" class="login-botao">
                        Consultar
                    </button>

                </form>

            </details>

        </section>

        <section class="perfil-informacoes">

            <details class="perfil-edicao">

                <summary>Alterar receita</summary>

                <form action="AlterarReceita" method="post"
                      enctype="multipart/form-data">

                    <label>Código da receita</label>
                    <input type="text" name="codigo" required>

                    <label>Novo nome</label>
                    <input type="text" name="nome">

                    <label>Novo tipo de artesanato</label>
                    <select name="tipo">

                        <option value="" selected>Manter atual</option>

                        <% for (String tipo : tipos) { %>
                            <option value="<%= tipo %>">
                                <%= tipo %>
                            </option>
                        <% } %>

                    </select>

                    <% if (admin) { %>

                        <label>Novo ID do criador</label>
                        <input type="number" name="usuario_id">

                    <% } %>

                    <label>Novo preço</label>
                    <input type="number" name="preco"
                           step="0.01" min="0">

                    <label>Nova descrição</label>
                    <textarea name="descricao" rows="5"></textarea>

                    <label>Novo resumo</label>
                    <textarea name="resumo" rows="3"
                              maxlength="100"></textarea>

                    <label>Nova lista de materiais</label>
                    <textarea name="materiais" rows="5"></textarea>

                    <label>Novo link do vídeo</label>
                    <input type="url" name="url_video">

                    <label>Novo PDF</label>
                    <input type="file" name="url_pdf"
                           accept="application/pdf">

                    <button type="submit" class="login-botao">
                        Salvar alterações
                    </button>

                </form>

            </details>

        </section>

        <section class="perfil-informacoes">

            <details class="perfil-edicao">

                <summary>Remover receita</summary>

                <form action="RemoverReceita" method="post"
                      onsubmit="return confirm('Deseja remover esta receita?');">

                    <label>Código da receita</label>
                    <input type="text" name="codigo" required>

                    <button type="submit" class="perfil-sair">
                        Remover receita
                    </button>

                </form>

            </details>

        </section>

        <% if (admin) { %>

            <section class="perfil-informacoes">

                <details class="perfil-edicao">

                    <summary>Remover todas as receitas</summary>

                    <form action="RemoverTodasReceitas" method="post"
                          onsubmit="return confirm('Deseja remover TODAS as receitas e suas imagens?');">

                        <p>Esta operação não poderá ser desfeita.</p>

                        <button type="submit" class="perfil-sair">
                            Remover todas
                        </button>

                    </form>

                </details>

            </section>

        <% } %>

        <p>
            <a href="${pageContext.request.contextPath}/perfil">
                Voltar ao meu perfil
            </a>
        </p>

    </main>

    <jsp:include page="footer.jsp" />

</body>

</html>