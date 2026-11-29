<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.Usuario" %>

<%!
    private String esc(String texto) {
        if (texto == null) {
            return "";
        }

        return texto.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
%>

<%
    Usuario usuario = (Usuario) request.getAttribute("usuario");

    if (usuario == null) {
        response.sendRedirect(request.getContextPath() + "/perfil");
        return;
    }
%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Meu perfil | CriArte</title>
    <jsp:include page="head.jsp" />
</head>

<body>

    <jsp:include page="header.jsp" />

    <main class="perfil-container">

<% if ("true".equals(request.getParameter("alterada"))) { %>

    <p class="perfil-sucesso">
        Perfil atualizado com sucesso!
    </p>

<% } %>

<% if (request.getParameter("erro") != null) { %>

    <p class="login-erro">
        Não foi possível atualizar o perfil.
        Verifique os dados informados.
    </p>

<% } %>

        <section class="perfil-cabecalho">

            <% if (usuario.getFotoPerfil() != null
                    && !usuario.getFotoPerfil().isEmpty()) { %>

                <img class="perfil-foto"
                     src="<%= request.getContextPath() %>/<%= esc(usuario.getFotoPerfil()) %>"
                     alt="Foto de perfil">

            <% } else { %>

                <div class="perfil-foto-padrao">
                    <%= esc(usuario.getNome().substring(0, 1).toUpperCase()) %>
                </div>

            <% } %>

            <div class="perfil-identificacao">

                <h1><%= esc(usuario.getNome()) %></h1>

                <p>@<%= esc(usuario.getUsername()) %></p>

                <span class="perfil-tipo">
                    <%= usuario.isAdmin() ? "Administrador" : "Membro da comunidade" %>
                </span>

            </div>

        </section>

        <section class="perfil-informacoes">

            <h2>Minhas informações</h2>

            <div class="perfil-dados">

                <div>
                    <span>Nome completo</span>
                    <p><%= esc(usuario.getNome()) %></p>
                </div>

                <div>
                    <span>Nome de usuário</span>
                    <p><%= esc(usuario.getUsername()) %></p>
                </div>

                <div>
                    <span>E-mail</span>
                    <p><%= esc(usuario.getEmail()) %></p>
                </div>

                <div>
                    <span>Gênero</span>
                    <p><%= esc(usuario.getSexo()) %></p>
                </div>

                <div>
                    <span>Contato</span>
                    <p>
                        <%= usuario.getContato() == null
                            || usuario.getContato().isEmpty()
                            ? "Não informado"
                            : esc(usuario.getContato()) %>
                    </p>
                </div>

            </div>

        </section>

<section class="perfil-informacoes">

    <details class="perfil-edicao">

        <summary>Editar meu perfil</summary>

        <form action="${pageContext.request.contextPath}/AlterarUsuario"
              method="post" enctype="multipart/form-data">

            <input type="hidden" name="origem" value="perfil">

            <label for="nome">Nome completo</label>
            <input type="text" name="nome" id="nome"
                   value="<%= esc(usuario.getNome()) %>" required>

            <label for="username">Nome de usuário</label>
            <input type="text" name="username" id="username"
                   value="<%= esc(usuario.getUsername()) %>" required>

            <label for="sexo">Gênero</label>
            <select name="sexo" id="sexo">
                <option value="">Manter atual</option>
                <option value="Masculino">Masculino</option>
                <option value="Feminino">Feminino</option>
                <option value="Outro">Outro</option>
                <option value="Prefiro não informar">
                    Prefiro não informar
                </option>
            </select>

            <label for="contato">Contato</label>
            <input type="tel" name="contato" id="contato"
                   value="<%= esc(usuario.getContato()) %>"
                   maxlength="50">

            <label for="senha">Nova senha</label>
            <input type="password" name="senha" id="senha"
                   placeholder="Deixe vazio para manter a atual"
                   autocomplete="new-password"
                   minlength="8" maxlength="72">

            <label for="foto_perfil">Nova foto de perfil</label>
            <input type="file" name="foto_perfil" id="foto_perfil"
                   accept="image/png, image/jpeg, image/gif">

            <button type="submit" class="login-botao">
                Salvar alterações
            </button>

        </form>

    </details>

</section>

        <section class="perfil-gerenciamento">

            <h2>Meu espaço criativo</h2>

            <div class="perfil-cards">

                <article class="perfil-card">
    <h3>Minhas lojas</h3>
    <p>Gerencie suas lojas de artesanato.</p>

    <a href="${pageContext.request.contextPath}/formulario_loja.jsp">
        Gerenciar lojas
    </a>
</article>

                <article class="perfil-card">
    <h3>Minhas receitas</h3>
    <p>Organize suas receitas e projetos.</p>

    <a href="${pageContext.request.contextPath}/formulario_receita.jsp">
        Gerenciar receitas
    </a>
</article>

                <article class="perfil-card">
    <h3>Minha galeria</h3>
    <p>Gerencie as imagens dos seus trabalhos.</p>

    <a href="${pageContext.request.contextPath}/formulario_galeria.jsp">
        Gerenciar galeria
    </a>
</article>

            </div>

        </section>


    </main>

    <jsp:include page="footer.jsp" />

</body>
</html>