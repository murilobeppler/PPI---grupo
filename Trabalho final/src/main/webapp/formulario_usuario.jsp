<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="dao.UsuarioDAO, model.Usuario, java.util.List" %>

<%!
    private String esc(String texto) {
        if (texto == null) {
            return "";
        }

        return texto;
      }
%>

<%
    UsuarioDAO usuarioDAO = new UsuarioDAO();
    List<Usuario> usuarios = usuarioDAO.listarTodos();
    String ctx = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gerenciamento de usuários | CriArte</title>
    <jsp:include page="head.jsp" />
</head>

<body>

    <jsp:include page="header.jsp" />
    <main class="perfil-container">
        <h1>Gerenciamento de usuários</h1>
        <% if ("true".equals(request.getParameter("alterada"))) { %>
            <p class="perfil-sucesso">Usuário alterado com sucesso!</p>
        <% } %>
        <% if ("true".equals(request.getParameter("removida"))) { %>
            <p class="perfil-sucesso">Usuário removido com sucesso!</p>
        <% } %>
        <% if ("naoencontrado".equals(request.getParameter("erro"))) { %>
            <p class="login-erro">Nenhum usuário encontrado com esse ID.</p>
        <% } else if ("senha".equals(request.getParameter("erro"))) { %>
            <p class="login-erro">A nova senha deve ter pelo menos 8 caracteres.</p>
        <% } else if (request.getParameter("erro") != null) { %>
            <p class="login-erro">Não foi possível realizar a operação.</p>
        <% } %>

        <section class="perfil-informacoes">
            <h2>Usuários cadastrados (<%= usuarios.size() %>)</h2>
            <% if (usuarios.isEmpty()) { %>
                <p>Nenhum usuário cadastrado.</p>
            <% } else { %>
                <div class="perfil-cards">
                    <% for (Usuario u : usuarios) { %>
                        <article class="perfil-card">
                            <% if (u.getFotoPerfil() != null && !u.getFotoPerfil().isEmpty()) { %>
                                <img class="perfil-foto"
                                     src="<%= ctx %>/<%= esc(u.getFotoPerfil()) %>"
                                     alt="Foto de <%= esc(u.getNome()) %>">
                            <% } else { %>
                                <div class="perfil-foto-padrao">
                                    <%= esc(u.getNome().substring(0, 1).toUpperCase()) %>
                                </div>
                            <% } %>
                            <h3><%= esc(u.getNome()) %></h3>
                            <p>@<%= esc(u.getUsername()) %></p>
                            <p>ID: <%= u.getId() %></p>
                            <p><%= esc(u.getEmail()) %></p>
                            <span class="perfil-tipo">
                                <%= u.isAdmin() ? "Administrador" : "Membro" %>
                            </span>
                        </article>
                    <% } %>
                </div>
            <% } %>
        </section>

        <section class="perfil-informacoes">
            <details class="perfil-edicao">
                <summary>Cadastrar usuário</summary>
                <form action="CadastrarUsuario" method="post"
                      enctype="multipart/form-data">
                    <label for="nome">Nome completo</label>
                    <input type="text" name="nome" id="nome"
                           maxlength="100" required>
                    <label for="username">Nome de usuário</label>
                    <input type="text" name="username" id="username"
                           maxlength="50" required>
                    <label for="email">E-mail</label>
                    <input type="email" name="email" id="email"
                           maxlength="100" required>
                    <label for="senha">Senha</label>
                    <input type="password" name="senha" id="senha"
                           autocomplete="new-password"
                           minlength="8" maxlength="72" required>
                    <label for="sexo">Gênero</label>
                    <select name="sexo" id="sexo" required>
                        <option value="" disabled selected>
                            Selecione uma opção
                        </option>
                        <option value="Masculino">Masculino</option>
                        <option value="Feminino">Feminino</option>
                        <option value="Outro">Outro</option>
                        <option value="Prefiro não informar">Prefiro não informar</option>
                    </select>
                    <label for="contato">Contato</label>
                    <input type="tel" name="contato" id="contato"
                           maxlength="50">
                    <label for="foto_perfil">Foto de perfil</label>
                    <input type="file" name="foto_perfil" id="foto_perfil"
                           accept="image/png, image/jpeg">
                    <label>
                        <input type="checkbox" name="aceita_termos"
                               checked required>
                        Aceito os termos de uso do CriArte
                    </label>
                    <button type="submit" class="login-botao">
                        Cadastrar usuário
                    </button>
                </form>
            </details>
        </section>
        
        <section class="perfil-informacoes">
            <details class="perfil-edicao">
                <summary>Consultar usuário</summary>
                <form action="ConsultarUsuario" method="get">
                    <label for="usuario_id_consulta">ID do usuário</label>
                    <input type="number" name="usuario_id"
                           id="usuario_id_consulta" required>
                    <button type="submit" class="login-botao">
                        Consultar
                    </button>
                </form>
            </details>
        </section>

        <section class="perfil-informacoes">
            <details class="perfil-edicao">
                <summary>Alterar usuário</summary>
                <form action="AlterarUsuario" method="post"
                      enctype="multipart/form-data">

                    <label for="usuario_id_alteracao">ID do usuário</label>
                    <input type="number" name="usuario_id"
                           id="usuario_id_alteracao" required>

                    <label for="nome_alteracao">Novo nome</label>
                    <input type="text" name="nome" id="nome_alteracao"
                           maxlength="100">

                    <label for="username_alteracao">Novo nome de usuário</label>
                    <input type="text" name="username" id="username_alteracao"
                           maxlength="50">

                    <label for="sexo_alteracao">Novo gênero</label>
                    <select name="sexo" id="sexo_alteracao">

                        <option value="" selected>Manter atual</option>

                        <option value="Masculino">Masculino</option>
                        <option value="Feminino">Feminino</option>
                        <option value="Outro">Outro</option>
                        <option value="Prefiro não informar">Prefiro não informar</option>
                    </select>

                    <label for="contato_alteracao">Novo contato</label>
                    <input type="tel" name="contato" id="contato_alteracao"
                           maxlength="50">

                    <label for="senha_alteracao">Nova senha</label>
                    <input type="password" name="senha" id="senha_alteracao"
                           placeholder="Deixe vazio para manter a atual"
                           autocomplete="new-password"
                           minlength="8" maxlength="72">

                    <label for="foto_alteracao">Nova foto de perfil</label>
                    <input type="file" name="foto_perfil" id="foto_alteracao"
                           accept="image/png, image/jpeg">

                    <button type="submit" class="login-botao">
                        Salvar alterações
                    </button>
                </form>
            </details>
        </section>

        <section class="perfil-informacoes">
            <details class="perfil-edicao">
                <summary>Remover usuário</summary>
                <form action="RemoverUsuario" method="post"
                      onsubmit="return confirm('Deseja remover este usuário?');">
                    <label for="usuario_id_remocao">ID do usuário</label>
                    <input type="number" name="usuario_id"
                           id="usuario_id_remocao" required>
                    <button type="submit" class="perfil-sair">
                        Remover usuário
                    </button>
                </form>
            </details>
        </section>
        <p>
            <a href="<%= ctx %>/admin.jsp">
                Voltar ao painel
            </a>
        </p>
    </main>
    <jsp:include page="footer.jsp" />

</body>
</html>